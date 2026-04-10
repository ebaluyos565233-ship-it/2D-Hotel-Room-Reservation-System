package baluyos.pkg;
import java.util.*;


public class Hotel_Room_Reservation_System {

	
	public static void main(String[] args) {
	Scanner sc = new Scanner (System.in);
		
	int hotel [][] = new int [7] [5];
	int choice;
	
	while (true) {

		System.out.println("=== HOTEL RESERVATION SYSTEM ===");		
		System.out.println("1. View Rooms");
		System.out.println("2. Check in");
		System.out.println("3. Check out");
		System.out.println("4. Exit");
		System.out.println();
		System.out.print("Enter choice: ");
		
		
		choice = sc.nextInt();
		
	 switch (choice) {
	 
	case 1: for (int i = 6; i >= 0; i--) {
		System.out.print("Floor" + (i+1) + ": ");
		
			for (int j = 0; j < 5;  j++) {
		System.out.print("[" + hotel[i][j] + "]");	
		
		
		}
			System.out.println();
	}
		break;

	case 2: 
		System.out.print("Enter floor(1-7): ");
		int floorIn = sc.nextInt() -1;
		System.out.print("Enter room (1-5): ");
        int roomIn = sc.nextInt() - 1; 
		
	if (floorIn < 0 || floorIn > 6 || roomIn < 0 || roomIn > 4 ) {
		System.out.println(" Invalid floor or room number");
		break;
	}
		if (hotel[floorIn][roomIn] == 0) { // Room unoccupied
			hotel[floorIn][roomIn] = 1; //Room is occupied
			System.out.println("Check in successful!");
		}
		else {
			System.out.println("Room already occupied");
		}
		break;
		
	case 3:
	
	System.out.println("Enter floor: ");
	int floorOut = sc.nextInt() - 1;
	
	System.out.println("Enter room: ");
	int roomOut = sc.nextInt() - 1;
	
	if (floorOut < 0 || floorOut > 6 || roomOut < 0 || roomOut > 4 ) {
		System.out.println("Invalid floor or room number");
		break;
	}
		if (hotel[floorOut] [roomOut] == 1) {
			hotel[floorOut][roomOut] = 0;
			System.out.println("Checkout Successful!");
			
		} else {
			  System.out.println("Room already empty");
			
		}
		break;
		
	 case 4:
		 System.out.println("Exiting System...");
		 sc.close();
		 return;
	default:
		System.out.println("Invalid choice. Try again.");
	
	}	
		
		
	}

	}

}
