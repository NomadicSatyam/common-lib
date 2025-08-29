package com.crichype.common.parser;

import cz.jirutka.rsql.parser.ast.AndNode;
import cz.jirutka.rsql.parser.ast.ComparisonNode;
import cz.jirutka.rsql.parser.ast.Node;
import cz.jirutka.rsql.parser.ast.OrNode;
import cz.jirutka.rsql.parser.ast.RSQLVisitor;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static com.crichype.common.constants.Constants.CHAR_PERCENTAGE;
import static com.crichype.common.constants.Constants.CHAR_STAR;
import static com.crichype.common.constants.Constants.DATE_RANGE_PATTERN;
import static com.crichype.common.constants.Constants.DOT;
import static com.crichype.common.constants.Constants.EQUAL;
import static com.crichype.common.constants.Constants.GREATER_THAN;
import static com.crichype.common.constants.Constants.GREATER_THAN_OR_EQUAL_TO;
import static com.crichype.common.constants.Constants.IN;
import static com.crichype.common.constants.Constants.LESS_THAN;
import static com.crichype.common.constants.Constants.LESS_THAN_OR_EQUAL_TO;
import static com.crichype.common.constants.Constants.LIKE;
import static com.crichype.common.constants.Constants.NOT_EQUAL;
import static com.crichype.common.constants.Constants.SLASH_DOT;
import static com.crichype.common.constants.Constants.STAR;

public class CustomRsqlVisitor<T> implements RSQLVisitor<Specification<T>, Root<T>> {

    @Override
    public Specification<T> visit(AndNode node, Root<T> root) {
        List<Specification<T>> specifications = new ArrayList<>();
        for (Node child : node.getChildren()) {
            Specification<T> specification = child.accept(this, root);
            specifications.add(specification);
        }
        return specifications.stream().reduce(Specification::and).orElse(null);
    }

    @Override
    public Specification<T> visit(OrNode node, Root<T> root) {
        List<Specification<T>> specifications = new ArrayList<>();
        for (Node child : node.getChildren()) {
            Specification<T> specification = child.accept(this, root);
            specifications.add(specification);
        }
        return specifications.stream().reduce(Specification::or).orElse(null);
    }

    @Override
    public Specification<T> visit(ComparisonNode node, Root<T> r) {
        String selector = node.getSelector();
        String operator = node.getOperator().getSymbol();
        List<String> arguments = node.getArguments();

        switch (operator) {
            case EQUAL -> {
                String value = arguments.get(0);
                String pattern = value.replace(CHAR_STAR, CHAR_PERCENTAGE);

                return (root, query, builder) -> {
                    Path<?> propertyPath = parseNestedProperty(root, selector);
                    Class<?> type = propertyPath.getJavaType();

                    if (isNumericType(type)) {
                        if (value.contains(STAR)) {
                            return builder.like(propertyPath.as(String.class), pattern);
                        }
                        try {
                            Object numericValue = parseNumericValue(value, type);
                            return builder.equal(propertyPath, numericValue);
                        } catch (NumberFormatException e) {
                            return (Predicate) builder.literal(false);
                        }
                    }

                    return AttributeParserManager.getAttributeParserManagerInstance()
                            .getEqualAttributeValue(value, type, builder, propertyPath, pattern);
                };
            }
            case LIKE -> {
                String value = arguments.get(0);
                value = value.trim();
                boolean containsWildcard = value.contains(STAR);
                if (!StringUtils.isNumeric(value) && (!containsWildcard)) {
                    value = STAR + value + STAR;

                }
                String pattern = value.replace(CHAR_STAR, CHAR_PERCENTAGE);
                final String finalValue = value;

                return (root, query, builder) -> {
                    Path<?> propertyPath = parseNestedProperty(root, selector);
                    return AttributeParserManager.getAttributeParserManagerInstance().getEqualAttributeValue(
                            finalValue, propertyPath.getJavaType(),
                            builder, propertyPath, pattern
                    );
                };
            }
            case IN -> {
                List<String> values = new ArrayList<>(arguments);
                return (root, query, builder) -> {
                    Path<?> propertyPath = parseNestedProperty(root, selector);
                    List<Object> inputValues = castArguments(values, propertyPath);
                    return propertyPath.in(inputValues);
                };
            }
            case NOT_EQUAL -> {
                String value = arguments.get(0);
                String pattern = value.replace(CHAR_STAR, CHAR_PERCENTAGE).trim();
                return (root, query, builder) -> {
                    Path<?> propertyPath = parseNestedProperty(root, selector);
                    return AttributeParserManager.getAttributeParserManagerInstance().getNotEqualAttributeValue(
                            propertyPath.getJavaType(), builder, propertyPath, arguments, pattern
                    );
                };
            }
            case GREATER_THAN -> {
                return (root, query, builder) -> {
                    Path<?> propertyPath = this.parseNestedProperty(root, selector);
                    if (propertyPath.getJavaType().isAssignableFrom(LocalDate.class)) {
                        LocalDate date = LocalDate.parse(arguments.get(0));
                        return builder.greaterThan(propertyPath.as(LocalDate.class), date);
                    }
                    return AttributeParserManager.getAttributeParserManagerInstance()
                            .getGreaterThanAttributeValue(propertyPath.getJavaType(), builder, propertyPath, arguments);
                };
            }
            case GREATER_THAN_OR_EQUAL_TO -> {
                return (root, query, builder) -> {
                    Path<?> propertyPath = this.parseNestedProperty(root, selector);
                    String value = arguments.get(0);
                    if (propertyPath.getJavaType().isAssignableFrom(LocalDate.class)) {
                        LocalDate date = LocalDate.parse(arguments.get(0));
                        return builder.greaterThanOrEqualTo(propertyPath.as(LocalDate.class), date);
                    }
                    // Handle comparison when the property type is Timestamp
                    else if (propertyPath.getJavaType().isAssignableFrom(Timestamp.class)) {
                        // Format the input value to the expected Timestamp format
                        if (value.matches(DATE_RANGE_PATTERN))
                            value += " 00:00:00"; // Append default time if only date is provided
                        else if (arguments.get(0).contains("T"))
                            value = arguments.get(0).replace("T", " ");
                        Timestamp timestampValue = Timestamp.valueOf(value);
                        return builder.greaterThanOrEqualTo(propertyPath.as(Timestamp.class), timestampValue);
                    }
                    return AttributeParserManager.getAttributeParserManagerInstance()
                            .getGreaterThanOrEqualToAttributeValue(propertyPath.getJavaType(), builder, propertyPath, arguments);
                };
            }
            case LESS_THAN -> {
                return (root, query, builder) -> {
                    Path<?> propertyPath = this.parseNestedProperty(root, selector);
                    if (propertyPath.getJavaType().isAssignableFrom(LocalDate.class)) {
                        LocalDate date = LocalDate.parse(arguments.get(0));
                        return builder.lessThan(propertyPath.as(LocalDate.class), date);
                    }
                    return AttributeParserManager.getAttributeParserManagerInstance()
                            .getLessThanAttributeValue(propertyPath.getJavaType(), builder, propertyPath, arguments);
                };
            }
            case LESS_THAN_OR_EQUAL_TO -> {
                return (root, query, builder) -> {
                    Path<?> propertyPath = this.parseNestedProperty(root, selector);
                    String value = arguments.get(0);
                    if (propertyPath.getJavaType().isAssignableFrom(LocalDate.class)) {
                        LocalDate date = LocalDate.parse(arguments.get(0));
                        return builder.lessThanOrEqualTo(propertyPath.as(LocalDate.class), date);
                    } else if (propertyPath.getJavaType().isAssignableFrom(Timestamp.class)) {
                        // Format the input value to the expected Timestamp format
                        if (value.matches(DATE_RANGE_PATTERN))
                            value += " 23:59:59"; // Append default time if only date is provided
                        else if (arguments.get(0).contains("T"))
                            value = arguments.get(0).replace("T", " ");

                        Timestamp timestampValue = Timestamp.valueOf(value);
                        return builder.lessThanOrEqualTo(propertyPath.as(Timestamp.class), timestampValue);
                    }
                    return AttributeParserManager.getAttributeParserManagerInstance()
                            .getLessThanOrEqualToAttributeValue(propertyPath.getJavaType(), builder, propertyPath, arguments);
                };
            }
        }
        return null;
    }

