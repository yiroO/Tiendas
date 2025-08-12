package com.cloe.courier.model.entity.base;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@MappedSuperclass
public abstract class AliveEntity extends BaseEntity {

    @Column(nullable = false, columnDefinition = "bit default 1")
    private boolean alive;

    @Column(length = 50, nullable = false)
    private String lastModifiedBy;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSZ")
    @Temporal(TemporalType.TIMESTAMP)
    private LocalDateTime lastModifiedDate;

    public String getLastModifiedDate() {
        return this.lastModifiedDate != null ? this.lastModifiedDate.toString() : null;
    }

    @JsonIgnore
    public LocalDateTime getRLastModifiedDate() {
        return this.lastModifiedDate;
    }

    @PrePersist
    @Override
    public void prePersist() {
        super.prePersist();
        this.alive = true;
        this.lastModifiedBy = super.getUserInSession();
        this.lastModifiedDate = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.lastModifiedBy = super.getUserInSession();
        this.lastModifiedDate = LocalDateTime.now();
    }
}
