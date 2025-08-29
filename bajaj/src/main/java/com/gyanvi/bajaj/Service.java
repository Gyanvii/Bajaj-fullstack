package com.gyanvi.bajaj;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Service {
    public static class Result {
        public List<String> odds = new ArrayList<>();
        public List<String> evens = new ArrayList<>();
        public List<String> alphas = new ArrayList<>();
        public List<String> specials = new ArrayList<>();
        public String sum = "0";
        public String concat = "";
    }
    private static boolean isNumeric(String s) {
        return s != null && s.matches("-?\\d+");
    }

    private static boolean isAlpha(String s) {
        return s != null && s.matches("[A-Za-z]+");
    }
    public Result process(List<String> data) {
        Result r = new Result();
        BigInteger total = BigInteger.ZERO;

        if (data != null) {
            for (String token : data) {
                if (token == null) continue;
                if (isNumeric(token)) {
                    // keep as string in outputs
                    BigInteger val = new BigInteger(token);
                    if (val.abs().mod(BigInteger.TWO).equals(BigInteger.ZERO)) {
                        r.evens.add(token);
                    } else {
                        r.odds.add(token);
                    }
                    total = total.add(val);
                } else if (isAlpha(token)) {
                    r.alphas.add(token.toUpperCase());
                } else {
                    r.specials.add(token);
                }
            }
        }
        r.sum = total.toString();
        r.concat = buildAlternatingCapsConcat(data);
        return r;
    }
    private String buildAlternatingCapsConcat(List<String> data) {
        List<Character> letters = new ArrayList<>();
        if (data != null) {
            for (String token : data) {
                if (token != null && token.matches("[A-Za-z]+")) {
                    for (char c : token.toCharArray()) {
                        if (Character.isLetter(c)) letters.add(c);
                    }
                }
            }
        }
        Collections.reverse(letters);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < letters.size(); i++) {
            char c = letters.get(i);
            sb.append(i % 2 == 0 ? Character.toUpperCase(c) : Character.toLowerCase(c));
        }
        return sb.toString();
    }

    }
