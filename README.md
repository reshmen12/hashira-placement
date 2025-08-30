# Polynomial Secret Sharing Implementation

## Overview
This Java implementation handles polynomial secret sharing by:
1. Reading polynomial roots from a JSON file, where each root is in a different base
2. Converting roots to decimal
3. Computing polynomial coefficients for a polynomial of degree m = k-1 given k roots
4. Outputting the secret and an invalid share

## Features
- Handles large numbers using Java BigInteger
- Supports roots in different bases (2-16)
- Processes JSON input format
- Outputs secret and invalid share information

## Input Format
JSON file (`input.json`) with the following structure:
```json
{
  "keys": {
    "n": <total_roots>,
    "k": <roots_needed>
  },
  "1": {
    "base": "<base>",
    "value": "<value>"
  },
  ...
}
```

## How to Run
1. Ensure you have Java installed
2. Place your test case in `input.json`
3. Compile and run:
```bash
javac PolynomialSolver.java
java PolynomialSolver
```

## Output Format
```
Secret: <secret_value>
Invalid Share: x=<x_value>, y=<y_value>
```

## Sample Test Cases
Two test cases are provided:
1. Simple test case (n=4, k=3)
2. Complex test case (n=10, k=7) with large numbers

## Algorithm
- Uses Vieta's formulas for polynomial coefficient calculation
- Implements modular arithmetic for managing large numbers
- Supports polynomial evaluation for invalid share computation

## Requirements
- Java JDK 8 or higher
- No external dependencies required

## Author
Created for Hashira Placements Assignment
