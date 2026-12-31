package tn.sesame.hopital.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.sesame.hopital.entities.Medecin;

public interface MedecinRepository extends JpaRepository<Medecin,Long>{

    Medecin findByNom(String string);

}
