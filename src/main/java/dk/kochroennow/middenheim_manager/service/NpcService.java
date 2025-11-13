package dk.kochroennow.middenheim_manager.service;

import dk.kochroennow.middenheim_manager.dao.NpcDao;
import dk.kochroennow.middenheim_manager.dao.model.NPC;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class NpcService {
    private final NpcDao npcDao;

    public void delete(NPC npc) { npcDao.delete(npc); }
    public Optional<NPC> findById(long id) { return npcDao.findById(id); }
    public NPC save(NPC npc) { return npcDao.save(npc); }
}
