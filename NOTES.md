``` java
	@Test
        void contextLoads() {
    }
```
- requires source properties for Spring Data + active database connection else will throw `IllegalState Failed to load ApplicationContext for WebMergedContextConfiguration@b3e86d5 ...`
- https://www.baeldung.com/spring-junit-failed-to-load-applicationcontext
- https://www.jvt.me/posts/2022/03/10/spring-failed-applicationcontext/


Creating Users
``` sql
CREATE USER 'dev'@'localhost' IDENTIFIED BY 'password';
GRANT ALL PRIVILEGES ON use_database.* TO 'dev'@'localhost';
```
mvn dependency:tree | grep

https://www.javadoc.io/doc/org.flywaydb/flyway-core/7.0.0/org/flywaydb/core/Flyway.html
API from which all important Flyway functions such as clean, validate and migrate can be called.

Naming Convention For Migration Scripts:
<Prefix><Version>__<Description>.sql
V1__create_table.sqlhttps://www.javadoc.io/doc/org.flywaydb/flyway-core/7.0.0/org/flywaydb/core/Flyway.html
API from which all important Flyway functions such as clean, validate and migrate can be called.

Generally good to put length, nullable, unique metadata to @Column. name is not necessary since JPA can do mapping but good to have for clarity
Using Long is recommended in JPA so unsaved entities have null IDs rather than 0.
Ensure that referenced tables exist before their foreign keys are created.
Watch your commas in SQL queries

@Entity without an @Id or @EmbeddedId fails at startup.
JPA requires @Embeddable composite key classes to implement equals() and hashCode() (e.g., @EqualsAndHashCode).
Putting @ManyToOne entities directly in @Embeddable also causes  
equals/hashCode issues with proxies. The clean JPA approach is:    
• Store scalar columns in EnrollmentKey: Long studentId, Long  
courseId, String semesterCode (with @Getter, @Setter,          
@EqualsAndHashCode, @NoArgsConstructor, @AllArgsConstructor).  
• Keep @EmbeddedId private EnrollmentKey id; on Enrollment,    
plus @ManyToOne + @MapsId("studentId") private Student student;
and @ManyToOne + @MapsId("courseId") private Course course; on
Enrollment (which preserves mappedBy = "student" and mappedBy =
"course").
With @MapsId, Hibernate treats the @JoinColumns as derived from the associations (avoiding the
duplicate column error) and automatically populates enrollmentKey.studentId and
enrollmentKey.courseId from student and course on persist. 