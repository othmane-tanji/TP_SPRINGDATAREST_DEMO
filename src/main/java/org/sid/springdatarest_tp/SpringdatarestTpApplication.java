package org.sid.springdatarest_tp;

import org.sid.springdatarest_tp.enums.Genre;
import org.sid.springdatarest_tp.model.Etudiant;
import org.sid.springdatarest_tp.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringdatarestTpApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(SpringdatarestTpApplication.class, args);
    }
    @Autowired
    EtudiantRepository etudiantRepository;
    @Override
    public void run(String... args) throws Exception {
        Etudiant et1=Etudiant.builder()
                .nom("othmane")
                .prenom("thebee")
                .genre(Genre.HOMME)
                .build();
        etudiantRepository.save(et1);
        Etudiant et2=Etudiant.builder()
                .nom("tanjiji")
                .prenom("gggez")
                .genre(Genre.HOMME)
                .build();
        etudiantRepository.save(et2);
        Etudiant et3=Etudiant.builder()
                .nom("lololo")
                .prenom("zuzu")
                .genre(Genre.HOMME)
                .build();
        etudiantRepository.save(et3);

    }

}
