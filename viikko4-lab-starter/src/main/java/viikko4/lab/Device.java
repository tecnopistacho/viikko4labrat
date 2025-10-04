package viikko4.lab; 

public abstract class Device { 
    protected String name; 
    
    public Device(String name){ 
        if (name==null || name.trim().isEmpty()){ 
            throw new IllegalArgumentException("Väärä arvo!"); 
        }
        
        this.name=name; 
    } 
    
    public abstract Integer batteryPercent(); 
}

/* L10 — Device, Rechargeable, Phone, PowerBank, DeviceUtils: yhdistelytehtävä
Luo tiedostot Device.java, Rechargeable.java, Phone.java, PowerBank.java ja DeviceUtils.java. Yhdistä abstrakti luokka, rajapinta, validointi ja yksinkertainen tilalogiikka.
•	Device (abstrakti): tallettaa laitteen nimen ja velvoittaa aliluokan palauttamaan akun varauksen (kokonaisluku 0..100).
•	Rechargeable (rajapinta): määrittelee latausoperaation, joka vastaanottaa minuutteja.
•	Phone: konstruktori ottaa nimen ja alkutason (0..100). Käyttö vähentää akkua 1 % jokaista 5 minuuttia kohti (minimi 0). Lataus kasvattaa 1 % jokaista 2 minuuttia kohti (maksimi 100).
•	PowerBank: lataus +1 % / 1 min (maksimi 100). Lisäksi purku −1 % / 3 min (minimi 0).
•	DeviceUtils: apuluokka yhdellä staattisella metodilla, joka laskee annetun laitejoukon akun keskiarvon pyöristäen alaspäin (ohita null-alkiot; jos taulukko on null, tyhjä tai kaikki alkiot null → virhe).
Vaatimukset: kaikissa minuuttimetodeissa negatiivinen syöte on virhe (IllegalArgumentException). Akku rajataan jokaisen operaation jälkeen välille 0..100.

L10 — Device, Rechargeable, Phone, PowerBank, DeviceUtils: Integration Task
Create the files Device.java, Rechargeable.java, Phone.java, PowerBank.java, and DeviceUtils.java. Combine abstract classes, interfaces, validation, and simple state logic.
- Device (abstract): Stores the device’s name and requires subclasses to return the battery level (an integer between 0 and 100).
- Rechargeable (interface): Defines a charging operation that receives minutes.
- Phone:
    - Constructor takes name and initial battery level (0–100).
    - Usage reduces battery by 1% for every 5 minutes (minimum 0).
    - Charging increases battery by 1% for every 2 minutes (maximum 100).
- PowerBank:
    - Charging increases battery by 1% per 1 minute (maximum 100).
    - Discharging reduces battery by 1% per 3 minutes (minimum 0).
- DeviceUtils:
    - Utility class with one static method that calculates the average battery level of a given array of devices, rounding down.
    - Skip null elements.
    - If the array is null, empty, or all elements are null, throw an exception.
Requirements:
    - In all minute-based methods, negative input is an error (IllegalArgumentException).
    - Battery level must always be clamped between 0 and 100 after any operation.
*/