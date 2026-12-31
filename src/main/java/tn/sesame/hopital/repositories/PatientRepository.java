package tn.sesame.hopital.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.sesame.hopital.entities.Patient;

public interface PatientRepository extends JpaRepository<Patient,Long>{

    Patient findByNom(String string);

}
