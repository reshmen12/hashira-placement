import java.io.*;
import java.util.*;
import java.math.BigInteger;

public class PolynomialSolver {
    public static void main(String[] args) throws Exception {
        // Read input.json and parse manually
        BufferedReader reader = new BufferedReader(new FileReader("input.json"));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) sb.append(line);
        reader.close();
        String json = sb.toString();
        // Extract n and k
        int startN = json.indexOf("\"n\": ") + 5;
        int endN = json.indexOf(",", startN);
        int n = Integer.parseInt(json.substring(startN, endN).trim());
        
        int startK = json.indexOf("\"k\": ") + 5;
        int endK = json.indexOf("}", startK);
        int k = Integer.parseInt(json.substring(startK, endK).trim());
        
        List<BigInteger> roots = new ArrayList<>();
        // Find all root objects
        int pos = 0;
        while ((pos = json.indexOf("\"base\":", pos)) != -1) {
            int baseStart = json.indexOf("\"", pos + 7) + 1;
            int baseEnd = json.indexOf("\"", baseStart);
            String baseStr = json.substring(baseStart, baseEnd);
            
            int valueStart = json.indexOf("\"value\":", baseEnd) + 9;
            valueStart = json.indexOf("\"", valueStart) + 1;
            int valueEnd = json.indexOf("\"", valueStart);
            String valueStr = json.substring(valueStart, valueEnd);
            
            int base = Integer.parseInt(baseStr);
            try {
                BigInteger root = new BigInteger(valueStr, base);
                roots.add(root);
            } catch (NumberFormatException e) {
                System.err.println("Could not parse: " + valueStr + " in base " + base);
            }
            pos = valueEnd;
        }
        // Use first k roots
        List<BigInteger> usedRoots = roots.subList(0, k);
        BigInteger[] coeffs = getCoefficients(usedRoots);
        
        // Print the secret (coefficient a0)
        System.out.println("Secret: " + coeffs[0].mod(BigInteger.valueOf(1000000007)).toString());
        
        // Print invalid share (using the last root provided in input but not used)
        if (roots.size() > k) {
            BigInteger x = BigInteger.valueOf(roots.size()); // x = n (last root's index)
            BigInteger y = evaluatePolynomial(coeffs, x);
            System.out.printf("Invalid Share: x=%d, y=%d\n", x, y.mod(BigInteger.valueOf(1000000007)));
        }
    }

    // Returns coefficients for monic polynomial with given roots
    // (x - r1)(x - r2)...(x - rk) = x^k + a_{k-1}x^{k-1} + ... + a0
    // Evaluate polynomial at point x
    private static BigInteger evaluatePolynomial(BigInteger[] coeffs, BigInteger x) {
        BigInteger result = BigInteger.ZERO;
        BigInteger xPow = BigInteger.ONE;
        
        for (int i = 0; i < coeffs.length; i++) {
            result = result.add(coeffs[i].multiply(xPow));
            xPow = xPow.multiply(x);
        }
        return result;
    }

    public static BigInteger[] getCoefficients(List<BigInteger> roots) {
        int k = roots.size();
        BigInteger[] coeffs = new BigInteger[k+1];
        coeffs[k] = BigInteger.ONE; // Leading coefficient is 1 (monic polynomial)
        for (int i = 0; i < k; i++) {
            coeffs[i] = BigInteger.ZERO;
        }
        
        // Using Vieta's formulas to compute coefficients
        for (int i = 0; i < k; i++) {
            BigInteger root = roots.get(i).negate(); // Negate root for correct sign
            for (int j = k-1; j >= 0; j--) {
                // coeffs[j] represents coefficient of x^j
                if (coeffs[j] == null) coeffs[j] = BigInteger.ZERO;
                if (j > 0 && coeffs[j-1] == null) coeffs[j-1] = BigInteger.ZERO;
                
                BigInteger old = coeffs[j];
                coeffs[j] = (j == k-1) ? root : coeffs[j].add(root.multiply(coeffs[j+1]));
            }
        }
        return coeffs;
    }
}