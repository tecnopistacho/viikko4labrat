package viikko4.lab;

import java.util.LinkedList;

public class CourseCatalog {
    private LinkedList<Course> list = new LinkedList<>();

    public CourseCatalog(String n, Double c) {
        add(n, c); 
    }

    public void add(String n, Double c) {
        list.add(new Course(n, c));
    }

    public LinkedList<Course> searchByName(String q) {
        LinkedList<Course> result = new LinkedList<>();
        
        if (q == null || q.trim().isEmpty()) {
            return result;
        }

        String lowerQ = q.toLowerCase();
        for (Course course : list) {
            if (course.getName().toLowerCase().contains(lowerQ)) {
                result.add(course);
            }
        }
        return result;
    }

    public LinkedList<Course> searchSmaller(Double v) {
        if (v == null) {
            throw new IllegalArgumentException("Väärä arvo!");
        }

        LinkedList<Course> result = new LinkedList<>();
        for (Course course : list) {
            if (course.getCredits() < v) {
                result.add(course);
            }
        }
        return result;
    }

    public LinkedList<Course> searchGreaterOrEqual(Double v) {
        if (v == null) {
            throw new IllegalArgumentException("Väärä arvo!");
        }

        LinkedList<Course> result = new LinkedList<>();
        for (Course course : list) {
            if (course.getCredits() >= v) {
                result.add(course);
            }
        }
        return result;
    }

    public Double totalCreditsByName(String q) {
        if (q == null || q.trim().isEmpty()) {
            return 0.0;
        }

        double sum = 0.0;
        String lowerQ = q.toLowerCase();
        for (Course course : list) {
            if (course.getName().toLowerCase().contains(lowerQ)) {
                sum += course.getCredits();
            }
        }
        return sum;
    }
}