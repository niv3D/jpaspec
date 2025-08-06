package com.niv3D.jpaspec.specification;

import com.niv3D.jpaspec.entity.BaseEntity;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static com.niv3D.jpaspec.entity.BaseEntity.*;

public abstract class SpecificationBuilder<T extends BaseEntity> {

    protected Specification<T> specification;

    public void and(Specification<T> spec) {
        specification = specification == null ? spec : specification.and(spec);
    }

    public void or(Specification<T> spec) {
        specification = specification == null ? spec : specification.or(spec);
    }

    public Specification<T> build() {
        return specification;
    }

    public SpecificationBuilder<T> in(List<UUID> uuids) {
        and((root, query, criteriaBuilder) -> root.get(ID).in(uuids));
        return this;
    }

    public SpecificationBuilder<T> notIn(List<UUID> uuids) {
        and((root, query, criteriaBuilder) -> root.get(ID).in(uuids).not());
        return this;
    }

    public SpecificationBuilder<T> createdBetween(LocalDateTime start, LocalDateTime end) {
        and((root, query, criteriaBuilder) -> criteriaBuilder.between(root.get(CREATED_AT), start, end));
        return this;
    }

    public SpecificationBuilder<T> modifiedBetween(LocalDateTime start, LocalDateTime end) {
        and((root, query, criteriaBuilder) -> criteriaBuilder.between(root.get(MODIFIED_AT), start, end));
        return this;
    }

}
