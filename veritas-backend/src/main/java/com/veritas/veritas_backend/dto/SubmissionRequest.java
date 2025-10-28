package com.veritas.veritas_backend.dto;

import lombok.Data;

// O clasă simplă care "transportă" datele
// pentru crearea unei noi teme.
@Data
public class SubmissionRequest {
    private Integer courseId;
    private Integer studentId;
    private String contentText;
}