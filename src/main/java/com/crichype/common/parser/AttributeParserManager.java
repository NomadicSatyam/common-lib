package com.crichype.common.parser;


import com.crichype.common.constants.Constants;
import com.crichype.common.constants.PersistableEnum;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Predicate;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.crichype.common.constants.Constants.*;

public class AttributeParserManager {

    private static AttributeParserManager singleInstance = null;

    Map<Class, IAttributeParser> equalAttributeRegistry;
    Map<Class, IAttributeParser> notEqualAttributeRegistry;
    Map<Class, IAttributeParser> greaterThanAttributeRegistry;
    Map<Class, IAttributeParser> greaterThanOrEqualToAttributeRegistry;
    Map<Class, IAttributeParser> lessThanAttributeRegistry;
    Map<Class, IAttributeParser> lessThanOrEqualToAttributeRegistry;

    public AttributeParserManager() {
        this.equalAttributeRegistry = new HashMap<>();
        this.notEqualAttributeRegistry = new HashMap<>();
        this.greaterThanAttributeRegistry = new HashMap<>();
        this.greaterThanOrEqualToAttributeRegistry = new HashMap<>();
        this.lessThanAttributeRegistry = new HashMap<>();
        this.lessThanOrEqualToAttributeRegistry = new HashMap<>();
        this.registerEqualDataTypes();
        this.registerNotEqualDataTypes();
        this.registerGreaterThanDataTypes();
        this.registerGreaterThanOrEqualToDataTypes();
        this.registerLessThanDataTypes();
        this.registerLessThanOrEqualToDataTypes();
    }

    // Method
    // Static method to create instance of Singleton class
    public static AttributeParserManager getAttributeParserManagerInstance() {
        // To ensure only one instance is created
        if (singleInstance == null) {
            singleInstance = new AttributeParserManager();
        }
        return singleInstance;
    }

    private void registerEqualDataTypes() {
        this.registerAttributeParser(EQUAL, Boolean.class, new BooleanAttributeParser());
        this.registerAttributeParser(EQUAL, Byte.class, new ByteAttributeParser());
        this.registerAttributeParser(EQUAL, Short.class, new ShortAttributeParser());
        this.registerAttributeParser(EQUAL, Integer.class, new IntegerAttributeParser());
        this.registerAttributeParser(EQUAL, Long.class, new LongAttributeParser());
        this.registerAttributeParser(EQUAL, Float.class, new FloatAttributeParser());
        this.registerAttributeParser(EQUAL, Double.class, new DoubleAttributeParser());
        this.registerAttributeParser(EQUAL, BigDecimal.class, new BigDecimalAttributeParser());
        this.registerAttributeParser(EQUAL, Date.class, new DateAttributeParser());
        this.registerAttributeParser(EQUAL, LocalDateTime.class, new LocalDateTimeAttributeParser());
        this.registerAttributeParser(EQUAL, LocalDate.class, new LocalDateAttributeParser());
        this.registerAttributeParser(EQUAL, Timestamp.class, new TimeStampAttributeParser());
    }

    private void registerNotEqualDataTypes() {
        this.registerAttributeParser(NOT_EQUAL, Boolean.class, new BooleanAttributeParser());
        this.registerAttributeParser(NOT_EQUAL, Byte.class, new ByteAttributeParser());
        this.registerAttributeParser(NOT_EQUAL, Short.class, new ShortAttributeParser());
        this.registerAttributeParser(NOT_EQUAL, Integer.class, new IntegerAttributeParser());
        this.registerAttributeParser(NOT_EQUAL, Long.class, new LongAttributeParser());
        this.registerAttributeParser(NOT_EQUAL, Float.class, new FloatAttributeParser());
        this.registerAttributeParser(NOT_EQUAL, Double.class, new DoubleAttributeParser());
        this.registerAttributeParser(NOT_EQUAL, BigDecimal.class, new BigDecimalAttributeParser());
        this.registerAttributeParser(NOT_EQUAL, Date.class, new DateAttributeParser());
        this.registerAttributeParser(NOT_EQUAL, LocalDate.class, new LocalDateAttributeParser());
        this.registerAttributeParser(NOT_EQUAL, Timestamp.class, new TimeStampAttributeParser());
    }

