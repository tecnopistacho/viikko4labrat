package viikko4.lab; 

public class Thermometer implements Measurable { 
    private Double celsius; 
    
    public Thermometer(Double c){
        if (c == null) {
            throw new IllegalArgumentException("Väärä arvo!");
        }
        this.celsius=c;
    } 

    @Override
    public Double measure(){
        return celsius;
    } 
}


/* Measurable is the interface, the contract
 * Thermometer is the class, the implementation
 * The constructor validates the input
 * The measure method returns the temperature in Celsius
 */