package viikko4.lab; 
import java.util.LinkedList; 

public class StudentRegister { 
    private LinkedList<Student> students=new LinkedList<>(); 
    
    public void add(String n,Integer c){ 
        students.add(new Student(n,c));
    } 
        
    public LinkedList<Student> searchByName(String q){ 
        LinkedList<Student> result = new LinkedList<>(); // create empty list named 'result'
        for (Student s : students) { // loop through each student 's' in the 'students' list
            if (s.getName().contains(q)) { // search if the name of student 's' contains the query string 'q'
                result.add(s); // if it does, add student 's' to the 'result' list
            }
        }
        return result; // return the 'result' list
    } 

    // Same logic, but for credits Less and GreaterOrEqual
    public LinkedList<Student> searchCreditsLessThan(int x){
        LinkedList<Student> result = new LinkedList<>();
        for (Student s : students) {
            if (s.getCredits() < x) {
                result.add(s);
            }
        }
        return result; 
    } 
    
    public LinkedList<Student> searchCreditsGreaterOrEqual(int x){ 
        LinkedList<Student> result = new LinkedList<>();
        for (Student s : students) {
            if (s.getCredits() >= x) {
                result.add(s);
            }
        }
        return result; 
    }
    

    // L8 - Search without leaking internal structure
    public LinkedList<Student> searchByNameCaseInsensitive(String query) {
        LinkedList<Student> result = new LinkedList<>(); // Empty list to store results

        if (query == null || query.trim().isEmpty()) {
            return result; // return empty list if query is null or empty
        }

        String lowerQuery = query.toLowerCase(); // Convert query to lowercase for case-insensitive comparison

        for (Student s : students) { // Loop through each student in the internal list
            if (s.getName().toLowerCase().contains(lowerQuery)) { // checks if the student's name contains the query string, case-insensitively
                result.add(s); // Add matching student to the result list
            }
        }
        return result; // Return the new list of matching students
    }

    
}

/* L8 - Muokkaa StudentRegister.java-tiedostoa. Toteuta haku, joka ei vuoda sisäistä rakennetta.
•	Lisää julkinen metodi, joka vastaanottaa hakutekstin ja palauttaa uuden listan opiskelijoista, joiden nimi sisältää hakutekstin kirjainkoosta riippumatta.
•	Tyhjä tai null-hakuteksti palauttaa tyhjän listan.
•	Palauta aina uusi lista — älä palauta sisäistä LinkedList-viitettä.
Vaatimukset: järjestystä ei tarvitse muuttaa; alkuperäinen järjestys saa säilyä.

L8 — StudentRegister: Search Without Leaking Internal Structure
Modify the StudentRegister.java file. Implement a search method that does not expose the internal structure.
- Add a public method that receives a search string and returns a new list of students whose names contain the search string, case-insensitively.
- If the search string is null or empty, return an empty list.
- Always return a new list — never return the internal LinkedList reference.
Requirements:
- You do not need to change the order; the original order may remain.




L9 — StudentRegister: opintopisteisiin perustuvat haut
Muokkaa StudentRegister.java-tiedostoa. Lisää kaksi uutta suodatusta.
•	Lisää metodi, joka palauttaa uuden listan opiskelijoista, joiden opintopisteet ovat vähemmän kuin annettu raja-arvo.
•	Lisää metodi, joka palauttaa uuden listan opiskelijoista, joiden opintopisteet ovat suuremmat tai yhtä suuret kuin annettu raja-arvo.
•	Molemmat metodit palauttavat uuden listan; alkuperäinen järjestys säilyy.
Vaatimukset: älä palauta sisäistä listaa; mitään erityistä validointia raja-arvolle ei vaadita.

L9 — StudentRegister: Credit-Based Filtering
Modify the StudentRegister.java file. Add two new filtering methods:
- Add a method that returns a new list of students whose credit points are less than the given threshold.
- Add a method that returns a new list of students whose credit points are greater than or equal to the given threshold.
- Both methods must return a new list; the original order may remain unchanged.
Requirements:
- Do not return the internal list.
- No special validation is required for the threshold value.
*/