    private void registerGreaterThanDataTypes() {
        this.registerAttributeParser(Constants.GREATER_THAN, Integer.class, new IntegerAttributeParser());
        this.registerAttributeParser(Constants.GREATER_THAN, Long.class, new LongAttributeParser());
        this.registerAttributeParser(Constants.GREATER_THAN, Float.class, new FloatAttributeParser());
        this.registerAttributeParser(Constants.GREATER_THAN, Double.class, new DoubleAttributeParser());
        this.registerAttributeParser(Constants.GREATER_THAN, LocalDateTime.class, new LocalDateTimeAttributeParser());
        this.registerAttributeParser(Constants.GREATER_THAN, Date.class, new DateAttributeParser());
        this.registerAttributeParser(Constants.GREATER_THAN, LocalDate.class, new LocalDateAttributeParser());
        this.registerAttributeParser(Constants.GREATER_THAN, Timestamp.class, new TimeStampAttributeParser());
        this.registerAttributeParser(Constants.GREATER_THAN, String.class, new StringAttributeParser());
    }

    private void registerGreaterThanOrEqualToDataTypes() {
        this.registerAttributeParser(GREATER_THAN_OR_EQUAL_TO, Integer.class, new IntegerAttributeParser());
        this.registerAttributeParser(GREATER_THAN_OR_EQUAL_TO, Long.class, new LongAttributeParser());
        this.registerAttributeParser(GREATER_THAN_OR_EQUAL_TO, Float.class, new FloatAttributeParser());
        this.registerAttributeParser(GREATER_THAN_OR_EQUAL_TO, Double.class, new DoubleAttributeParser());
        this.registerAttributeParser(GREATER_THAN_OR_EQUAL_TO, LocalDateTime.class, new LocalDateTimeAttributeParser());
        this.registerAttributeParser(GREATER_THAN_OR_EQUAL_TO, Date.class, new DateAttributeParser());
        this.registerAttributeParser(GREATER_THAN_OR_EQUAL_TO, LocalDate.class, new LocalDateAttributeParser());
        this.registerAttributeParser(GREATER_THAN_OR_EQUAL_TO, Timestamp.class, new TimeStampAttributeParser());
        this.registerAttributeParser(GREATER_THAN_OR_EQUAL_TO, String.class, new StringAttributeParser());
    }

    private void registerLessThanDataTypes() {
        this.registerAttributeParser(Constants.LESS_THAN, Integer.class, new IntegerAttributeParser());
        this.registerAttributeParser(Constants.LESS_THAN, Long.class, new LongAttributeParser());
        this.registerAttributeParser(Constants.LESS_THAN, Float.class, new FloatAttributeParser());
        this.registerAttributeParser(Constants.LESS_THAN, Double.class, new DoubleAttributeParser());
        this.registerAttributeParser(Constants.LESS_THAN, LocalDateTime.class, new LocalDateTimeAttributeParser());
        this.registerAttributeParser(Constants.LESS_THAN, Date.class, new DateAttributeParser());
        this.registerAttributeParser(Constants.LESS_THAN, LocalDate.class, new LocalDateAttributeParser());
        this.registerAttributeParser(Constants.LESS_THAN, Timestamp.class, new TimeStampAttributeParser());
        this.registerAttributeParser(Constants.LESS_THAN, String.class, new StringAttributeParser());
    }


