package com.niv3D.jpaspec.entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@MappedSuperclass
public abstract class BaseEntity {

    public static final String ID = "id";
    public static final String CREATED_AT = "created_at";
    public static final String MODIFIED_AT = "modified_at";
    public static final String CREATED_BY = "created_by";
    public static final String MODIFIED_BY = "modified_by";

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = ID)
    private UUID id;

    @Column(name = CREATED_AT)
    private LocalDateTime createdAt;

    @Column(name = MODIFIED_AT)
    private LocalDateTime modifiedAt;

    @Column(name = CREATED_BY)
    private UUID createdBy;

    @Column(name = MODIFIED_BY)
    private UUID modifiedBy;
}
