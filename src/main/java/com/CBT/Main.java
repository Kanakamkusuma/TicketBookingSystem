
import com.CBT.dao.MovieDAO;
import com.CBT.dao.ShowDAO;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        MovieDAO md=new MovieDAO();
        ShowDAO sd=new ShowDAO();

        Scanner s=new Scanner(System.in);
        System.out.println("Welcome to the Application");
        System.out.println("Enter your Choices:");
        System.out.println("1️⃣Admin\n2️⃣Customer\n3️⃣Exist");
        int choices=s.nextInt();
        switch (choices){
            case 1:
                System.out.println("Admin");
                System.out.println("Enter Your Choices Admin:");
                System.out.println("1️⃣Add Movies\n2️⃣Create Shows\n3️⃣Exist");
                int admin=s.nextInt();
                switch (admin){
                    case 1:
                        md.addMovies();
                        break;
                    case 2:
                        System.out.println("create shows");
                        sd.addShow();
                        break;
                    case 3:
                        System.out.println("Exist");


                }
                break;
            case 2:
                System.out.println("customer");
                System.out.println("Enter Your Choices :");
                System.out.println("1.View Seats\n2.Book Tickets\n3.Confirm Payment");
                break;
 }

}
}
