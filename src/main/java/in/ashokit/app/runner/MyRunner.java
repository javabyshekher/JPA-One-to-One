package in.ashokit.app.runner;

import in.ashokit.app.entity.Passport;
import in.ashokit.app.entity.Person;
import in.ashokit.app.repository.PassportRepository;
import in.ashokit.app.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class MyRunner implements ApplicationRunner {
    @Autowired
    PersonRepository repo;

    @Autowired
    PassportRepository repo2;

    @Override
    public void run(ApplicationArguments args) throws Exception {
//        savePerson();
//        savePassport();
        removePerson();
    }

    private void removePerson() {
        repo.deleteById(102);
    }

    private void savePassport() {
        Person person = new Person();
        person.setId(102);  person.setName("Mitchel");
        Passport passport = new Passport();
        passport.setId("K56GF2N");
        passport.setExpireDate(LocalDate.of(2027, 10, 30));
        passport.setPerson(person);
        person.setPassport(passport);
        repo2.save(passport);
    }

    private void savePerson() {
        Person person = new Person();
        person.setId(101);  person.setName("Clark");
        Passport passport = new Passport();
        passport.setId("C12GH35K");
        passport.setExpireDate(LocalDate.of(2029, 12, 31));
        passport.setPerson(person);
        person.setPassport(passport);
        repo.save(person);
    }
}
