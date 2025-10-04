package viikko4.lab; 

public class PowerBank extends Device implements Rechargeable { 
    private int battery; 

    public PowerBank(String name,Integer b){ 
        super(name);

        if (b == null || b < 0 || b > 100){ 
            throw new IllegalArgumentException("Väärä arvo!"); 
        }

        this.battery=b;
    } 

    public void recharge(Integer minutes){ 
        if (minutes == null || minutes < 0){ 
            throw new IllegalArgumentException("Väärä arvo!"); 
        } 

        int increase = minutes; // 1 % every 1 minute
        battery = Math.min(100, battery + increase);
    } 

    public void discharge(Integer minutes){ 
        if (minutes == null || minutes < 0){ 
            throw new IllegalArgumentException("Väärä arvo!"); 
        } 

        int reduction = minutes / 3; // 1 % every 3 minutes
        battery = Math.max(0, battery - reduction);
    } 
    
    public Integer batteryPercent(){ 
        return battery; 
    } 
}