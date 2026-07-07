package br.com.gestcondominio.core.utils;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class MoneyToWordsConverter {

    private static final String[] UNIDADES = {
            "", "um", "dois", "tres", "quatro", "cinco", "seis", "sete", "oito", "nove",
            "dez", "onze", "doze", "treze", "quatorze", "quinze", "dezesseis",
            "dezessete", "dezoito", "dezenove"
    };

    private static final String[] DEZENAS = {
            "", "", "vinte", "trinta", "quarenta", "cinquenta", "sessenta",
            "setenta", "oitenta", "noventa"
    };

    private static final String[] CENTENAS = {
            "", "cento", "duzentos", "trezentos", "quatrocentos", "quinhentos",
            "seiscentos", "setecentos", "oitocentos", "novecentos"
    };

    public String convert(Integer amountCents) {
        if (amountCents == null || amountCents < 0) {
            return "Valor invalido";
        }
        if (amountCents == 0) {
            return "Zero Reais";
        }

        int reais = amountCents / 100;
        int centavos = amountCents % 100;

        StringBuilder sb = new StringBuilder();

        if (reais > 0) {
            sb.append(convertNumber(reais));
            sb.append(reais == 1 ? " Real" : " Reais");
        }

        if (centavos > 0) {
            if (sb.length() > 0) {
                sb.append(" e ");
            }
            sb.append(convertNumber(centavos));
            sb.append(centavos == 1 ? " Centavo" : " Centavos");
        }

        String result = sb.toString();
        return result.substring(0, 1).toUpperCase() + result.substring(1);
    }

    private String convertNumber(int number) {
        if (number == 100) {
            return "cem";
        }

        if (number < 20) {
            return UNIDADES[number];
        }

        if (number < 100) {
            int dezena = number / 10;
            int unidade = number % 10;
            if (unidade == 0) {
                return DEZENAS[dezena];
            }
            return DEZENAS[dezena] + " e " + UNIDADES[unidade];
        }

        int centena = number / 100;
        int resto = number % 100;
        String prefixo = CENTENAS[centena];

        if (resto == 0) {
            return prefixo;
        }

        return prefixo + " e " + convertNumber(resto);
    }
}