package dk.kochroennow.middenheim_manager.dao.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Data
@Entity
@NoArgsConstructor
@Table(name = "npc")
public class NPC {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "is_visible_to_players", nullable = false)
    private Boolean isVisibleToPlayers = false;

    @Column(name = "created_by")
    private String createdBy; // GM username

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "npc", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Note> notes = new ArrayList<>();

    @OneToMany(mappedBy = "sourceNpc", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Relation> outgoingRelations = new ArrayList<>();

    @OneToMany(mappedBy = "targetNpc", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Relation> incomingRelations = new ArrayList<>();

    // Helper methods
    public void addNote(Note note) {
        notes.add(note);
        note.setNpc(this);
    }

    public void removeNote(Note note) {
        notes.remove(note);
        note.setNpc(null);
    }

    public void addOutgoingRelation(Relation relation) {
        outgoingRelations.add(relation);
        relation.setSourceNpc(this);
    }

    public void removeOutgoingRelation(Relation relation) {
        outgoingRelations.remove(relation);
        relation.setSourceNpc(null);
    }
}
