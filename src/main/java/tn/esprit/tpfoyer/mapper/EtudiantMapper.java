package tn.esprit.tpfoyer.mapper;

import tn.esprit.tpfoyer.dto.EtudiantDTO;
import tn.esprit.tpfoyer.entity.Etudiant;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe de mapping manuel entre l'entité Etudiant et le DTO EtudiantDTO
 */
public class EtudiantMapper {

    public static EtudiantDTO toDTO(Etudiant etudiant) {
        if (etudiant == null) {
            return null;
        }

        EtudiantDTO dto = new EtudiantDTO();
        dto.setIdEtudiant(etudiant.getIdEtudiant());
        dto.setNomEt(etudiant.getNomEt());
        dto.setPrenomEt(etudiant.getPrenomEt());
        dto.setCin(etudiant.getCin());
        dto.setEcole(etudiant.getEcole());
        dto.setDateNaissance(etudiant.getDateNaissance());

        if (etudiant.getReservations() != null) {
            dto.setNombreReservations(etudiant.getReservations().size());
        }

        return dto;
    }

    public static Etudiant toEntity(EtudiantDTO dto) {
        if (dto == null) {
            return null;
        }

        Etudiant etudiant = new Etudiant();
        etudiant.setIdEtudiant(dto.getIdEtudiant());
        etudiant.setNomEt(dto.getNomEt());
        etudiant.setPrenomEt(dto.getPrenomEt());
        etudiant.setCin(dto.getCin());
        etudiant.setEcole(dto.getEcole());
        etudiant.setDateNaissance(dto.getDateNaissance());

        return etudiant;
    }

    public static List<EtudiantDTO> toDTOList(List<Etudiant> etudiants) {
        if (etudiants == null) {
            return null;
        }
        return etudiants.stream()
                .map(EtudiantMapper::toDTO)
                .collect(Collectors.toList());
    }

    public static List<Etudiant> toEntityList(List<EtudiantDTO> dtos) {
        if (dtos == null) {
            return null;
        }
        return dtos.stream()
                .map(EtudiantMapper::toEntity)
                .collect(Collectors.toList());
    }

    public static void updateEntityFromDTO(EtudiantDTO dto, Etudiant etudiant) {
        if (dto == null || etudiant == null) {
            return;
        }

        etudiant.setNomEt(dto.getNomEt());
        etudiant.setPrenomEt(dto.getPrenomEt());
        etudiant.setCin(dto.getCin());
        etudiant.setEcole(dto.getEcole());
        etudiant.setDateNaissance(dto.getDateNaissance());
    }
}
