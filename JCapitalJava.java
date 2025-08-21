import java.util.Scanner;

public class JCapitalJava {

        public static void main(String[] args) {
            
            Scanner scanner = new Scanner(System.in);
            
            System.out.println("South Africa");
            System.out.println("Nigeria");
            System.out.println("Zimbabwe");
            System.out.println("United Kingdom");
            System.out.println("America");
            System.out.println("Uganda");
            System.out.println("Angola");
            
            System.out.print("Choose a country: ");
            String country = scanner.nextLine();
            
            switch(country){
                case "South Africa": System.out.println("Pretoria");
                break;
                case "Nigeria": System.out.println("Abuja");
                break;
                case "Zimbabwe": System.out.println("Harare");
                break;
                case "United kingdom": System.out.println("London");
                break;
                case "America": System.out.println("Washington, D.C");
                break;
                case "Uganda": System.out.println("Kampala");
                break;
                case "Angola": System.out.println("Luanda");
            }
            scanner.close();
        
    }
    
}
