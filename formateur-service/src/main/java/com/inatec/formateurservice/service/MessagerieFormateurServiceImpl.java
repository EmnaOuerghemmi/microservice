package com.inatec.formateurservice.service;

import org.springframework.stereotype.Service;
import com.inatec.formateurservice.entity.Formateur;
import com.inatec.formateurservice.entity.MessagerieFormateur;
import com.inatec.formateurservice.repository.FormateurRepository;
import com.inatec.formateurservice.repository.MessagerieFormateurRepository;
import com.inatec.formateurservice.dto.MessagerieFormateurCreateDto;
import com.inatec.formateurservice.dto.MessagerieFormateurDto;
import com.inatec.formateurservice.mapper.MessagerieFormateurMapper;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MessagerieFormateurServiceImpl implements MessagerieFormateurService {

    private final MessagerieFormateurRepository messagerieRepository;
    private final FormateurRepository formateurRepository;
    private final MessagerieFormateurMapper messagerieMapper;

    public MessagerieFormateurServiceImpl(MessagerieFormateurRepository messagerieRepository,
                                         FormateurRepository formateurRepository,
                                         MessagerieFormateurMapper messagerieMapper) {
        this.messagerieRepository = messagerieRepository;
        this.formateurRepository = formateurRepository;
        this.messagerieMapper = messagerieMapper;
    }

    @Override
    public List<MessagerieFormateurDto> getAllMessages() {
        return messagerieRepository.findAll().stream()
                .map(messagerieMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public MessagerieFormateurDto getMessageById(Long id) {
        MessagerieFormateur message = messagerieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message non trouvé avec l'id: " + id));
        return messagerieMapper.toDto(message);
    }

    @Override
    public List<MessagerieFormateurDto> getMessagesByFormateur(Long formateurId) {
        return messagerieRepository.findByFormateurId(formateurId).stream()
                .map(messagerieMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<MessagerieFormateurDto> getMessagesByDestinataire(Long destinataireId) {
        return messagerieRepository.findByDestinataireId(destinataireId).stream()
                .map(messagerieMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<MessagerieFormateurDto> getMessagesNonLus(Long destinataireId) {
        return messagerieRepository.findByDestinataireIdAndLu(destinataireId, false).stream()
                .map(messagerieMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public MessagerieFormateurDto createMessage(MessagerieFormateurCreateDto createDto) {
        MessagerieFormateur message = new MessagerieFormateur();
        message.setSujet(createDto.getSujet());
        message.setMessage(createDto.getMessage());
        message.setPriorite(createDto.getPriorite());
        message.setType(createDto.getType());
        message.setPieceJointe(createDto.getPieceJointe());
        message.setDestinataireId(createDto.getDestinataireId());

        if (createDto.getFormateurId() != null) {
            Formateur formateur = formateurRepository.findById(createDto.getFormateurId())
                    .orElseThrow(() -> new RuntimeException("Formateur non trouvé"));
            message.setFormateur(formateur);
        }

        if (createDto.getMessageParentId() != null) {
            MessagerieFormateur parent = messagerieRepository.findById(createDto.getMessageParentId())
                    .orElseThrow(() -> new RuntimeException("Message parent non trouvé"));
            message.setMessageParent(parent);
        }

        MessagerieFormateur saved = messagerieRepository.save(message);
        return messagerieMapper.toDto(saved);
    }

    @Override
    public MessagerieFormateurDto updateMessage(Long id, MessagerieFormateurCreateDto updateDto) {
        MessagerieFormateur message = messagerieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message non trouvé avec l'id: " + id));

        message.setSujet(updateDto.getSujet());
        message.setMessage(updateDto.getMessage());
        message.setPriorite(updateDto.getPriorite());
        message.setType(updateDto.getType());
        message.setPieceJointe(updateDto.getPieceJointe());

        MessagerieFormateur updated = messagerieRepository.save(message);
        return messagerieMapper.toDto(updated);
    }

    @Override
    public void deleteMessage(Long id) {
        messagerieRepository.deleteById(id);
    }

    @Override
    public MessagerieFormateurDto marquerCommeLu(Long id) {
        MessagerieFormateur message = messagerieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message non trouvé"));
        message.marquerCommeLu();
        MessagerieFormateur updated = messagerieRepository.save(message);
        return messagerieMapper.toDto(updated);
    }

    @Override
    public MessagerieFormateurDto archiverMessage(Long id) {
        MessagerieFormateur message = messagerieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message non trouvé"));
        message.archiver();
        MessagerieFormateur updated = messagerieRepository.save(message);
        return messagerieMapper.toDto(updated);
    }
}
