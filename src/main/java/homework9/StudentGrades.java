/** @author Giorgi Okropiridze */

package homework9;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class StudentGrades {


    private HashMap<String, List<Integer>> grades = new HashMap<>();

    public void addStudent(String name, List<Integer> scores){
        grades.put(name,scores);
    }

    public double averageFor(String name){
        List<Integer> scores = grades.get(name);
        int sum = 0;
        for (int score : scores) {
            sum += score;
        }
        return (double) sum / scores.size();
    }

    public static void main(String[] args){
        StudentGrades studentGrades = new StudentGrades();

        studentGrades.addStudent("Anna", new ArrayList<>(Arrays.asList(85, 92, 78, 90)));
        studentGrades.addStudent("Beka", new ArrayList<>(Arrays.asList(70, 65, 80, 75)));
        studentGrades.addStudent("Cika", new ArrayList<>(Arrays.asList(95, 98, 92, 100)));

        for (String name : studentGrades.grades.keySet()){
            double avg = studentGrades.averageFor(name);
            System.out.printf("%s: %s avg=%.2f%n", name, studentGrades.grades.get(name), avg);
        }
    }
}
