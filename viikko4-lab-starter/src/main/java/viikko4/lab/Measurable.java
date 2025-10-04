package viikko4.lab; 

public interface Measurable { 
    Double measure(); 
}

/* L3 — Measurable & Thermometer: rajapinnan sopimus
Luo tiedostot Measable.java ja Thermometer.java. Erota sopimus (rajapinta) ja toteutus (luokka).
•	Measurable-rajapinta määrittää mittausoperaation, joka palauttaa desimaaliluvun.
•	Thermometer toteuttaa rajapinnan, tallettaa lämpötilan asteina (Celsius) ja palauttaa sen mittausmetodissa.
•	Lämpötila talletetaan konstruktorissa; null-lämpötila on virhe.
Vaatimukset: käytä virheellisissä syötteissä IllegalArgumentExceptionia; metodit palauttavat arvoja (ei tulostusta).

 L3 — Measurable & Thermometer: Interface Contract
Create the files Measurable.java and Thermometer.java. Separate the contract (interface) from the implementation (class).
- The Measurable interface defines a measurement operation that returns a decimal number.
- The Thermometer class implements the interface, stores temperature in degrees Celsius, and returns it via the measurement method.
- The temperature is stored in the constructor; a null temperature is considered invalid.
Requirements:
- Use IllegalArgumentException for invalid input.
- Methods must return values — no print statements.

Rajapinta = Interface = "Contract"
    - Interface = promise, contract. Any class that implements me must provide these methods.
    - It does not contain logic, just metod signatures.
    - Measurable is the interface, it promises that any class implementing it will have a measure() method that returns a Double

Luokka = Class = "Implementation"
- A class is the actual implementation of that contract
- It provides the real code that makes the method work
- Thermometer is the class that implements Measurable. It mdefines what measure() actually does
*/