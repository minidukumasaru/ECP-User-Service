package lk.ijse.usersservice.repository;


import lk.ijse.usersservice.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {

    boolean existsByPhoneNumber(String phoneNumber);
}