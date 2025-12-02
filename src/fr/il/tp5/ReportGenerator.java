package fr.il.tp5;

/**
 * Cette classe permet de générer des rapports simples (bulletins)
 * à partir d'un ensemble de notes, en utilisant les utilitaires de calcul de {@link MathUtils}.
 */
public class ReportGenerator {
	
	/**
     * Affiche un rapport de notes détaillé incluant la moyenne et la note maximale.
     * Un résultat ("OK" ou "À améliorer") est affiché en fonction de la moyenne obtenue.
     * * @param title Le nom de la matière (ex: "Bulletin Maths") qui servira de titre au rapport.
	 * @param scores Le tableau contenant les notes à analyser.
	 */
	public void generateReport(String title, int[] scores) {
	    System.out.println("=== " + title + " ===");
	    System.out.println("Nombre de notes : " + scores.length);
	    
	    double avg = MathUtils.average(scores);
	    int max = MathUtils.max(scores);
	    System.out.println("Moyenne : " + avg);
	    System.out.println("Note maximale : " + max);
	    if (avg >= 10) {
	        System.out.println("Résultat : OK");
	    } else {
	        System.out.println("Résultat : À améliorer");
	    }
	    System.out.println("-------------------------");
	}

}