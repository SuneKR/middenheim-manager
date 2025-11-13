package dk.kochroennow.middenheim_manager.dao.model;

import dk.kochroennow.middenheim_manager.dao.enums.RelationType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@AllArgsConstructor
@Data
@Entity
@NoArgsConstructor
@Table(name = "relation")
public class Relation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "target_npc_id", nullable = false)
    private NPC sourceNpc;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "target_npc_id", nullable = false)
    private NPC targetNpc;

    @Enumerated(EnumType.STRING)
    @Column(name = "relation_type", nullable = false)
    private RelationType relationType;

    @Column(name = "colour", length = 7)
    private String colour; //hex colours

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "is_visible", nullable = false)
    private boolean isVisible = true;

    @Column(name = "is_bidirectional")
    private boolean isBirectional = false;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "created_by")
    private String createdBy;

    //validation
    @PrePersist
    @PreUpdate
    private void validateRelation() {
        if (sourceNpc != null && targetNpc != null && sourceNpc.getId().equals(targetNpc.getId())) {
            throw new IllegalStateException("En NPC kan ikke have en relation til sig selv");
        }

        if (colour == null && relationType != null) {
            colour = relationType.getDefaultColor();
        }
    }
}
