package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.ActivitePedagogiqueDto;
import com.inatec.courseservice.entity.ActivitePedagogique;
import org.springframework.stereotype.Component;

@Component
public class ActivitePedagogiqueMapper {
    public ActivitePedagogiqueDto toDto(ActivitePedagogique entity) {
        ActivitePedagogiqueDto dto = new ActivitePedagogiqueDto();
        dto.setId(entity.getId());
        dto.setModuleId(entity.getModule() != null ? entity.getModule().getId() : null);
        dto.setModuleTitre(entity.getModule() != null ? entity.getModule().getTitre() : null);
        dto.setType(entity.getType());
        dto.setTitre(entity.getTitre());
        dto.setInstructions(entity.getInstructions());
        dto.setDureeEstimee(entity.getDureeEstimee());
        dto.setContenuInteractif(entity.getContenuInteractif());
        dto.setDifficulte(entity.getDifficulte());
        dto.setOrdre(entity.getOrdre());
        dto.setComplexiteEvaluee(entity.evaluerComplexite());
        return dto;
    }
}
