package viikko4.lab;

public class Book {
    private String title, author;
    private Integer year;

    public Book(String t, String a, Integer y) {
        if (t == null || t.trim().isEmpty() || a == null || a.trim().isEmpty() || y == null || y < 0) {
            throw new IllegalArgumentException("Väärä arvo!");
        }

        this.title = t;
        this.author = a;
        this.year = y;
    }

    public String label() {
        return this.author + ": " + this.title + " (" + this.year + ")";
    }
} 

/* L6 — Book: kapselointi ja määrämuotoinen esitysteksti
Luo tiedosto Book.java. Harjoittele selkeän esitystekstin rakentamista.
•	Talleta kirjan nimi, tekijä ja julkaisuvuosi yksityisiin kenttiin konstruktorin kautta.
•	Tarjoa julkinen metodi, joka palauttaa täsmälleen muotoillun tekstin: tekijä: nimi (vuosi).
Vaatimukset: nimi ja tekijä eivät saa olla null/tyhjiä; vuosi ei saa olla null ja sen tulee olla ≥ 0; virheissä käytä IllegalArgumentExceptionia.

L6 — Book: Encapsulation and Formatted Display Text
Create a file called Book.java. Practice building a clear, formatted representation of an object.
- Store the book’s title, author, and publication year in private fields, set via the constructor.
- Provide a public method that returns a precisely formatted string:
author: title (year)
Requirements:
- Title and author must not be null or empty
- Year must not be null and must be ≥ 0
- For invalid input, throw IllegalArgumentException("Väärä arvo!")
*/