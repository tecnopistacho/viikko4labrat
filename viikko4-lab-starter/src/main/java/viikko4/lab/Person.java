package viikko4.lab;

public class Person {
    private String name;
    private Integer age;

    public Person(String name, Integer age) {
        if (name == null || name.trim().isEmpty()) { // nimi ei saa olla null, tyhjä tai pelkkää whitespacea
            throw new IllegalArgumentException("Väärä arvo!"); // invalid input -> Väärä arvo!
        }
        if (age == null || age < 0) { // ikä ei saa olla null eikä negatiivinen
            throw new IllegalArgumentException("Väärä arvo!");
        }

        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }
}

/* L1 — Person: konstruktorin validointi ja getterit
Mallinna henkilö oliona, jolla on nimi ja ikä.
•	Tarkoitus: harjoittele konstruktorissa tehtävää syötevalidointia ja kenttien kapselointia.
•	Talleta nimi (merkkijono) ja ikä (kokonaisluku, ei negatiivinen) yksityisiin kenttiin.
•	Konstruktori vastaanottaa nimen ja iän, validoi ne ja tallettaa arvot.
•	Tarjoa julkiset lukumetodit nimen ja iän lukemiseen.
Vaatimukset: nimi ei saa olla null/tyhjä/whitespace; ikä ei saa olla null eikä negatiivinen; virheellisestä syötteestä heitä IllegalArgumentException. (throw new IllegalArgumentException(”Väärä arvo!”); )
 
L1 — Person: Constructor Validation and Getters
Create a file called Person.java. Model a person as an object with a name and age.
- Goal: Practice input validation in the constructor and field encapsulation.
- Store the name (String) and age (Integer, non-negative) in private fields.
- The constructor receives the name and age, validates them, and stores the values.
- Provide public getter methods to read the name and age.
Requirements:
- Name must not be null, empty, or whitespace only.
- Age must not be null or negative.
- If the input is invalid, throw an IllegalArgumentException with the message "Väärä arvo!"
*/