package com.expensetracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ReceiptExtractRequest {

    @NotBlank(message = "Receipt text or note is required")
    @Size(max = 1000, message = "Note must be 1000 characters or fewer")
    private String text;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}