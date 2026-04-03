import java.util.Collections;
import java.util.HashMap;

public class Grades {
    public static void main(String[] args) {

        HashMap<String, Double> grades = new HashMap<>();

        grades.put("Ozan", 3.6);
        grades.put("Hormes", 2.2);
        grades.put("Kolxoz", 4.0);
        grades.put("Zanka", 4.0);
        grades.put("Jabber", 4.0);
        grades.put("Salamzade", 1.4);
        grades.put("Louis Vuitton", 1.1);

        double maxGpa = Collections.max(grades.values());
        System.out.println("Highest GPA: " + maxGpa);
        System.out.println("Highest GPA Students" );
        
        for(HashMap.Entry<String, Double> entry:grades.entrySet()){
            if (entry.getValue() == maxGpa){
                System.out.println(entry.getKey() + " ");
            }
        }
        
        double sum = 0;
        for (double gpa : grades.values()){
            sum += gpa;
        }
        double average = sum / grades.size();
        System.out.println("Average Grade: "+average);

        int belowAverage = 0;
        for(double gpa: grades.values()){
            if(gpa<average) belowAverage++;
        }
        System.out.println("Students below average GPA: " + belowAverage);



    }
}

