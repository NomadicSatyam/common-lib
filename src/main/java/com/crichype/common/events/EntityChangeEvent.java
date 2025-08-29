package com.crichype.common.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.io.Serializable;


import lombok.Getter;

@Getter
public class EntityChangeEvent<T> {
    private final T entity;
    public EntityChangeEvent(T entity) {
        this.entity = entity;
    }
}