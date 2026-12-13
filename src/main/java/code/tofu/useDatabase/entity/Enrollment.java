package code.tofu.useDatabase.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(
        name = "enrollments",
        uniqueConstraints = @UniqueConstraint(name = "uq_student_course", columnNames =
                {"student_id", "course_id"})
)
@Getter
@Setter
@NoArgsConstructor
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long enrollmentId;

    private LocalDate enrollmentDate;

    @Column(length = 5)
    private String grade;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    //i.e. private long studentId;
    private Student student;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    //i.e. private long course_id;
    private Course course;

}