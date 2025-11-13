package dk.kochroennow.middenheim_manager.dao;

import dk.kochroennow.middenheim_manager.dao.model.Relation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RelationDAO extends JpaRepository<Relation, Long> {
    void delete(Relation relation);
    Optional<Relation> findById(long id);
    Relation save(Relation relation);
}
