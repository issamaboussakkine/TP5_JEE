package presentation;

import dao.IDao;
import entities.ProduitIssam;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

import java.util.List;

public class PresentationIssam {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        IDao<ProduitIssam> produitDao = context.getBean(IDao.class);

        // Création de plusieurs produits
        System.out.println("=== CRÉATION DES PRODUITS ===");

        ProduitIssam produit1 = new ProduitIssam("Ordinateur Portable", 4500.00, 10);
        ProduitIssam produit2 = new ProduitIssam("Souris Gaming", 250.00, 50);
        ProduitIssam produit3 = new ProduitIssam("Clavier Mécanique", 650.00, 30);
        ProduitIssam produit4 = new ProduitIssam("Écran 24 pouces", 1800.00, 15);
        ProduitIssam produit5 = new ProduitIssam("Disque Dur SSD 1To", 850.00, 25);

        produitDao.create(produit1);
        produitDao.create(produit2);
        produitDao.create(produit3);
        produitDao.create(produit4);
        produitDao.create(produit5);

        System.out.println(" 5 produits créés avec succès !");

        System.out.println("\n=== LISTE DE TOUS LES PRODUITS ===");
        List<ProduitIssam> produits = produitDao.findAll();
        for (ProduitIssam p : produits) {
            System.out.println("ID: " + p.getId() +
                    " | Nom: " + p.getNom() +
                    " | Prix: " + p.getPrix() + " DH" +
                    " | Quantité: " + p.getQuantite());
        }

        System.out.println("\n=== RECHERCHE DU PRODUIT AVEC ID=3 ===");
        ProduitIssam produitTrouve = produitDao.findById(3);
        if (produitTrouve != null) {
            System.out.println("Produit trouvé : " + produitTrouve.getNom() +
                    " | Prix: " + produitTrouve.getPrix() +
                    " | Quantité: " + produitTrouve.getQuantite());
        }

        System.out.println("\n=== MISE À JOUR DU PRODUIT ID=1 ===");
        ProduitIssam produitMaj = produitDao.findById(1);
        if (produitMaj != null) {
            produitMaj.setPrix(4800.00);
            produitMaj.setQuantite(8);
            produitDao.update(produitMaj);
            System.out.println(" Produit mis à jour : " + produitMaj.getNom() +
                    " | Nouveau prix: " + produitMaj.getPrix() +
                    " | Nouvelle quantité: " + produitMaj.getQuantite());
        }

        System.out.println("\n=== SUPPRESSION DU PRODUIT ID=5 ===");
        ProduitIssam produitSupp = produitDao.findById(5);
        if (produitSupp != null) {
            produitDao.delete(produitSupp);
            System.out.println(" Produit supprimé : " + produitSupp.getNom());
        }

        System.out.println("\n=== LISTE FINALE APRÈS MODIFICATIONS ===");
        produits = produitDao.findAll();
        for (ProduitIssam p : produits) {
            System.out.println("ID: " + p.getId() +
                    " | Nom: " + p.getNom() +
                    " | Prix: " + p.getPrix() + " DH" +
                    " | Quantité: " + p.getQuantite());
        }
    }
}