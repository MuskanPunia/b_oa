package com.bajaj.bfhl.service;

import com.bajaj.bfhl.dto.BfhlRequest;
import com.bajaj.bfhl.dto.BfhlResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    // ── Hardcoded user details (replace with your own) ──────────────────────
    private static final String FULL_NAME   = "Muskan";     // e.g. john_doe
    private static final String DOB         = "03032005";      // ddmmyyyy
    private static final String EMAIL       = "muskan0743.be23@chitkara.eduin";
    private static final String ROLL_NUMBER = "2310990743";
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public BfhlResponse processData(BfhlRequest request) {
        List<String> data = request.getData();

        List<String> oddNumbers       = new ArrayList<>();
        List<String> evenNumbers      = new ArrayList<>();
        List<String> alphabets        = new ArrayList<>();
        List<String> specialChars     = new ArrayList<>();
        long         numericSum       = 0;
        StringBuilder allAlphaChars  = new StringBuilder(); // raw chars for concat logic

        for (String item : data) {
            if (isNumber(item)) {
                long val = Long.parseLong(item);
                numericSum += val;
                if (val % 2 == 0) {
                    evenNumbers.add(item);          // returned as string per spec
                } else {
                    oddNumbers.add(item);
                }
            } else if (isAlpha(item)) {
                alphabets.add(item.toUpperCase());  // uppercase per spec
                // collect individual characters for concat_string
                for (char c : item.toCharArray()) {
                    allAlphaChars.append(c);
                }
            } else {
                specialChars.add(item);
            }
        }

        String concatString = buildConcatString(allAlphaChars.toString());

        return BfhlResponse.builder()
                .isSuccess(true)
                .userId(FULL_NAME + "_" + DOB)
                .email(EMAIL)
                .rollNumber(ROLL_NUMBER)
                .oddNumbers(oddNumbers)
                .evenNumbers(evenNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialChars)
                .sum(String.valueOf(numericSum))
                .concatString(concatString)
                .build();
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    /** True if the entire token represents an integer (positive). */
    private boolean isNumber(String s) {
        if (s == null || s.isEmpty()) return false;
        for (char c : s.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }

    /** True if every character in the token is a letter. */
    private boolean isAlpha(String s) {
        if (s == null || s.isEmpty()) return false;
        for (char c : s.toCharArray()) {
            if (!Character.isLetter(c)) return false;
        }
        return true;
    }

    /**
     * Concatenation of all alphabetical characters present in the input,
     * reversed, in alternating caps (first char uppercase, second lowercase, …).
     *
     * Example A: input alphabets = a, R  →  chars = "aR"  →  reversed = "Ra"
     *            alternating caps → R(upper) a(lower) = "Ra"
     * Example C: alphabets = A, ABCD, DOE → chars = "AABCDDOE"
     *            reversed = "EODDCBAa" → alternating: E(up)o(low)D(up)d(low)C(up)b(low)A(up)a(low) = "EoDdCbAa"
     */
    private String buildConcatString(String allChars) {
        if (allChars.isEmpty()) return "";

        // Reverse
        String reversed = new StringBuilder(allChars).reverse().toString();

        // Alternating caps
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            if (i % 2 == 0) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append(Character.toLowerCase(c));
            }
        }
        return result.toString();
    }
}
