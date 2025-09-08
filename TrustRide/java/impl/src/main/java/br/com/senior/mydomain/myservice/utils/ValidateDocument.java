package br.com.senior.mydomain.myservice.utils;

import org.springframework.stereotype.Service;

@Service
public class ValidateDocument {

    /**
     * Valida CPF.
     * Aceita CPF com ou sem pontuação.
     */
    public boolean isValidCPF(String cpf) {
        if (cpf == null) return false;

        String cpfNumbers = cpf.replaceAll("[\\.\\-]", "");

        if (cpfNumbers.length() != 11 || !cpfNumbers.matches("\\d{11}")) {
            return false;
        }

        if (cpfNumbers.chars().distinct().count() == 1) {
            return false;
        }

        int sum = 0;
        for (int i = 0; i < 9; i++) {
            sum += Character.getNumericValue(cpfNumbers.charAt(i)) * (10 - i);
        }
        int firstCheck = 11 - (sum % 11);
        if (firstCheck >= 10) firstCheck = 0;
        if (firstCheck != Character.getNumericValue(cpfNumbers.charAt(9))) return false;

        sum = 0;
        for (int i = 0; i < 10; i++) {
            sum += Character.getNumericValue(cpfNumbers.charAt(i)) * (11 - i);
        }
        int secondCheck = 11 - (sum % 11);
        if (secondCheck >= 10) secondCheck = 0;
        return secondCheck == Character.getNumericValue(cpfNumbers.charAt(10));
    }

    /**
     * Valida CNH.
     * Verifica 11 dígitos e dígitos verificadores.
     */
    public boolean isValidCNH(String cnh) {
        if (cnh == null) return false;

        String cnhNumbers = cnh.replaceAll("\\D", "");

        if (cnhNumbers.length() != 11) return false;

        if (cnhNumbers.chars().distinct().count() == 1) return false;

        int sum1 = 0;
        int sum2 = 0;

        for (int i = 0; i < 9; i++) {
            int n = Character.getNumericValue(cnhNumbers.charAt(i));
            sum1 += n * (9 - i);
            sum2 += n * (i + 1);
        }

        int resto = sum1 % 11;
        int dsc = 0;
        int d1;
        if (resto == 10) {
            d1 = 0;
            dsc = 2;
        } else {
            d1 = resto;
        }

        resto = (sum2 % 11) - dsc;
        if (resto < 0) resto += 11;
        int d2 = (resto == 10) ? 0 : resto;

        return d1 == Character.getNumericValue(cnhNumbers.charAt(9)) &&
                d2 == Character.getNumericValue(cnhNumbers.charAt(10));
    }


    /**
     * Valida Email.
     * Verifica formatação.
     */
    public Boolean isValidEmail(String email) {
        if (email == null) return false;
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return email.matches(emailRegex);
    }

    /**
     * Valida CEP.
     * Aceita CEP com ou sem traço.
     */
    public boolean isValidCEP(String cep) {
        if (cep == null) return false;

        String cepNumbers = cep.replaceAll("\\D", "");

        if (!cepNumbers.matches("\\d{8}")) {
            return false;
        }

        if (cepNumbers.chars().distinct().count() == 1) {
            return false;
        }

        return true;
    }



}
