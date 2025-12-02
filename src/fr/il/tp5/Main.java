package fr.il.tp5;

/**
 * Cette classe est le point d'entrée principal de l'application.
 * Elle initialise les données (notes des étudiants pour les différentes matières) 
 * et utilise la classe {@link ReportGenerator} pour générer les bulletins de notes.
 */
public class Main {

	/**
	 * Méthode principale qui lance l'exécution de l'application.
	 * * @param args Les arguments de la ligne de commande (non utilisés).
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//declaration des notes de maths
			int[] notesMaths = {12, 9, 15, 8};
		//declaration des notes d'informatique
			int[] notesInfo = {18, 14, 16};
		//creation d'une instance generator pour genere les rapports
			ReportGenerator generator = new ReportGenerator();
		//generation du rapport des notes de mathematique avec pour titre Bulletins  Maths
			generator.generateReport("Bulletin Maths", notesMaths);
		//genereation du rapport des notes d'infomatique avec pour titre Bulletins informatique
			generator.generateReport("Bulletin Informatique", notesInfo);

	}

}