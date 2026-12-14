
package com.ecoland.utils;

public class ValidationUtils {

    public static void verifierNonVide(String valeur, String nomChamp) {
        if (valeur == null || valeur.trim().isEmpty()) {
            throw new IllegalArgumentException("Le champ « " + nomChamp + " » est obligatoire.");
        }
    }

    public static double parseDoublePositif(String texte, String nomChamp) {
        verifierNonVide(texte, nomChamp);

        try {
            double val = Double.parseDouble(texte.trim().replace(",", "."));

            if (val < 0) {
                throw new IllegalArgumentException("Le champ « " + nomChamp + " » ne peut pas être négatif.");
            }

            return val;

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Le champ « " + nomChamp + " » doit être un nombre valide.");
        }
    }

    public static double parseDoubleStrictementPositif(String texte, String nomChamp) {
        double val = parseDoublePositif(texte, nomChamp);

        if (val <= 0) {
            throw new IllegalArgumentException("Le champ « " + nomChamp + " » doit être supérieur à 0.");
        }

        return val;
    }

    public static int parseIntStrictementPositif(String texte, String nomChamp) {
        verifierNonVide(texte, nomChamp);

        try {
            int val = Integer.parseInt(texte.trim());

            if (val <= 0) {
                throw new IllegalArgumentException("Le champ « " + nomChamp + " » doit être un entier supérieur à 0.");
            }

            return val;

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Le champ « " + nomChamp + " » doit être un nombre entier valide.");
        }
    }
}

