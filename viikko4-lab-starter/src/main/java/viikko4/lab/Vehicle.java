package viikko4.lab; 

public abstract class Vehicle { 
    protected String name; 
    
    public Vehicle(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Väärä arvo!");
        }
        this.name=name;
    } 
    
    public abstract Double travelTimeHours(Double km);
}

/* L4 — Vehicle, Bike, Car: perintä ja oma laskentalogiikka
Luo tiedostot Vehicle.java, Bike.java ja Car.java. Harjoittele saman sopimuksen eri toteutuksia aliluokissa.
•	Vehicle (abstrakti): tallettaa nimen ja edellyttää aliluokalta matka-ajan (tunneissa) laskevaa metodia.
•	Bike ja Car: tallettavat keskinopeuden (km/h) ja laskevat matka-ajan annetulle kilometrimäärälle kaavalla km / nopeus.
•	Validointi tehdään siellä missä tieto syntyy: nimi Vehicle-luokassa; nopeus aliluokissa; matka-arvo laskentametodissa.
Vaatimukset: nimi ei saa olla null/tyhjä; nopeus > 0; matka > 0; virheissä heitä IllegalArgumentException; palauta desimaaliluku ilman pyöristyksiä.

L4 — Vehicle, Bike, Car: Inheritance and Custom Calculation Logic
Create the files Vehicle.java, Bike.java, and Car.java. Practice implementing the same contract differently in subclasses.
- Vehicle (abstract): Stores the name and requires subclasses to implement a method that calculates travel time (in hours).
- Bike and Car: Store average speed (km/h) and calculate travel time for a given distance using the formula:
distance / speed
- Validation is done where the data originates:
- Name → validated in Vehicle
- Speed → validated in Bike and Car
- Distance → validated in the travel time method
Requirements:
- Name must not be null or empty
- Speed must be greater than 0
- Distance must be greater than 0
- Throw IllegalArgumentException("Väärä arvo!") for invalid input
- Return decimal values without rounding
- No print statements — only return values
*/