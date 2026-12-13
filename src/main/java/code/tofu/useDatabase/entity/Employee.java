package code.tofu.useDatabase.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="employees")
@Getter
@Setter
@NoArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employeeId;

    @Column(length = 100, nullable = false)
    private String name;

    // Owning side
    @ManyToOne
    @JoinColumn(name = "manager_id")
    //i.e.private long manager_id;
    private Employee manager;

    // Inverse side
    @OneToMany(mappedBy = "manager")
    private List<Employee> reports = new ArrayList<>();

}
