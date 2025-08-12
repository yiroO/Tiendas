package com.cloe.courier.model.entity.base;

import com.cloe.courier.model.BaseModel;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDateTime;

@Getter
@Setter
@MappedSuperclass
public abstract class BaseEntity extends BaseModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(length = 50, nullable = false)
    private String createdBy;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSZ")
    @Temporal(TemporalType.TIMESTAMP)
    private LocalDateTime createdDate;

    public String getCreatedDate() {
        return this.createdDate != null ? this.createdDate.toString() : null;
    }

    @JsonIgnore
    public LocalDateTime getRCreatedDate() {
        return this.createdDate;
    }

    @PrePersist
    public void prePersist() {
        this.createdBy = this.getUserInSession();
        this.createdDate = LocalDateTime.now();
    }

    public String getUserInSession() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated()) {
            return auth.getName();
        }
        return "System";
    }
}
