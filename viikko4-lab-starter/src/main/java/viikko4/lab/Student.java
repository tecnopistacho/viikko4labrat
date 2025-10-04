package viikko4.lab; 

public class Student { 
    private String name; 
    private Integer credits; 

    public Student(String n,Integer c) { 
        if (n==null || n.trim().isEmpty()) {
            throw new IllegalArgumentException("Name must not be null or empty");
        }
        if (c==null || c<0) {
            throw new IllegalArgumentException("Credits must not be null and must be >= 0");
        }
        
        this.name=n; 
        this.credits=c;
    } 
    
    public String getName(){
        return name;
    } 
    
    public Integer getCredits(){
        return credits;
    } 
}

/* L7 — Student & StudentRegister: LinkedList sisäisenä rakenteena
Luo tiedostot Student.java ja StudentRegister.java. Käytä LinkedListiä opiskelijoiden tallettamiseen kapseloidusti.
•	Student tallettaa nimen ja opintopisteet yksityisiin kenttiin ja tarjoaa lukumetodit.
•	StudentRegister ylläpitää sisäistä LinkedList<Student> -listaa ja tarjoaa lisäysmetodin, joka luo ja tallettaa uuden opiskelijan.
Vaatimukset: opiskelijan nimi ei saa olla null/tyhjä; opintopisteet eivät saa olla null ja niiden tulee olla ≥ 0; rekisteri ei paljasta sisäistä listaansa.
 
L7 — Student & StudentRegister: LinkedList as Internal Structure
Create the files Student.java and StudentRegister.java. Use a LinkedList to store students in an encapsulated way.
- Student stores the student’s name and credit points in private fields, and provides getter methods.
- StudentRegister maintains an internal LinkedList<Student> and provides an add method that creates and stores a new student.
Requirements:
- A student’s name must not be null or empty
- Credit points must not be null and must be ≥ 0
- The register must not expose its internal list
*/