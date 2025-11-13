package dk.kochroennow.middenheim_manager.dao;

import dk.kochroennow.middenheim_manager.dao.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NoteDao extends JpaRepository<NoteDao, Long> {
    void delete(Note note);
    Optional<Note> findById(long id);
    Note save(Note note);
}
