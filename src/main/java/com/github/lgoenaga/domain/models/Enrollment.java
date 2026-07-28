package com.github.lgoenaga.domain.models;

import java.time.LocalDate;

public class Enrollment {
    Long id;
    Long studentId;
    Long courseId;
    LocalDate enrollmentDate;
    EnrollmentStatus status;
}
