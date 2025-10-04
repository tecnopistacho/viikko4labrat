package viikko4.lab;

public abstract class Animal {
    protected String name;

    public Animal(String name) {
        if (name == null || name.isEmpty()) { // Null/Tyhjä nimi on virhe
            throw new IllegalArgumentException("Nimi ei voi olla tyhjä tai null");
        }
        this.name = name;
    }

    public abstract String sound();
}

/*L2 — Animal, Dog, Cat: abstrakti luokka ja ylikirjoitus
Luo tiedostot Animal.java, Dog.java ja Cat.java. Harjoittele abstraktia luokkaa ja aliluokan velvoitetta toteuttaa sopimus.
•	Animal (abstrakti): tallettaa eläimen nimen ja validoi sen konstruktorissa yhdessä paikassa.
•	Animal määrittää abstraktin äänimetodin, jonka aliluokan on toteutettava.
•	Dog: toteuttaa äänimetodin koiran äänenä; Cat: toteuttaa äänimetodin kissan äänenä.
•	Aliluokkien konstruktorit ketjuttavat nimen yliluokan konstruktorille.
Vaatimukset: null/tyhjä nimi on virhe; äänimetodit palauttavat täsmälliset merkkijonot; ei tulostuksia.

L2 — Animal, Dog, Cat: Abstract Class and Overriding
Create the files Animal.java, Dog.java, and Cat.java. Practice using an abstract class and enforcing subclass implementation of a contract.
- Animal (abstract): Stores the animal’s name and validates it in the constructor in one place.
- Animal defines an abstract sound method, which the subclass must implement.
- Dog: Implements the sound method with a dog sound.
- Cat: Implements the sound method with a cat sound.
- Subclass constructors chain the name to the superclass constructor.
Requirements:
- A null or empty name is invalid.
- The sound methods must return precise strings.
- No print statements — only return values.
*/