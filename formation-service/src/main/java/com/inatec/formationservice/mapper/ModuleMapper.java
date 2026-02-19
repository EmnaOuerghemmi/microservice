package com.inatec.formationservice.mapper;

import com.inatec.formationservice.dto.ModuleDto;
import com.inatec.formationservice.entity.Module;
import org.springframework.stereotype.Component;

@Component
public class ModuleMapper {
    public ModuleDto toDto(Module module) {
        if (module == null) return null;
        ModuleDto dto = new ModuleDto();
        dto.setId(module.getId());
        dto.setTitre(module.getTitre());
        dto.setDescription(module.getDescription());
        dto.setDuree(module.getDuree());
        dto.setOrdreAffichage(module.getOrdreAffichage());
        dto.setObjectifs(module.getObjectifs());
        dto.setDateCreation(module.getDateCreation());
        if (module.getFormation() != null) {
            dto.setFormationId(module.getFormation().getId());
            dto.setFormationTitre(module.getFormation().getTitre());
        }
        return dto;
    }
}
