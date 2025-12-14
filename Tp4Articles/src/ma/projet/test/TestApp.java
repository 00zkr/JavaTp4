package ma.projet.test;

import ma.projet.bean.Article;
import ma.projet.bean.Categorie;

public class TestApp {
    public static void main(String[] args) {

        Categorie[] categories = new Categorie[2];
        categories[0] = new Categorie("Ordinateur Portable", "O PR");
        categories[1] = new Categorie("Ordinateur Poste", "O PO");

        Article[] articles = new Article[4];
        articles[0] = new Article(14, "DELL INSPIRON", categories[0]);
        articles[1] = new Article(4, "SONY VAIO", categories[0]);
        articles[2] = new Article(74, "TERRA", categories[1]);
        articles[3] = new Article(785, "HP Compaq", categories[1]);

        for (int i = 0; i < categories.length; i++) {
            Categorie cat = categories[i];
            System.out.println(cat.getLibelle() + " :");

            for (int j = 0; j < articles.length; j++) {
                Article art = articles[j];

                if (art.getCategorie().getId() == cat.getId()) {
                    System.out.println("  - " + art.toString());
                }
            }
            System.out.println();
        }
    }
}
