package code.tofu.useDatabase.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="student_profiles")
@Getter
@Setter
@NoArgsConstructor
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long profileId;

    @Column(length = 30)
    private String phone;
    @Column(length = 255)
    private String address;

    @OneToOne
    @JoinColumn(name = "student_id", unique = true, nullable = false)
    //i.e. private long studentId;
    private Student student;

}