    private void registerLessThanOrEqualToDataTypes() {
        this.registerAttributeParser(Constants.LESS_THAN_OR_EQUAL_TO, Integer.class, new IntegerAttributeParser());
        this.registerAttributeParser(Constants.LESS_THAN_OR_EQUAL_TO, Long.class, new LongAttributeParser());
        this.registerAttributeParser(Constants.LESS_THAN_OR_EQUAL_TO, Float.class, new FloatAttributeParser());
        this.registerAttributeParser(Constants.LESS_THAN_OR_EQUAL_TO, Double.class, new DoubleAttributeParser());
        this.registerAttributeParser(Constants.LESS_THAN_OR_EQUAL_TO, LocalDateTime.class, new LocalDateTimeAttributeParser());
        this.registerAttributeParser(Constants.LESS_THAN_OR_EQUAL_TO, Date.class, new DateAttributeParser());
        this.registerAttributeParser(Constants.LESS_THAN_OR_EQUAL_TO, LocalDate.class, new LocalDateAttributeParser());
        this.registerAttributeParser(Constants.LESS_THAN_OR_EQUAL_TO, Timestamp.class, new TimeStampAttributeParser());
        this.registerAttributeParser(Constants.LESS_THAN_OR_EQUAL_TO, String.class, new StringAttributeParser());
    }

    private void registerAttributeParser(String operation, Class clazz, IAttributeParser attributeParser){
        switch (operation){
            case EQUAL:
                this.registerEqualAttributeParser(clazz, attributeParser);
                break;
            case NOT_EQUAL:
                this.registerNotEqualAttributeParser(clazz, attributeParser);
                break;
            case GREATER_THAN:
                this.registerGreaterThanAttributeParser(clazz, attributeParser);
                break;
            case GREATER_THAN_OR_EQUAL_TO:
                this.registerGreaterThanOrEqualToAttributeParser(clazz, attributeParser);
                break;
            case LESS_THAN:
                this.registerLessThanAttributeParser(clazz, attributeParser);
                break;
            case LESS_THAN_OR_EQUAL_TO:
                this.registerLessThanOrEqualToAttributeParser(clazz, attributeParser);
                break;
        }
    }

    private void registerEqualAttributeParser( Class clazz, IAttributeParser attributeParser ) {
        this.equalAttributeRegistry.put(clazz, attributeParser);
    }

    private void registerNotEqualAttributeParser( Class clazz, IAttributeParser attributeParser ) {
        this.notEqualAttributeRegistry.put(clazz, attributeParser);
    }

    private void registerGreaterThanAttributeParser( Class clazz, IAttributeParser attributeParser ) {
        this.greaterThanAttributeRegistry.put(clazz, attributeParser);
    }

    private void registerGreaterThanOrEqualToAttributeParser( Class clazz, IAttributeParser attributeParser ) {
        this.greaterThanOrEqualToAttributeRegistry.put(clazz, attributeParser);
    }

    private void registerLessThanAttributeParser( Class clazz, IAttributeParser attributeParser ) {
        this.lessThanAttributeRegistry.put(clazz, attributeParser);
    }

    private void registerLessThanOrEqualToAttributeParser( Class clazz, IAttributeParser attributeParser ) {
        this.lessThanOrEqualToAttributeRegistry.put(clazz, attributeParser);
    }


    public Predicate getEqualAttributeValue(String value, Class clazz,
                                            CriteriaBuilder builder, Path<?> propertyPath, String pattern) {
        if (clazz == String.class) {
            return builder.like((jakarta.persistence.criteria.Expression<String>) propertyPath, pattern);
        } else if (clazz.isEnum()) {
            PersistableEnum presPersistableEnum = null;
            Object targetEnumObject = null;
            for (Object enumObject : clazz.getEnumConstants()) {
                presPersistableEnum = (PersistableEnum) enumObject;
                if (presPersistableEnum.getDescription().equals(value))
                    targetEnumObject = enumObject;
            }
            return builder.equal(propertyPath, targetEnumObject);
        } else if (clazz == Timestamp.class || clazz == Date.class) {
            if (pattern.contains(WILDCARD_ASTERISK) || pattern.contains(WILDCARD_PERCENT)){
                Expression<String> stringPath = builder.function(WILDCARD_FORMAT, String.class, propertyPath,
                        builder.literal(DATE_FORMAT_FOR_SEARCH));
                return builder.like(stringPath, pattern);
            }
            else  {
                return builder.equal(propertyPath, this.equalAttributeRegistry.get(clazz).valueOf(value));
            }
        } else {
            return builder.equal(propertyPath, this.equalAttributeRegistry.get(clazz).valueOf(value));
        }
    }


