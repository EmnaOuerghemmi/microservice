package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.ModuleCoursDto;
import com.inatec.courseservice.entity.ModuleCours;
import org.springframework.stereotype.Component;

@Component
public class ModuleCoursMapper {
    public ModuleCoursDto toDto(ModuleCours entity) {
        ModuleCoursDto dto = new ModuleCoursDto();
        dto.setId(entity.getId());
        dto.setCoursId(entity.getCours() != null ? entity.getCours().getId() : null);
        dto.setCoursTitre(entity.getCours() != null ? entity.getCours().getTitre() : null);
        dto.setTitre(entity.getTitre());
        dto.setDescription(entity.getDescription());
        dto.setOrdre(entity.getOrdre());
        dto.setDureeEstimee(entity.getDureeEstimee());
        dto.setCouleur(entity.getCouleur());
        dto.setIcone(entity.getIcone());
        dto.setChargeEstimee(entity.estimerCharge());
        return dto;
    }
}
