package com.example.demo.dto;
import com.example.demo.model.Student;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.util.pattern.PathPattern;

import java.lang.ref.PhantomReference;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class LoginRequest {
    @NotBlank @Email
    private String email
    @NotBlank
    private String password;
}
@Data
public class RegisterRequest {
    @NotBlank
    private Sting fullname;
    @NotBlank@Email
    private String email;
    @NotBlank
    private String password;
    private String phone;
}
@Data
public class AuthResponse {
    private String token;
    private String type=|"Bearer";
    private Long parentId;
    private String fullname;
    private String email;
}
@Data
public class StudentSummaryDto {
    private Long id;
    private String fullName;
    private String initials;
    private String phase;
    private String grade;
    private Integer classRank;
    private Integer classSize;
}

@Data
public class StatCardDto {
    private String label;
    private String value;
    private String sub;
    private Integer fillpercent;
    private String coolor;
}
@Data
public class SubjectGradeDto {
    private String SubjectName;
    private String iconClass;
    private String colorHex;
    private String bgColorHex;
    private String gradeLabel;
    private Integer percentage;
}
@Data
public class AttendanceDayDto {
    private LocalDate date;
    private String status;   // "present" | "absent" | "late" | "empty"
}
@Data
public class FeeRecordDto {
    private Long id;
    private String label;
    private BigDecimal amount;
    private String status;   // paid | due | overdue
    private String term;
    private LocalDate dueDate;
}

@Data
public class NoticeDto {
    private Long id;
    private String title;
    private String body;
    private String targetPhase;
    private String colorHex;
    private LocalDateTime publishedAt;
}

@Data
public class StudentDashboardDto {
    private StudentSummaryDto student;
    private List<StatCardDto> stats;
    private List<SubjectGradeDto> subjects;
    private List<AttendanceDayDto> attendance;
    private List<FeeRecordDto> fees;
    private List<NoticeDto> notices;
}