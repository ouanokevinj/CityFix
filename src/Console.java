import java.util.Scanner;

public class Console{
    private final Scanner scan = new Scanner(System.in);

    public void welcome(){
        System.out.println("=========== CityFix ===========");
        System.out.println("1. Submit a Report");
        System.out.println("2. View All Cases");
        System.out.println("3. Search A Case");
        System.out.println("4. Update Status");
        System.out.println("5. Exit");
    }

    public void start(){
        boolean running = true;

        while(running){
            welcome();
            int choice = readInt("Choose an option (1-5): ", 1, 5);

            switch (choice) {
                case 1 -> System.out.println("Submit A Report");
                case 2 -> System.out.println("View All Cases");
                case 3 -> System.out.println("Search A Case");
                case 4 -> System.out.println("Update Status");
                case 5 ->  {
                    System.out.println("GoodBye");
                    running = false;
                }
            }
        }
    }

    private int readInt(String prompt, int min, int max){
        while(true){
            System.out.println(prompt);  
            String text = scan.nextLine().trim();
            
            if(text.isEmpty()) {
                System.out.println("Error: input cannot be empty.");
                continue;
            }

            try {
                int value = Integer.parseInt(text);

                if (value < min || value > max){
                    System.out.println("Error: Please enter a number within " + min + " - " + max );
                    continue;
                }
                return value;
                
            } catch (NumberFormatException e) {
                System.out.println("Error: Input valid numbers only.");
            }
        }
        
    }
    
}