    public Predicate getNotEqualAttributeValue(Class clazz,
                                               CriteriaBuilder  builder, Path<?> propertyPath, List<String> arguments, String pattern) {
        if (clazz == String.class) {
            return builder.notEqual(propertyPath, arguments.get(0));
        }  else if (clazz == Timestamp.class || clazz == Date.class) {
            if (pattern.contains(WILDCARD_ASTERISK) || pattern.contains(WILDCARD_PERCENT)){
                Expression<String> stringPath = builder.function(WILDCARD_FORMAT, String.class, propertyPath,
                        builder.literal(DATE_FORMAT_FOR_SEARCH));
                return builder.notLike(stringPath, pattern);
            }
            else  {
                return builder.notEqual(propertyPath, this.notEqualAttributeRegistry.get(clazz).valueOf(arguments.get(0)));
            }
        } else  {
            return builder.notEqual(propertyPath, this.notEqualAttributeRegistry.get(clazz).valueOf(arguments.get(0)));
        }
    }

    public Predicate getGreaterThanAttributeValue(Class clazz,
                                                  CriteriaBuilder  builder, Path propertyPath, List<String> arguments) {
        IAttributeParser attributeParser = this.greaterThanAttributeRegistry.get(clazz);
        if(clazz == Integer.class)
            return builder.greaterThan(propertyPath, (Integer)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Long.class)
            return builder.greaterThan(propertyPath, (Long)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Float.class)
            return builder.greaterThan(propertyPath, (Float)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Double.class)
            return builder.greaterThan(propertyPath, (Double)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == LocalDateTime.class)
            return builder.greaterThan(propertyPath, (LocalDateTime)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Date.class)
            return builder.greaterThan(propertyPath, (Date)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Timestamp.class)
            return builder.greaterThan(propertyPath, (Timestamp)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == String.class)
            return builder.greaterThan(propertyPath, (String)attributeParser.valueOf(arguments.get(0)));
        else
            return null;
    }

    public Predicate getGreaterThanOrEqualToAttributeValue(Class clazz,
                                                           CriteriaBuilder  builder, Path propertyPath, List<String> arguments) {
        IAttributeParser attributeParser = this.greaterThanAttributeRegistry.get(clazz);
        if(clazz == Integer.class)
            return builder.greaterThanOrEqualTo(propertyPath, (Integer)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Long.class)
            return builder.greaterThanOrEqualTo(propertyPath, (Long)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Float.class)
            return builder.greaterThanOrEqualTo(propertyPath, (Float)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Double.class)
            return builder.greaterThanOrEqualTo(propertyPath, (Double)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == LocalDateTime.class)
            return builder.greaterThanOrEqualTo(propertyPath, (LocalDateTime)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Date.class)
            return builder.greaterThanOrEqualTo(propertyPath, (Date)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Timestamp.class)
            return builder.greaterThanOrEqualTo(propertyPath, (Timestamp)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == String.class)
            return builder.greaterThanOrEqualTo(propertyPath, (String)attributeParser.valueOf(arguments.get(0)));
        else
            return null;
    }

