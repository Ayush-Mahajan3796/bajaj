package com.example.demo.service;

import com.example.demo.dto.BfhlRequestDto;
import com.example.demo.dto.BfhlResponseDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Value("${bfhl.user-id:john_doe_17091999}")
    private String userId;

    @Value("${bfhl.email:john@xyz.com}")
    private String email;

    @Value("${bfhl.roll-number:ABCD123}")
    private String rollNumber;

    @Override
    public BfhlResponseDto processData(BfhlRequestDto request) {
        BfhlResponseDto response = new BfhlResponseDto();
        
        if (request == null || request.getData() == null) {
            response.setSuccess(false);
            return response;
        }

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        BigInteger sum = BigInteger.ZERO;
        List<Character> letters = new ArrayList<>();

        for (String element : request.getData()) {
            if (element == null || element.isEmpty()) {
                continue;
            }

            // Extract all alphabetic characters from the string for concat_string
            for (char ch : element.toCharArray()) {
                if (Character.isLetter(ch)) {
                    letters.add(ch);
                }
            }

            // Classify the string element itself
            if (element.matches("\\d+")) {
                BigInteger val = new BigInteger(element);
                if (val.mod(BigInteger.TWO).equals(BigInteger.ZERO)) {
                    evenNumbers.add(element);
                } else {
                    oddNumbers.add(element);
                }
                sum = sum.add(val);
            } else if (element.matches("[a-zA-Z]+")) {
                alphabets.add(element.toUpperCase());
            } else {
                specialCharacters.add(element);
            }
        }

        // Build concat_string: reversed order of letters, alternating caps (even index UPPER, odd index lower)
        Collections.reverse(letters);
        StringBuilder concatString = new StringBuilder();
        for (int i = 0; i < letters.size(); i++) {
            char ch = letters.get(i);
            if (i % 2 == 0) {
                concatString.append(Character.toUpperCase(ch));
            } else {
                concatString.append(Character.toLowerCase(ch));
            }
        }

        response.setSuccess(true);
        response.setUserId(userId.toLowerCase());
        response.setEmail(email);
        response.setRollNumber(rollNumber);
        response.setOddNumbers(oddNumbers);
        response.setEvenNumbers(evenNumbers);
        response.setAlphabets(alphabets);
        response.setSpecialCharacters(specialCharacters);
        response.setSum(sum.toString());
        response.setConcatString(concatString.toString());

        return response;
    }
}
