package viikko4.lab; 

public class Phone extends Device implements Rechargeable { 
    private int battery; 

    public Phone(String name,Integer b){ 
        super(name); 

        if (b == null || b < 0 || b > 100){ 
            throw new IllegalArgumentException("Väärä arvo!"); 
        }

        this.battery=b;
    } 

    public void use(Integer minutes){ 
        if (minutes == null || minutes < 0){ 
            throw new IllegalArgumentException("Väärä arvo!"); 
        } 

        int reduction = minutes / 5; // 1 % every 5 minutes
        battery = Math.max(0, battery - reduction);
    } 
    
    public void recharge(Integer minutes){ 
        if (minutes == null || minutes < 0){ 
            throw new IllegalArgumentException("Väärä arvo!"); 
        } 

        int increase = minutes / 2; // 1 % every 2 minutes
        battery = Math.min(100, battery + increase);
    }
        
    public Integer batteryPercent(){ 
        return battery; 
    } 
}