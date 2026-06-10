package miniCmd;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import javax.swing.SwingUtilities;


public class Main {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		
//		Scanner sc = new Scanner(System.in);
//		
//		while(true) {
//			
//			System.out.println("CMD >");
//			
//			String comment = sc.nextLine();
//			
//			CommandHandler.execute(comment);
//			
//			
//		
//		}
		
		SwingUtilities.invokeLater(() -> new GUI());

		    
	

	}
}
	
	