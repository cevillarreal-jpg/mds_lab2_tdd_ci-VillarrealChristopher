package com.villarreal.stringcalculatortdd;

public class StringCalculator {

    public int add(String texto) {
        if (texto.isEmpty()) {
            return 0;
        }

        if (texto.startsWith("//")) {
    String delimitador = texto.substring(2, 3);
    texto = texto.substring(4);
    String[] numeros = texto.split(delimitador);
    int suma = 0;
    for (String n : numeros) {
        suma += Integer.parseInt(n);
    }
    return suma;
}

