package viikko4.lab; 

public final class TravelUtils { 
    private TravelUtils(){
        // Apuluokka, jota ei ole tarkoitus instantioida (?) - A helper class that is not meant to be instantiated.
            // Utility class, a class that only has static methods
            // It is not supposed to be used like new TravelUtils(), that is why we write a private constructor
                // private TravelUtils() 
            // Why not leave it out since it is empty? 
                // If you don't write the constructor, Java will create a public default constructor
                // Then someone could do TravelUtils t = new TravelUtils();
                // By writing a private cconstructor, you say "This class is just a toolbox. You don't create objects from it"
    } 
    
    public static Double sumTravelTimes(Vehicle[] arr, Double km){ 
        // 1. Taulukko ei saa olla null
        if (arr == null || km == null || km <= 0) {
            throw new IllegalArgumentException("Väärä arvo!");
        }

        // 2. Kutsuu kullekin ajoneuvolle matka-ajan laskun ja palauttaa näiden summan
        double total = 0.0; // Variable to keep track of the total travel time
        for (Vehicle v : arr) { // For-each loop, go through each 'v' in the array 'arr'
            if (v != null) { // Check if its not null, if it is, skip it
                total += v.travelTimeHours(km); // calls the method travelTimeHours(km) on the current vehicle 'v' and adds the result to 'total'
            }
        }
        // Example: if arr contains a Bike and a Car, and km = 100, this loop will
            // Call bike.travelTimeHours(100)
            // Call car.travelTimeHours(100)
            // Add bot results together


        // 3. Palauttaa summan
        return total; 
    } 
}

/* L5 — TravelUtils: polymorfinen apumetodi
Luo tiedosto TravelUtils.java. Hyödynnä Vehicle-tyyppejä, jotka loit tehtävässä L4.
•	Toteuta apuluokka, jota ei ole tarkoitus instantioida.
•	Lisää siihen yksi julkinen staattinen metodi, joka vastaanottaa ajoneuvojen taulukon ja kilometrimäärän, kutsuu kullekin ajoneuvolle matka-ajan laskun ja palauttaa näiden summan.
•	Taulukossa saa olla null-alkioita — ohita ne.
Vaatimukset: taulukko ei saa olla null; kilometrimäärä ei saa olla null eikä ≤ 0; virheestä heitä IllegalArgumentException.

 L5 — TravelUtils: Polymorphic Helper Method
Create a file called TravelUtils.java. Make use of the Vehicle types you created in task L4.
- Implement a utility class that is not meant to be instantiated.
- Add one public static method that:
    - Receives an array of vehicles and a distance in kilometers
    - Calls the travel time calculation for each vehicle
    - Returns the sum of all travel times
- The array may contain null elements — skip those.
Requirements:
    - The array must not be null
    - The distance must not be null or ≤ 0
    - For invalid input, throw IllegalArgumentException("Väärä arvo!")
*/