    public Predicate getLessThanAttributeValue(Class clazz,
                                               CriteriaBuilder  builder, Path propertyPath, List<String> arguments) {
        IAttributeParser attributeParser = this.greaterThanAttributeRegistry.get(clazz);
        if(clazz == Integer.class)
            return builder.lessThan(propertyPath, (Integer)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Long.class)
            return builder.lessThan(propertyPath, (Long)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Float.class)
            return builder.lessThan(propertyPath, (Float)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Double.class)
            return builder.lessThan(propertyPath, (Double)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == LocalDateTime.class)
            return builder.lessThan(propertyPath, (LocalDateTime)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Date.class)
            return builder.lessThan(propertyPath, (Date)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Timestamp.class)
            return builder.lessThan(propertyPath, (Timestamp)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == String.class)
            return builder.lessThan(propertyPath, (String)attributeParser.valueOf(arguments.get(0)));
        else
            return null;
    }

    public Predicate getLessThanOrEqualToAttributeValue(Class clazz,
                                                        CriteriaBuilder  builder, Path propertyPath, List<String> arguments) {
        IAttributeParser attributeParser = this.greaterThanAttributeRegistry.get(clazz);
        if(clazz == Integer.class)
            return builder.lessThanOrEqualTo(propertyPath, (Integer)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Long.class)
            return builder.lessThanOrEqualTo(propertyPath, (Long)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Float.class)
            return builder.lessThanOrEqualTo(propertyPath, (Float)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Double.class)
            return builder.lessThanOrEqualTo(propertyPath, (Double)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == LocalDateTime.class)
            return builder.lessThanOrEqualTo(propertyPath, (LocalDateTime)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Date.class)
            return builder.lessThanOrEqualTo(propertyPath, (Date)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == Timestamp.class)
            return builder.lessThanOrEqualTo(propertyPath, (Timestamp)attributeParser.valueOf(arguments.get(0)));
        else if(clazz == String.class)
            return builder.lessThanOrEqualTo(propertyPath, (String)attributeParser.valueOf(arguments.get(0)));
        else
            return null;
    }

    class BooleanAttributeParser implements IAttributeParser {
        @Override
        public Boolean valueOf(String value) {
            return Boolean.parseBoolean(value);
        }
    }

    class ByteAttributeParser implements IAttributeParser {
        @Override
        public Byte valueOf(String value) {
            return Byte.parseByte(value);
        }
    }

    class ShortAttributeParser implements IAttributeParser {
        @Override
        public Short valueOf(String value) {
            return Short.parseShort(value);
        }
    }

    class IntegerAttributeParser implements IAttributeParser {
        @Override
        public Integer valueOf(String value) {
            return Integer.parseInt(value);
        }
    }

    class LongAttributeParser implements IAttributeParser {
        @Override
        public Long valueOf(String value) {
            return Long.parseLong(value);
        }
    }

    class FloatAttributeParser implements IAttributeParser {
        @Override
        public Float valueOf(String value) {
            return Float.parseFloat(value);
        }
    }

    class DoubleAttributeParser implements IAttributeParser {
        @Override
        public Double valueOf(String value) {
            return Double.parseDouble(value);
        }
    }

    class LocalDateTimeAttributeParser implements IAttributeParser {
        @Override
        public LocalDateTime valueOf(String value) {
            return LocalDateTime.parse(value);
        }
    }

    class BigDecimalAttributeParser implements IAttributeParser {
        @Override
        public BigDecimal valueOf(String value) {
            return new BigDecimal(value);
        }
    }

    class DateAttributeParser implements IAttributeParser {
        @Override
        public Date valueOf(String value) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(com.crichype.common.constants.Constants.DATE_FORMAT_FOR_SEARCH);
            try {
                return simpleDateFormat.parse(value);
            } catch (ParseException exception) {
                throw new IllegalArgumentException("Invalid date format:" + value, exception);
            }
        }
    }

}

class LocalDateAttributeParser implements IAttributeParser {
    @Override
    public LocalDate valueOf(String value) {
        return LocalDate.parse(value);
    }
}

class TimeStampAttributeParser implements IAttributeParser {
    @Override
    public Timestamp valueOf(String value) {
        return Timestamp.valueOf(value);
    }
}

class StringAttributeParser implements IAttributeParser {
    @Override
    public Object valueOf(String value) {
        return value;
    }
}