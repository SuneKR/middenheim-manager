package dk.kochroennow.middenheim_manager.service;

import dk.kochroennow.middenheim_manager.dao.RelationDAO;
import dk.kochroennow.middenheim_manager.dao.model.Relation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class RelationService {

    private final RelationDAO relationDAO;

    public void delete(Relation relation) { relationDAO.delete(relation); }
    public Optional<Relation> findById(long id) { return relationDAO.findById(id); }
    public Relation save(Relation relation) { return relationDAO.save(relation); }
}
