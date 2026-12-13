package code.tofu.useDatabase.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="departments")
@Getter
@Setter
@NoArgsConstructor
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long departmentId;

    @Column(length=100, nullable = false)
    private String departmentName;

    @OneToMany(mappedBy = "department")
    private List<Professor> professors = new ArrayList<>();
}
