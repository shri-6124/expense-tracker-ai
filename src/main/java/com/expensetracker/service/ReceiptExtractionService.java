package com.expensetracker.service;

import com.expensetracker.dto.ExpenseDraftResponse;
import com.expensetracker.entity.ExpenseCategory;
import com.google.genai.errors.ApiException;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Arrays;

@Service
public class ReceiptExtractionService {

    private final ChatClient chatClient;

    public ReceiptExtractionService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public ExpenseDraftResponse extractFromNote(String rawText) {
        String cleaned = rawText == null ? "" : rawText.trim();
        String categories = Arrays.toString(ExpenseCategory.values());
        LocalDate today = LocalDate.now();
        LocalDate yesterday = today.minusDays(1);

        String systemPrompt = """
                You extract structured expense details from a user's receipt or expense note.
                Allowed categories: %s.
                Extract:
                - merchant: store, platform, or service name
                - amount: numeric expense amount (positive number if present, or null if missing)
                - currency: 3-letter currency code such as INR or USD (default to INR if unspecified)
                - category: exact value from the allowed categories list (default to OTHER if unclear)
                - expenseDate: ISO date in YYYY-MM-DD format (if "yesterday", use %s; if omitted or unclear, use %s)
                """.formatted(categories, yesterday, today);

        try {
            ExpenseDraftResponse draft = chatClient.prompt()
                    .system(systemPrompt)
                    .user(cleaned)
                    .call()
                    .entity(ExpenseDraftResponse.class);

            if (draft == null) {
                draft = new ExpenseDraftResponse();
            }

            draft.setRawNote(cleaned);
            draft.setWasAiAssisted(true);

            if (draft.getAmount() == null) {
                draft.setMessage("Could not detect an amount automatically—please enter it before saving.");
            } else {
                draft.setMessage("Draft extracted with AI—review and edit fields before saving.");
            }

            return draft;
        } catch (ApiException ex) {
            ExpenseDraftResponse fallback = new ExpenseDraftResponse();
            fallback.setRawNote(cleaned);
            fallback.setWasAiAssisted(false);
            fallback.setMessage("AI extraction failed (HTTP " + ex.code() + ")—enter details manually.");
            return fallback;
        }
    }
}