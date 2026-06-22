package sn.iage.isi.main;

import sn.iage.isi.entity.Book;
import sn.iage.isi.entity.Category;
import sn.iage.isi.repository.BookRepository;
import sn.iage.isi.repository.CategoryRepository;

import java.util.List;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CategoryRepository categoryRepository = new CategoryRepository();
        BookRepository bookRepository = new BookRepository();
        // Ajout de la catégorie Manga
        Category manga = Category.builder()
                .name("Manga")
                .state(true)
                .build();
        categoryRepository.create(manga);

        // Ajout de la catégorie Webtoon
        Category webtoon = Category.builder()
                .name("Webtoon")
                .state(true)
                .build();
        categoryRepository.create(webtoon);

        // liste des catégories
        List<Category> categories = categoryRepository.getAll();
        for (Category c : categories) {
            System.out.println(c);
        }
        // Ajouter un livre
//        Book book = new Book();
//        book.setTitle("Demon Slayer: Kimetsu no Yaiba");
//        book.setAuthor("Koyoharu Gotouge");
//        book.setPublicationYear(2016);
//        book.setCountPages(192);
//        book.setCategory(categoryRepository.getById(1));
//        bookRepository.createBook(book);

        // Liste de tous les livres
//        List<Book> books = bookRepository.ListAllBooks();
//        for (Book b : books) {
//            System.out.println(b);
//        }

        // Trouver un livre grace à son id
//        Book book = bookRepository.findBookById(1);
//        System.out.println(book);

        // Trouver un livre grace à son isbn
//        Book book = bookRepository.findBookByIsbn("978-0-3746-4427-7");
//        System.out.println(book);

        // Modifier un livre
//        Book b = new Book();
//        b.setTitle("Black Clover - Tome 2");
//        b.setAuthor("Yūki Tabata");
//        b.setPublicationYear(2015);
//        b.setCountPages(200);
//        b.setCategory(categoryRepository.getById(1));
//        bookRepository.updateBook(2, b);

        // Supprimer un livre
//        bookRepository.deleteBook(5);

        // Liste des livres par catégory
//        List<Book> books = bookRepository.ListeBooksByCategory("manga");
//        for (Book b : books) {
//            System.out.println(b);
//        }
        // Le nombre de livres par catégorie
//        String categoryName = "manga";
//        long nb = bookRepository.countBooksByCategory(categoryName);
//        System.out.println("La catégorie " + categoryName  + " a un total de: " + nb + "nombre de livre");

        // Le nombre total de livres
//        long nb = bookRepository.countAllBooks();
//        System.out.println("Le nombre total de livre : " + nb);

        // Rechercher des livres par titre
//        List<Book> books = bookRepository.searchBooksByTitle("b");
//        for(Book book : books){
//            System.out.println(book);
//        }

        // La rechercher des livres par auteur
        List<Book> livres = bookRepository.searchBooksByAuthor("ta");
        for(Book book : livres){
            System.out.println(book);
        }

        // la rechercher des livres dans une année donnée
        List<Book> books = bookRepository.searchBooksAfterYear(2015);
        for (Book book : books) {
            System.out.println(book);
        }


    }
}