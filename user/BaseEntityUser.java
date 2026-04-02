package com.emir.usersystem.user;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public class BaseEntityUser{
    @CreatedDate
    @Column(updatable = false)
    LocalDateTime cretedtime;

    @CreatedBy
    @Column(updatable = false)
    String Createdby;

    @LastModifiedDate
    @Column(insertable = false)
    LocalDateTime lastmodifieddate;

    @LastModifiedBy
    @Column(insertable = false)
        String lastmodifiedby;

}
