package in.ashokit.app.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Data
public class Person {
    @Id
    private Integer id;
    private String name;

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "person")
    private Passport passport;
}
