package tn.sesame.hopital.service;

import tn.sesame.hopital.entities.Consultation;
import tn.sesame.hopital.entities.Medecin;
import tn.sesame.hopital.entities.Patient;
import tn.sesame.hopital.entities.RendezVous;

public interface IHospitalService {

    Patient savePatient(Patient patient);
    Medecin saveMedecin(Medecin medecin);
    RendezVous saveRDV(RendezVous rendezVous);
    Consultation saveConsultation(Consultation consultation);


}
