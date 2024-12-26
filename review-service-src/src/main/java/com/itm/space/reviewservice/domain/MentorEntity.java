package com.itm.space.reviewservice.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@ToString
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "mentor")
public class MentorEntity extends BaseEntity {

    @Column(name = "is_archived", nullable = false, columnDefinition = "false")
    private boolean is_archived;

    @Column(name = "first_name", nullable = false)
    private String first_name;

    @Column(name = "middle_name", nullable = false)
    private String middle_name;

    @Column(name = "last_name", nullable = false)
    private String last_name;

    @Column(name = "created_at", nullable = false)
    @CreationTimestamp
    @Setter(AccessLevel.NONE)
    private Instant created_at;

    @Column(name = "updated_at", nullable = false)
    @UpdateTimestamp
    @Setter(AccessLevel.NONE)
    private Instant updated_at;

    @OneToMany(mappedBy = "mentor_id", cascade = CascadeType.ALL)
    private List<Slot> slotEntities;

    @OneToMany(mappedBy = "mentor_id", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ReviewEntity> reviews;

    @OneToMany(mappedBy = "mentor_id", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<GroupToMentorEntity> groups;
}
