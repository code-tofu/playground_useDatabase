package code.tofu.useDatabase.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(
        name = "enrollments"
//        uniqueConstraints = @UniqueConstraint(name = "uq_student_course", columnNames =
//                {"student_id", "course_id"})
)
@Getter
@Setter
@NoArgsConstructor
public class Enrollment {

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long enrollmentId;

    @EmbeddedId
    private EnrollmentKey enrollmentKey;

    private LocalDate enrollmentDate;

    @Column(length = 5)
    private String grade;

//    @ManyToOne
//    @JoinColumn(name = "student_id", nullable = false)
//    //i.e. private long studentId;
//    private Student student;
//
//    @ManyToOne
//    @JoinColumn(name = "course_id", nullable = false)
//    //i.e. private long course_id;
//    private Course course;

    @Embeddable
    @AllArgsConstructor
    @NoArgsConstructor
    @EqualsAndHashCode
    @Getter
    @Setter
    public static class EnrollmentKey implements Serializable {
        @Column(nullable = false)
        private Long studentId;

        @Column(nullable = false)
        private Long courseId;

        @Column(length = 20, nullable = false)
        private String semesterCode;
    }

    @ManyToOne
    @MapsId("studentId")
    @JoinColumn(name = "student_id", nullable = false)
    //i.e. private long studentId;
    private Student student;

    @ManyToOne
    @MapsId("courseId")
    @JoinColumn(name = "course_id", nullable = false)
    //i.e. private long course_id;
    private Course course;

}