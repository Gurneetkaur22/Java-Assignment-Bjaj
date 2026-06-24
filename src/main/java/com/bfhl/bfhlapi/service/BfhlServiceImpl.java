package com.bfhl.bfhlapi.service;

import com.bfhl.bfhlapi.dto.BfhlRequest;
import com.bfhl.bfhlapi.dto.BfhlResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    // ---------------------------------------------------------------
    // CHANGE THESE THREE CONSTANTS TO YOUR OWN DETAILS BEFORE SUBMITTING
    // user_id format: fullname_ddmmyyyy  (all lowercase, no spaces)
    // ---------------------------------------------------------------
    private static final String USER_ID     = "gurneet_kaur_30112004";
    private static final String EMAIL       = "gurneetkaur785@gmail.com";
    private static final String ROLL_NUMBER = "2310992124";
    // ---------------------------------------------------------------

    @Override
    public BfhlResponse processData(BfhlRequest request) {
        List<String> data = request.getData();

        List<String> oddNumbers    = new ArrayList<>();
        List<String> evenNumbers   = new ArrayList<>();
        List<String> alphabets     = new ArrayList<>();
        List<String> specialChars  = new ArrayList<>();
        long sumTotal              = 0;
        StringBuilder alphaChars   = new StringBuilder();  // raw chars for concat

        for (String item : data) {
            if (isNumber(item)) {
                long num = Long.parseLong(item);
                sumTotal += num;
                if (num % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
            } else if (isAlpha(item)) {
                // Store uppercase version in alphabets array
                alphabets.add(item.toUpperCase());
                // Collect raw (original case) chars for concat_string logic
                alphaChars.append(item);
            } else {
                specialChars.add(item);
            }
        }

        // Build concat_string:
        //   1. Take all alphabetical characters from input (preserving order)
        //   2. Reverse them
        //   3. Apply alternating caps: index 0 → UPPER, index 1 → lower, index 2 → UPPER …
        String reversed = alphaChars.reverse().toString();
        StringBuilder concat = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            concat.append((i % 2 == 0) ? Character.toUpperCase(c) : Character.toLowerCase(c));
        }

        BfhlResponse response = new BfhlResponse();
        response.setSuccess(true);
        response.setUserId(USER_ID);
        response.setEmail(EMAIL);
        response.setRollNumber(ROLL_NUMBER);
        response.setOddNumbers(oddNumbers);
        response.setEvenNumbers(evenNumbers);
        response.setAlphabets(alphabets);
        response.setSpecialCharacters(specialChars);
        response.setSum(String.valueOf(sumTotal));
        response.setConcatString(concat.toString());

        return response;
    }

    // Returns true only if the entire string is a valid integer (positive or negative)
    private boolean isNumber(String s) {
        if (s == null || s.isEmpty()) return false;
        try {
            Long.parseLong(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Returns true only if every character in the string is a letter (a-z / A-Z)
    private boolean isAlpha(String s) {
        if (s == null || s.isEmpty()) return false;
        return s.chars().allMatch(Character::isLetter);
    }
}
