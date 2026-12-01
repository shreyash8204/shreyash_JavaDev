public class Marks {
    public static void main(String[] args){
        int s1=90, s2=80, s3=87, s4=75, s5=89;

        int total_marks = s1+s2+s3+s4+s5;
        double percentage = total_marks / 5;
        double avg_marks = total_marks / 5; 

        System.out.println("Total Marks: " + total_marks);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Average Marks: " + avg_marks);
    }
}
