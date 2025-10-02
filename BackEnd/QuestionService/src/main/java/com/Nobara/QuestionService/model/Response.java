package com.Nobara.QuestionService.model;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class Response {
    private int questionId;
    private String response;
}
