package tn.sesame.hopital.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.sesame.hopital.entities.Consultation;

public interface ConsultationRepository extends JpaRepository<Consultation,Long>{

}
