package com.bookrepo.bookrepository.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Book Title is Required")
    private String title;

    @NotBlank(message = "Author Name is Required")
    private String author;

    @NotNull(message = "Price is Required")
    @Positive(message = "Price Must be Greater then 0.00₹")
    private Double price;

    @NotNull(message = "Published Year is Required")
    private Integer publishedYear;

    public Book(){} // Default Constructor


    //Constructor
    public Book(String title, String author, Double price, Integer publishedYear){
        this.title = title;
        this.author = author;
        this.price = price;
        this.publishedYear = publishedYear;
    }

    //Getter & Setter
    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }

    public String getTitle(){
        return title;
    }
    public void setTitle(String title){
        this.title = title;
    }

    public String getAuthor(){
        return author;
    }
    public void setAuthor(String author){
        this.author = author;
    }

    public Double getPrice(){
        return price;
    }
    public void setPrice(Double price){
        this.price = price;
    }

    public Integer getPublishedYear(){
        return publishedYear;
    }
    public void setPublishedYear(Integer publishedYear){
        this.publishedYear = publishedYear;
    }
}
