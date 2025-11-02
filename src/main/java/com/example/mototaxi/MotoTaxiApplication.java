package com.example.mototaxi;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.example.mototaxi.model.Chauffeur;
import com.example.mototaxi.model.Client;
import com.example.mototaxi.model.Trajet;
import com.example.mototaxi.model.UserAccount;
import com.example.mototaxi.repository.ChauffeurRepository;
import com.example.mototaxi.repository.ClientRepository;
import com.example.mototaxi.repository.TrajetRepository;
import com.example.mototaxi.repository.UserRepository;

@SpringBootApplication
public class MotoTaxiApplication {

    public static void main(String[] args) {
        SpringApplication.run(MotoTaxiApplication.class, args);
    }

    // CommandLineRunner to insert sample data if tables are empty
    @Bean
    CommandLineRunner initData(ChauffeurRepository chauffeurRepo, ClientRepository clientRepo, TrajetRepository trajetRepo, UserRepository userRepo, BCryptPasswordEncoder encoder) {
        return args -> {
            if (chauffeurRepo.count() == 0) {
                Chauffeur c1 = new Chauffeur(null, "Diop", "Moussa", "771234567", "PERMIS001", "Yamaha MT-07", "DK-1234-AA", true);
                Chauffeur c2 = new Chauffeur(null, "Sow", "Amadou", "781112233", "PERMIS002", "Honda CB500", "DK-5678-BB", true);
                Chauffeur c3 = new Chauffeur(null, "Ndiaye", "Cheikh", "770909090", "PERMIS003", "Suzuki Gixxer", "DK-9101-CC", false);
                chauffeurRepo.save(c1);
                chauffeurRepo.save(c2);
                chauffeurRepo.save(c3);
            }

            if (clientRepo.count() == 0) {
                Client cl1 = new Client(null, "Fall", "Awa", "778889900", "awa.fall@gmail.com");
                Client cl2 = new Client(null, "Ba", "Mamadou", "770001122", "mamadou.ba@gmail.com");
                clientRepo.save(cl1);
                clientRepo.save(cl2);
            }

            if (trajetRepo.count() == 0) {
                Chauffeur ch = chauffeurRepo.findAll().get(0);
                com.example.mototaxi.model.Client cl = clientRepo.findAll().get(0);
                Trajet t1 = new Trajet();
                t1.setChauffeur(ch);
                t1.setClient(cl);
                t1.setPointDepart("Dakar Plateau");
                t1.setPointArrivee("Pikine");
                t1.setDistance(15.0);
                t1.setPrix(t1.getDistance() * 500);
                t1.setStatut("termine");
                trajetRepo.save(t1);
            }

            if (userRepo.count() == 0) {
                UserAccount admin = new UserAccount(null, "admin", encoder.encode("admin123"), "ROLE_ADMIN");
                UserAccount user = new UserAccount(null, "client1", encoder.encode("client123"), "ROLE_CLIENT");
                userRepo.save(admin);
                userRepo.save(user);
            }
        };
    }
}
