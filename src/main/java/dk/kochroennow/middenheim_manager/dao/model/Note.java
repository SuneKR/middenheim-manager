package dk.kochroennow.middenheim_manager.dao.model;

import dk.kochroennow.middenheim_manager.dao.enums.AuthorType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@AllArgsConstructor
@Data
@Entity
@NoArgsConstructor
@Table(name = "note")
public class Note {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "npc_id", nullable = false)
    private NPC npc;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @Column(nullable = false)
    private String author; // Kan være "GM" eller NPC navn

    @Enumerated(EnumType.STRING)
    @Column(name = "author_type", nullable = false)
    private AuthorType authorType;

    @Column(name = "is_visible_to_players", nullable = false)
    private Boolean isVisibleToPlayers = true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public static Note createGMNote(NPC npc, String content, String gmUsername) {
        Note note = new Note();
        note.setNpc(npc);
        note.setContent(content);
        note.setAuthor(gmUsername);
        note.setAuthorType(AuthorType.GM);
        note.setIsVisibleToPlayers(false);
        return note;
    }

    public static Note createNPCNote(NPC npc, String content) {
        Note note = new Note();
        note.setNpc(npc);
        note.setContent(content);
        note.setAuthor(npc.getName());
        note.setAuthorType(AuthorType.NPC);
        note.setIsVisibleToPlayers(true);
        return note;
    }

    public static Note createPlayerNote(NPC npc, String content, String playerName) {
        Note note = new Note();
        note.setNpc(npc);
        note.setContent(content);
        note.setAuthor(playerName);
        note.setAuthorType(AuthorType.PLAYER);
        note.setIsVisibleToPlayers(true);
        return note;
    }
}
