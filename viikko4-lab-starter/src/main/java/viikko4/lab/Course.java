package viikko4.lab;

public class Course {
    private String name;
    private Double credits;

    public Course(String n, Double c) {
        if (n == null || n.trim().isEmpty() || c == null || c < 0) {
            throw new IllegalArgumentException("Väärä arvo!");
        }

        this.name = n;
        this.credits = c;
    }

    public String getName() {
        return name;
    }

    public Double getCredits() {
        return credits;
    }
}

/* L11 (valinnainen) — Course & CourseCatalog: rekisteri, haut ja summaus
Luo tiedostot Course.java ja CourseCatalog.java. Toteuta pienimuotoinen rekisteri defensiivisillä hauilla sekä summauksella.
•	Course tallettaa kurssin nimen ja opintopisteet (desimaalilukuna).
•	CourseCatalog ylläpitää sisäistä LinkedList<Course> -listaa, lisää ensimmäisen kurssin konstruktorissa, ja tarjoaa lisäysmetodin uusille kursseille.
•	Nimen mukainen haku (case-insensitive) palauttaa uuden listan osumista; tyhjä/null-haku palauttaa tyhjän listan.
•	Pistesuodatukset: erilliset metodit arvoille “<” ja “≥”; suodatusarvo ei saa olla null (muutoin virhe).
•	Nimiosuman kokonaispisteet: summataan osuvien kurssien pistemäärät; tyhjä/null-haku palauttaa 0.0.
Vaatimukset: kaikki haku- ja suodatusmetodit palauttavat uuden listan; sisäinen lista ei saa vuotaa.
 
L11 (optional) — Course & CourseCatalog: registry, searches, and summation
Create the files Course.java and CourseCatalog.java. Implement a small-scale registry with defensive searches and summation.
- Course stores the course name and credits (as a decimal number).
- CourseCatalog maintains an internal LinkedList<Course> list, adds the first course in the constructor, and provides a method for adding new courses.
- A name-based search (case-insensitive) returns a new list of matches; an empty or null search returns an empty list.
- Credit filters: separate methods for values “<” and “≥”; the filter value must not be null (otherwise an error).
- Total credits for name matches: sum the credit values of matching courses; an empty or null search returns 0.0.
- Requirements: all search and filter methods must return a new list; the internal list must not leak.
*/