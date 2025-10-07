import java.util.ArrayList;

public class GradeStatics {
    private ArrayList<Integer> grades;
    private ArrayList<Integer> gradesPassing;

    public GradeStatics (){
         this.grades = new ArrayList<>();
         this.gradesPassing = new ArrayList<>();
    }

    public void add (int gradeAdd){
        if (gradeAdd >= 0 && gradeAdd <= 100){
            this.grades.add(gradeAdd);
            if (gradeAdd >= 50){
                this.gradesPassing.add(gradeAdd);
            }
        }
    }

    public void pointsToGrade(){
        ArrayList<Integer> pointsGrade = new ArrayList<>();
        for (int i = 0; i < this.gradesPassing.size(); i++){
            if (this.grades.get(i) < 50){
                pointsGrade.add(0);
            }
            if (this.gradesPassing.get(i) < 60) {
                pointsGrade.add(1);
            } else if (this.gradesPassing.get(i) < 70) {
                pointsGrade.add(2);
            } else if (this.gradesPassing.get(i) < 80) {
                pointsGrade.add(3);
            } else if (this.gradesPassing.get(i) < 90) {
                pointsGrade.add(4);
            } else {
                pointsGrade.add(5);
            }
        }

        for (int i= 5; i >= 0; i--){
            System.out.println(i + ": " + stars(pointsGrade, i));
        }
    }

    public String stars (ArrayList<Integer> pointsGrade, int number){
        String star = "";
        for (int i = 0; i < pointsGrade.size(); i++){
            if (pointsGrade.get(i) == number){
                star += "*";
            }
        }
        return star;
    }

    public int sumAll (){
        int sum = 0;
        for (int i = 0; i < this.grades.size(); i++){
            sum += this.grades.get(i);
        }
        return sum;
    }

    public int sumPass (){
        int sum = 0;
        for (int i =0; i < this.gradesPassing.size(); i++){
            sum += this.gradesPassing.get(i);
        }
        return sum;
    }

    public double averageAll (){
        double average = (double) sumAll() / this.grades.size();
        return average;
    }

    public double averagePass (){
        double average = (double) sumPass() / this.gradesPassing.size();
        return average;
    }

    public ArrayList<Integer>  getGradesPassing(){
        return this.gradesPassing;
    }

}
