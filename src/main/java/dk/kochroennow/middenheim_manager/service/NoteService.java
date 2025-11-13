package dk.kochroennow.middenheim_manager.service;

import dk.kochroennow.middenheim_manager.dao.NoteDao;
import dk.kochroennow.middenheim_manager.dao.model.Note;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class NoteService {
    private final NoteDao noteDao;

    public void delete(Note note) { noteDao.delete(note); }
    public Optional<Note> findById(long id) { return noteDao.findById(id); }
    public Note save(Note note) { return noteDao.save(note); }

}
