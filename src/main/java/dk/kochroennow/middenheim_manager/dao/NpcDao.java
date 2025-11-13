package dk.kochroennow.middenheim_manager.dao;

import dk.kochroennow.middenheim_manager.dao.model.NPC;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NpcDao extends JpaRepository<NPC, Long> {
    void delete(NPC npc);
    Optional<NPC> findById(long id);
    NPC save(NPC npc);
}
