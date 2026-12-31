package tn.sesame.hopital;

import java.util.Date;
import java.util.stream.Stream;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import tn.sesame.hopital.entities.Consultation;
import tn.sesame.hopital.entities.Medecin;
import tn.sesame.hopital.entities.Patient;
import tn.sesame.hopital.entities.RendezVous;
import tn.sesame.hopital.entities.StatusRDV;
import tn.sesame.hopital.repositories.ConsultationRepository;
import tn.sesame.hopital.repositories.MedecinRepository;
import tn.sesame.hopital.repositories.PatientRepository;
import tn.sesame.hopital.repositories.RendezVousRepository;
import tn.sesame.hopital.service.IHospitalService;

@SpringBootApplication
public class HopitalApplication {

	
    public static void main(String[] args) {
		SpringApplication.run(HopitalApplication.class, args);
	}

	@Bean
	CommandLineRunner start(IHospitalService hospitalService, PatientRepository patientRepository, MedecinRepository medecinRepository,RendezVousRepository rendezVousRepository,ConsultationRepository consultationRepository){
		return args -> {
			// Les données restent dans MySQL : on ne les insère que si la base est vide
	/* 	if (patientRepository.count() > 0) {
				return;
			}*/

			//1ère méthode
	//		patientRepository.save(new Patient(null,"saber",new Date(),false,null));
			//2ème méthode
		/* 	Patient patient = new Patient();
			patient.setNom("sahar");
			patient.setDateNaissance(new Date());
			patient.setMalade(false);
			patientRepository.save(patient);*/
			//3ème méthode
			Stream.of("chaher","ali","sonia")
			.forEach(name ->{
					Patient patient = new Patient();
			patient.setNom(name);
			patient.setDateNaissance(new Date());
			patient.setMalade(false);
			hospitalService.savePatient(patient);
			});
				
				Stream.of("Dr.Ahlem","Dr.Sami","Dr.Anissa")
			.forEach(name ->{
					Medecin medecin = new Medecin();
					medecin.setNom(name);
					medecin.setEmail(name+"@gmail.com");
					medecin.setSpecialite(Math.random()>0.6?"Pédiatrie":"Chirurgie");
				hospitalService.saveMedecin(medecin);
			}
			);
			//rendez-vous
		//	Patient patient = patientRepository.findById(1L).orElse(null);
			Patient patient2 = patientRepository.findByNom("ali");
			Medecin medecin=medecinRepository.findByNom("Dr.Anissa");
			RendezVous rendezVous = new RendezVous();
			rendezVous.setDate(new Date());
			rendezVous.setStatus(StatusRDV.PENDING);
			rendezVous.setMedecin(medecin);
			rendezVous.setPatient(patient2);
			hospitalService.saveRDV(rendezVous);
			System.out.println(rendezVous.getId());

			Patient patient3 = patientRepository.findById(1L).orElse(null);
			Medecin medecin3=medecinRepository.findById(1L).orElse(null);
			RendezVous rendezVous2 = new RendezVous();
			rendezVous2.setDate(new Date());
			rendezVous2.setStatus(StatusRDV.DONE);
			rendezVous2.setMedecin(medecin3);
			rendezVous2.setPatient(patient3);
			hospitalService.saveRDV(rendezVous2);

			RendezVous r3 = rendezVousRepository.findAll().get(0);
			Consultation consultation = new Consultation();
			consultation.setDateConsultation(new Date());
			consultation.setRapport("Rapport de la consultation.");
			consultation.setRendezVous(r3);
			hospitalService.saveConsultation(consultation);
		};

	}

}
