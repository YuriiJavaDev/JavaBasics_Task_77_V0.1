package com.yurii.pavlenko;

/**
 * SpyCryptography: Simulates basic character encoding and decoding.
 * Demonstrates the relationship between char and int types in Java,
 * highlighting how characters are mapped to numeric Unicode values.
 */
public class SpyCryptography {
    public static void main(String[] args) {
        // Mission 1: Initialize the secret cipher character
        char secretAgentLetter = 'G';

        // Widening conversion: char to int happens automatically
        int numericCode = secretAgentLetter;

        // Outputting the code for the agent to record
        System.out.println("Numeric code of symbol: " + numericCode);

        // Mission 2: Decoding the numeric value back to a character
        // Narrowing conversion: requires explicit casting from int to char
        char decodedAgentLetter = (char) numericCode;

        // Confirming the successful decryption
        System.out.println("Decoded character: " + decodedAgentLetter);
    }
}