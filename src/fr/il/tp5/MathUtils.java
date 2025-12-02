package fr.il.tp5;

/**
 * Contient des méthodes statiques pour effectuer des calculs simples
 * sur des nombres entiers (addition, multiplication, moyenne, maximum).
 */
public class MathUtils {
    
    /**
     * Calcule la somme de deux entiers.
     * @param a Le premier entier.
     * @param b Le deuxième entier.
     * @return La somme de a et b.
     */
    public static int add(int a, int b) {
        return a + b;
    }
    
    /**
     * Calcule le produit de deux entiers.
     *
     * @param x Le premier entier.
     * @param y Le deuxième entier.
     * @return Le produit de x et y.
     */
    public static int multiply(int x, int y) {
        return x * y;
    }
    
    /**
     * Calcule la moyenne des valeurs contenues dans un tableau d'entiers.
     * Si le tableau est vide, retourne 0.
     * * @param values Le tableau d'entiers dont on veut calculer la moyenne.
     * @return La moyenne des valeurs du tableau (type double).
     */
    public static double average(int[] values) {
        int sum = 0;
        for (int i = 0; i < values.length; i++) {
            sum = sum + values[i];
        }
        if (values.length == 0) {
            return 0; // si le tableau est vide on retourne 0
        }
        // on retourne la moyenne calculée
        return (double) sum / values.length;
    }
    
    /**
     * Trouve et retourne la valeur maximale dans un tableau d'entiers.
     *
     * @param values Le tableau d'entiers à analyser.
     * @return Le maximum des valeurs du tableau, ou 0 si le tableau est vide ou null.
     */
    public static int max(int[] values) {
        if (values == null || values.length == 0) {
            return 0;//si le tableau est vide on retourne 0
        }
        int max = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i] > max) {
                max = values[i];
            }
        }
        return max;
    }
}