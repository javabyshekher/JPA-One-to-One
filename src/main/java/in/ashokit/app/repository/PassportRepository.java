package in.ashokit.app.repository;

import in.ashokit.app.entity.Passport;
import org.springframework.data.repository.CrudRepository;

public interface PassportRepository extends CrudRepository<Passport, String> {
}
