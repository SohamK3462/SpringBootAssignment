package com.example.SpringBootAssignment;

import java.util.ArrayList;
import java.util.List;

public class BookService {
    private final List<Book> books = new ArrayList<>();

    public  BookService(){
        books.add(new Book(1,"Harry Potter","Soham",244));
        books.add(new Book(2,"Twist","Arya",834));
        books.add(new Book(3,"Oliver","Sakshi",444));
        books.add(new Book(4,"Hamlet","Sohun",944));
    }

    public Book newBook(Book book){

        for (Book b:books)
        {
            if (b.getId()== book.getId())
            {
                return null;
            }
        }
        books.add(book);
        return book;
    }
    public List<Book> getAllBooks(){
        return books;
    }

    public Book getBook(int id){
        for (Book b:books)
        {
            if (b.getId()==id)
            {
                return b;
            }
        }
        return null;
    }

    public Book deleteBook(int id)
    {
        for (Book b:books)
        {
            if (b.getId()==id)
            {
                books.remove(b);
                return b;
            }
        }
        return null;
    }

    public Book updateBook(int id, String author)
    {
        for (Book b:books)
        {
            if (b.getId()==id)
            {
                b.setAuthor(author);
                return b;
            }
        }
        return null;
    }

    public Book searchAuth(String author)
    {
        for (Book b:books)
        {
            if (b.getAuthor().equals(author))
            {
                return b;
            }
        }
        return null;
    }


    public List<Book> filterBooks(double price)
    {
        List<Book> filter = new ArrayList<>();
        for (Book b:books)
        {
            if (b.getPrice()>500)
            {
                filter.add(b);
            }
        }
        return filter;
    }

    public Integer findNoOfBooks()
    {
        int count=0;
        for (Book b:books)
        {
            count++;
        }
        return count;
    }

    public Book expBook()
    {
        double price = 0;
        Book maxBook = new Book();
        for (Book b:books)
        {
           if(b.getPrice()>price)
           {
               price = b.getPrice();
               maxBook=b;
           }
        }
        return maxBook;
    }


}
