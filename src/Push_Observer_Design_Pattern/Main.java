package Push_Observer_Design_Pattern;

import Push_Observer_Design_Pattern.Observer.DecrementObserver;
import Push_Observer_Design_Pattern.Observer.IncrementObserver;
import Push_Observer_Design_Pattern.StringOperations.StringOperations;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) {
        StringOperations sop = new StringOperations();

        sop.registerObserver(new IncrementObserver());
        sop.registerObserver(new DecrementObserver());

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Welcome to String Operations --------");

        outer:
        while(true){
            System.out.println("Choose 1: Increment String");
            System.out.println("Choose 2: Decrement String");
            System.out.println("Choose 3: Exit Program");

            try{
                int choice = Integer.parseInt(br.readLine());

                switch(choice){
                    case 1:
                        System.out.println("Enter characters to increment -");
                        String inc = br.readLine();
                        sop.incrementString(inc);
                        break;
                    case 2:
                        System.out.println("Enter length to decrement -");
                        int length = Integer.parseInt(br.readLine());
                        sop.decrementString(length);
                        break;
                    case 3:
                        break outer;
                }
            } catch (Exception e) {
                System.out.println("Invalid Input, Please try again!");
            }
        }
    }
}
