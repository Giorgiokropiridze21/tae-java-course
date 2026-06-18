/** @author Giorgi Okropiridze */

package homework6;

public class Student {
    private String name;
    private int[] grades;

    public Student(String name, int[] grades){
        this.name = name;
        this.grades = grades;
    }

    public double averageGrade(){
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.length;
    }

    public String getStatus(){
        if (averageGrade() >= 60) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public static void main(String[] args){
        Student student = new Student("Giorgi", new int[]{85,92,78});
        System.out.println(student.averageGrade());
        System.out.println(student.getStatus());

        Student student2 = new Student("Cotne", new int[]{40,55,50});
        System.out.println(student2.averageGrade());
        System.out.println(student2.getStatus());
    }
}
