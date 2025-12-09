package org.hei;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        DataRetriever d = new DataRetriever();

        System.out.println("=== Catégories ===");
        List<Category> categories = d.getAllCategories();
        for (Category c : categories) {
            System.out.println(c.id + " - " + c.name);
        }

        System.out.println("\n=== Produits page 1, taille 3 ===");
        List<Product> products = d.getProductList(1, 3);
        for (Product p : products) {
            System.out.println(p.id + " - " + p.name + " - " + p.getCategoryName());
        }

        System.out.println("\n=== Recherche 'Dell' ===");
        List<Product> dellProducts = d.getProductsByCriteria("Dell", null, null, null);
        for (Product p : dellProducts) {
            System.out.println(p.id + " - " + p.name);
        }

        System.out.println("\n=== Tous produits ===");
        List<Product> allProducts = d.getProductsByCriteria(null, null, null, null, 1, 10);
        for (Product p : allProducts) {
            System.out.println(p.id + " - " + p.name);
        }
    }
}