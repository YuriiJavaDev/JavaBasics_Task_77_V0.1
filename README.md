# Spy Cryptography (JavaBasics_Task_77_V0.1)

## 📖 Description
This project simulates a cryptographic mission where characters are encoded into numbers and decoded back. It demonstrates the internal representation of the **char** data type in Java as a 16-bit Unicode integer and explores both implicit (automatic) and explicit type casting.

## 📋 Requirements Compliance
Task 77:
**Encode a character to an integer and decode it back to a character.**

**Requirements:**
- Declare a `char` variable `secretAgentLetter = 'G'`.
- Assign `secretAgentLetter` to an `int` variable `numericCode` (implicit casting).
- Output the `numericCode` to the console.
- Cast `numericCode` back to `char` using explicit casting `(char)`.
- Output the `decodedAgentLetter` to confirm it matches the original.

## 🚀 Architectural Stack
- **Type Conversion Logic**: Utilizing **Widening Conversion** for automatic char-to-int transformation and **Narrowing Conversion** for explicit int-to-char casting.
- **Unicode Standard**: Understanding that Java `char` is an unsigned 16-bit numeric value.

## 🏗️ Implementation Details
- **Implicit vs Explicit**: When moving from `char` (smaller) to `int` (larger), no cast is needed because there is no risk of data loss. Moving back from `int` to `char` requires `(char)` because we are narrowing the data range.
- **Character Mapping**: The character 'G' corresponds to the number 71 in the Unicode/ASCII table.

## 📋 Expected result
```text
Numeric code of symbol: 71
Decoded character: G
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── SpyCryptography.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

public class SpyCryptography {
    public static void main(String[] args) {
        char secretAgentLetter = 'G';
        int numericCode = secretAgentLetter;

        System.out.println("Numeric code of symbol: " + numericCode);

        char decodedAgentLetter = (char) numericCode;
        System.out.println("Decoded character: " + decodedAgentLetter);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
