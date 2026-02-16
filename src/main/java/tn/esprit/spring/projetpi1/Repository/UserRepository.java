package tn.esprit.spring.projetpi1.Repository;

import tn.esprit.spring.projetpi1.Entites.User; // <- la vraie classe
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
}
