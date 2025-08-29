package com.crichype.common.listener;

import com.crichype.common.events.EntityChangeEvent;
import com.crichype.common.utilities.DateTimeFormatUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Table;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.Hibernate;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.sql.Timestamp;
import java.util.Optional;

@Component
@Slf4j
public class EntityChangeEventListener {

    @PersistenceContext
    private EntityManager entityManager;

    @EventListener
    public void handleEntityUpdate(EntityChangeEvent<?> event) {
        Optional.ofNullable(event)
                .map(EntityChangeEvent::getEntity)
                .ifPresent(entity -> {
                    var actualClass = Hibernate.getClass(entity); // Avoid proxy issues
                    getEntityId(entity).ifPresent(id ->
                            updateModifiedDate(actualClass, id, DateTimeFormatUtils.getCurrentTimestamp())
                    );
                });
    }

    @Transactional
    public void updateModifiedDate(Class<?> entityClass, Object id, Timestamp timestamp) {
        var tableName = resolveTableName(entityClass);
        var sql = "UPDATE %s SET ModifiedDate = :timestamp WHERE Id = :id".formatted(tableName);
        entityManager.createNativeQuery(sql)
                .setParameter("timestamp", timestamp)
                .setParameter("id", id)
                .executeUpdate();
    }

    private Optional<Object> getEntityId(Object entity) {
        try {
            Method getIdMethod = Hibernate.getClass(entity).getMethod("getId");
            return Optional.ofNullable(getIdMethod.invoke(entity));
        } catch (Exception e) {
            log.warn("Could not retrieve ID from {}", entity.getClass().getSimpleName(), e);
            return Optional.empty();
        }
    }

    private String resolveTableName(Class<?> entityClass) {
        return Optional.ofNullable(entityClass.getAnnotation(Table.class))
                .map(Table::name)
                .filter(name -> !name.isBlank())
                .orElse(entityClass.getSimpleName());
    }
}