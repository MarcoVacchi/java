package org.lessons.java.project_final_auto_java.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.lessons.java.project_final_auto_java.dto.AutoResponseDTO;
import org.lessons.java.project_final_auto_java.dto.OptionalAutoDTO;
import org.lessons.java.project_final_auto_java.dto.RecensioneAutoDTO;
import org.lessons.java.project_final_auto_java.model.Automobile;
import org.lessons.java.project_final_auto_java.repository.AutomobileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AutomobileService {
    @Autowired
    private AutomobileRepository automobileRepository;

    public List<Automobile> findAll() {
        return automobileRepository.findAll();
    }

    public List<Automobile> findByModelloContaining(String modello) {
        return automobileRepository.findByModelloContainingIgnoreCase(modello);
    }

    public Automobile findById(Integer id) {

        return automobileRepository.findById(id).get();
    }

    public Optional<Automobile> getById(Integer id) {
        return automobileRepository.findById(id);
    }

    public Automobile create(Automobile auto) {
        return automobileRepository.save(auto);
    }

    public Automobile update(Automobile auto) {
        return automobileRepository.save(auto);
    }

    public void deleteById(Integer id) {
        automobileRepository.deleteById(id);
    }

    public static AutoResponseDTO toDto(Automobile automobile) {
        AutoResponseDTO dto = new AutoResponseDTO();

        dto.setId(automobile.getId());
        dto.setModello(automobile.getModello());
        dto.setMarca(automobile.getMarca());
        dto.setPrezzo(automobile.getPrezzo());
        dto.setAnnoProduzione(automobile.getAnnoProduzione());
        dto.setCarburante(automobile.getCarburante());
        dto.setTrasmissione(automobile.getTrasmissione());
        dto.setImmagineUrl(automobile.getImmagineUrl());
        dto.setDescrizione(automobile.getDescrizione());

        if (automobile.getOptionalList() != null) {
            dto.setOptionals(
                    automobile.getOptionalList().stream()
                            .map(opt -> {
                                OptionalAutoDTO optDto = new OptionalAutoDTO();
                                optDto.setId(opt.getId());
                                optDto.setNome(opt.getNome());
                                return optDto;
                            })
                            .collect(Collectors.toList()));
        }

        if (automobile.getRecensioni() != null) {
            dto.setRecensioni(
                    automobile.getRecensioni().stream()
                            .map(rec -> {
                                RecensioneAutoDTO recDto = new RecensioneAutoDTO();
                                recDto.setId(rec.getId());
                                recDto.setDescrizione(rec.getDescrizione());
                                recDto.setValutazione(rec.getValutazione());
                                return recDto;
                            })
                            .collect(Collectors.toList()));
        }

        return dto;
    }

}
