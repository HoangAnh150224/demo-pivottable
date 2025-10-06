package com.pivottable.entity;

import io.jmix.core.annotation.DeletedBy;
import io.jmix.core.annotation.DeletedDate;
import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.math.BigDecimal;
import java.time.DayOfWeek; // giữ nguyên import như bạn muốn, dù không dùng
import java.time.LocalDateTime;
import java.util.UUID;



@JmixEntity
@Table(name = "TIP_INFO")
@Entity(name = "pivottable_TipInfo")
public class TipInfo {

    @Id
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    private UUID id;

    @Version
    @Column(name = "VERSION", nullable = false)
    private Integer version;

    // Audit (giữ nguyên import Spring Data theo ý bạn)
    @CreatedBy
    @Column(name = "CREATED_BY", length = 50)
    private String createdBy;

    @CreatedDate
    @Column(name = "CREATED_DATE")
    private LocalDateTime createdDate;

    @LastModifiedBy
    @Column(name = "LAST_MODIFIED_BY", length = 50)
    private String lastModifiedBy;

    @LastModifiedDate
    @Column(name = "LAST_MODIFIED_DATE")
    private LocalDateTime lastModifiedDate;

    // Soft delete
    @DeletedBy
    @Column(name = "DELETED_BY", length = 50)
    private String deletedBy;

    @DeletedDate
    @Column(name = "DELETED_DATE")
    private LocalDateTime deletedDate;

    // Business fields
    @NotNull
    @Column(name = "TOTAL_BILL", precision = 19, scale = 2, nullable = false)
    private BigDecimal totalBill;

    @NotNull
    @Column(name = "TIP", precision = 19, scale = 2, nullable = false)
    private BigDecimal tip;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "SEX", nullable = false, length = 10, columnDefinition = "varchar(10)")
    private Sex sex;

    @Column(name = "SMOKER", nullable = false)   // muốn bắt buộc chọn thì để NOT NULL
    @Enumerated(EnumType.STRING)
    private SmokingStatus smoker;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "DAY", nullable = false, length = 10, columnDefinition = "varchar(10)")
    private Day day;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "TIME", nullable = false, length = 10, columnDefinition = "varchar(10)")
    private MealTime time;

    @NotNull
    @Column(name = "SIZE_", nullable = false)
    private Integer size;

    @InstanceName
    @Column(name = "NAME", length = 100)
    private String name;

    // Getters & setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public Integer getVersion() { return version; }
    public void setVersion(Integer version) { this.version = version; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }

    public String getLastModifiedBy() { return lastModifiedBy; }
    public void setLastModifiedBy(String lastModifiedBy) { this.lastModifiedBy = lastModifiedBy; }

    public LocalDateTime getLastModifiedDate() { return lastModifiedDate; }
    public void setLastModifiedDate(LocalDateTime lastModifiedDate) { this.lastModifiedDate = lastModifiedDate; }

    public String getDeletedBy() { return deletedBy; }
    public void setDeletedBy(String deletedBy) { this.deletedBy = deletedBy; }

    public LocalDateTime getDeletedDate() { return deletedDate; }
    public void setDeletedDate(LocalDateTime deletedDate) { this.deletedDate = deletedDate; }

    public BigDecimal getTotalBill() { return totalBill; }
    public void setTotalBill(BigDecimal totalBill) { this.totalBill = totalBill; }

    public BigDecimal getTip() { return tip; }
    public void setTip(BigDecimal tip) { this.tip = tip; }

    public Sex getSex() { return sex; }
    public void setSex(Sex sex) { this.sex = sex; }

    public SmokingStatus getSmoker() { return smoker; }
    public void setSmoker(SmokingStatus smoker) { this.smoker = smoker; }

    public Day getDay() { return day; }                 // <-- trả về Day
    public void setDay(Day day) { this.day = day; }     // <-- nhận Day

    public MealTime getTime() { return time; }
    public void setTime(MealTime time) { this.time = time; }

    public Integer getSize() { return size; }
    public void setSize(Integer size) { this.size = size; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