    private Path<?> parseNestedProperty(Path<?> root, String property) {
        if (property.contains(DOT)) {
            String[] nestedProperties = property.split(SLASH_DOT);
            Path<?> path = root;
            for (String nestedProperty : nestedProperties) {
                path = path.get(nestedProperty);
            }
            return path;
        } else {
            return root.get(property);
        }
    }

    private List<Object> castArguments(List<String> values, Path<?> propertyExpression) {
        Class<?> type = propertyExpression.getJavaType();

        return values.stream().map(arg -> {
            if (type.equals(Integer.class) || type.equals(int.class)) return Integer.parseInt(arg);
            else if (type.equals(Long.class) || type.equals(long.class)) return Long.parseLong(arg);
            else if (type.equals(Double.class) || type.equals(double.class)) return Double.parseDouble(arg);
            else if (type.equals(Float.class) || type.equals(float.class)) return Float.parseFloat(arg);
            else if (type.equals(Byte.class) || type.equals(byte.class)) return Byte.parseByte(arg);
            else if (type.equals(Short.class) || type.equals(short.class)) return Short.parseShort(arg);
            else if (type.equals(Boolean.class) || type.equals(boolean.class)) return Boolean.parseBoolean(arg);
            else if (type.equals(BigDecimal.class)) {
                return new BigDecimal(arg);
            } else if (type.equals(Character.class) || type.equals(char.class)) return arg.charAt(0);
            else return arg;
        }).collect(Collectors.toList());

    }

    private static boolean isNumericType(Class<?> type) {
        return Number.class.isAssignableFrom(type) ||
                type == int.class ||
                type == long.class ||
                type == double.class ||
                type == float.class ||
                type == BigDecimal.class;
    }

    private static Object parseNumericValue(String value, Class<?> type) throws NumberFormatException {
        if (type == Integer.class || type == int.class) {
            return Integer.parseInt(value);
        } else if (type == Long.class || type == long.class) {
            return Long.parseLong(value);
        } else if (type == Double.class || type == double.class) {
            return Double.parseDouble(value);
        } else if (type == Float.class || type == float.class) {
            return Float.parseFloat(value);
        } else if (type == Short.class || type == short.class) {
            return Short.parseShort(value);
        } else if (type == BigDecimal.class) {
            return new BigDecimal(value);
        } else {
            throw new NumberFormatException("Unsupported numeric type: " + type.getName());
        }
    }


}