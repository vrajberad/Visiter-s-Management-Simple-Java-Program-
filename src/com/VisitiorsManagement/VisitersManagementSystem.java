package com.VisitiorsManagement;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.util.*;

class InvalidNameException extends Exception {
	public InvalidNameException(String msg) {
		super(msg);
	}
}

class InvalidPhoneException extends Exception {
	public InvalidPhoneException(String msg) {
		super(msg);
	}
}

@SuppressWarnings("serial")
class InvalidPurposeException extends Exception {
	public InvalidPurposeException(String msg) {
		super(msg);
	}
}

@SuppressWarnings("serial")
class InputMismatchedException extends Exception {

}

@SuppressWarnings("serial")
class VehicalNoException extends Exception {
	public VehicalNoException(String msg) {
		super(msg);
	}

}

class Validator {

	void validateName(String name) throws InvalidNameException {
		if (name.trim().isEmpty()) {
			throw new InvalidNameException("Name cannot be empty");
		}
	}

	void validatePhone(String phone) throws InvalidPhoneException {
		if (!phone.matches("\\d{10}")) {
			throw new InvalidPhoneException("Phone must be exactly 10 digits.");
		}
	}

	void validatePurpose(String purpose) throws InvalidPurposeException {
		if(purpose.trim().length() < 3) {
//		if (!purpose.matches("Regular") || !purpose.matches("Admission") || !purpose.matches("Enquiry")
//				|| !purpose.matches("Visiters")) {
			throw new InvalidPurposeException("Purpose must valid.");
		}
	}

    void validVehicle(String vName) throws VehicalNoException{
    	if((vName.charAt(0)>'A'&& vName.charAt(0)<'Z') && (vName.charAt(1)>'A' && vName.charAt(1)<'Z')  && (vName.charAt(2)>'0' && vName.charAt(2)>'9' ) && (vName.charAt(2)>'0' && vName.charAt(2)>'9' )) {
    		
    	}
    
    }

}

class VisiterInput {

	int v_id;
	String v_name, v_phone, v_purpose, t_mode;

	public VisiterInput(int v_id, String v_name, String v_phone, String v_purpose, String t_mode) {
		this.v_id = v_id;
		this.v_name = v_name;
		this.v_phone = v_phone;
		this.v_purpose = v_purpose;
		this.t_mode = t_mode;
	}
}

public class VisitersManagementSystem {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		List<VisiterInput> vInfo = new ArrayList<>();
		String filePath = "Visitors Entry.txt";
		Validator validator = new Validator();

	
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
			
			File f = new File(filePath);
			if (f.length() == 0) {
				LocalDate cd = LocalDate.now();
				writer.write("Date: " + cd);
				writer.newLine();
				writer.write(String.format("%-6s | %-20s | %-12s | %-20s | %-15s | %-18s | %-18s", "ID", "Name",
						"Phone", "Purpose", "Mode", "Entry Time", "Exit Time"));
				writer.write(
						"\n------------------------------------------------------------------------------------------------------------------------------------------\n");
			}
		} catch (IOException e) {
			System.err.println("Setup Error: " + e.getMessage());
		}

		System.out.println("---Welcome to Visiters Management System---");

		int choice = 0;
		do {
			System.out.println("\n=== VISITOR ENTRY MANAGER ===");
			System.out.println("1. Add New Visitor");
			System.out.println("2. Check out Visitor");
			System.out.println("3. Search Visitor"); // You haven't implemented this yet!
			System.out.println("4. View All Visitor");
			System.out.println("5. View People Inside");
			System.out.println("6. Exit");
			System.out.print("Enter your choice: ");

			try {
				choice = sc.nextInt();
				sc.nextLine(); 
			} catch (InputMismatchException e) {
				System.out.println("Invalid input. Please enter a number.");
				sc.nextLine(); 
				continue;
			}

			int v_id;
			String v_name = "", v_phone = "", v_purpose = "", t_mode = "";

			switch (choice) {

			case 1: // ADD VISITOR
				System.out.println("\n--- NEW VISITOR ENTRY ---");
				v_id = 1000 + (int) (Math.random() * 9000);

//                System.out.print("Enter Name: ");
//                v_name = sc.nextLine();
				while (true) {
					System.out.print("Enter Name: ");
					v_name = sc.nextLine();

					try {
						validator.validateName(v_name);
						break; // valid → exit loop
					} catch (InvalidNameException e) {
						System.out.println("Error: " + e.getMessage());
						System.out.println("Please try again.\n");
					}
				}

//                System.out.print("Enter Phone no: ");
//                v_phone = sc.nextLine();

				while (true) {
					System.out.print("Enter Phone: ");
					v_phone = sc.nextLine();

					try {
						validator.validatePhone(v_phone);
						break;
					} catch (InvalidPhoneException e) {
						System.out.println("Error: " + e.getMessage());
						System.out.println("Please try again.\n");
					}
				}

//                System.out.print("Enter Purpose: ");
//                v_purpose = sc.nextLine();

				while (true) {
					System.out.print("Enter Purpose: ");
					v_purpose = sc.nextLine();

					try {
						validator.validatePurpose(v_purpose);
						break;
					} catch (InvalidPurposeException e) {
						System.out.println("Error: " + e.getMessage());
						System.out.println("Please try again with valid purpose.\n");
					}
				}

				System.out.print("Enter Vehicle No (or 'Walk'): ");
				t_mode = sc.nextLine();

				vInfo.add(new VisiterInput(v_id, v_name, v_phone, v_purpose, t_mode));

				try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
					DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MMM hh:mm a");
					String formattedTime = LocalDateTime.now().format(dtf);

					String line = String.format("%-6s | %-20s | %-12s | %-20s | %-15s | %-18s | %-18s", v_id, v_name,
							v_phone, v_purpose, t_mode, formattedTime, "PENDING");

					writer.write(line);
					writer.newLine();
					System.out.println(">> Success! Visitor Added. Pass ID: " + v_id);

				} catch (IOException e) {
					System.err.println("Error saving: " + e.getMessage());
				}
				break;

			case 2: // CHECK OUT
				System.out.println("\n--- VISITOR CHECK-OUT ---");
				System.out.print("Enter Visitor ID OR Name to Check Out: ");
				String input = sc.nextLine().trim();

				List<String> tempLines = new ArrayList<>();
				boolean found = false;

				try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
					String line;
					while ((line = reader.readLine()) != null) {
						String[] parts = line.split(" \\| ");

						// Validation: Line must have enough parts, match ID/Name, and be PENDING
						boolean isValidLine = parts.length > 6;

						if (isValidLine) {
							boolean matchesId = parts[0].trim().equalsIgnoreCase(input);
							boolean matchesName = parts[1].trim().equalsIgnoreCase(input);
							boolean isPending = parts[6].trim().equals("PENDING");

							if ((matchesId || matchesName) && isPending && !found) {
								found = true;

								// Setup Time

								// --- FIX FOR YEAR PARSING ERROR ---
								DateTimeFormatter dtf = new DateTimeFormatterBuilder().appendPattern("dd-MMM hh:mm a")
										.parseDefaulting(ChronoField.YEAR, LocalDate.now().getYear()).toFormatter();

								// --- MISSING LINE ADDED HERE ---
								String exitTime = LocalDateTime.now().format(dtf);

								// --- FIX: Use Index 5 for Entry Time, NOT Index 6 ---
								LocalDateTime entryObj = LocalDateTime.parse(parts[5].trim(), dtf);

								Duration duration = Duration.between(entryObj, LocalDateTime.now());
								long minutes = duration.toMinutes();

								// Reconstruct Line with Exit Time
								String newLine = String.format("%-6s | %-20s | %-12s | %-20s | %-15s | %-18s | %-18s",
										parts[0], parts[1], parts[2], parts[3], parts[4], parts[5], exitTime);

								tempLines.add(newLine);
								System.out.println(">> Success! Checked out: " + parts[1].trim());
								System.out.println(">> Total Duration: " + minutes + " minutes.");
							} else {
								tempLines.add(line); // Keep old line
							}
						} else {
							tempLines.add(line); // Keep headers/broken lines
						}
					}
				} catch (IOException e) {
					System.err.println("Error reading file: " + e.getMessage());
				}

				// Overwrite File
				if (found) {
					try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false))) {
						for (String str : tempLines) {
							writer.write(str);
							writer.newLine();
						}
					} catch (IOException e) {
						System.err.println("Error updating file: " + e.getMessage());
					}
				} else {
					System.out.println(">> Entry not found, or visitor already checked out.");
				}
				break;

			case 3:
				System.out.println("\n--- SEARCH VISITOR ---");
				System.out.print("Enter Name, ID, Phone, or Purpose to search: ");
				String keyword = sc.nextLine().trim().toLowerCase();

				// 1. Check if file exists
				if (!new File(filePath).exists()) {
					System.out.println(">> No records to search.");
					break;
				}

				try {
					
					List<String> results = Files.lines(Paths.get(filePath))
							.filter(line -> line.toLowerCase().contains(keyword)) 
							.toList(); 

					// 3. Display Results
					if (results.isEmpty()) {
						System.out.println(">> No matching records found for: " + keyword);
					} else {
						System.out.println("\n>> Found " + results.size() + " result(s):");

						System.out.println(String.format("%-6s | %-20s | %-12s | %-20s | %-15s | %-18s | %-18s", "ID",
								"Name", "Phone", "Purpose", "Mode", "Entry Time", "Exit Time"));
						System.out.println(
								"------------------------------------------------------------------------------------------------------------------------------------------");

						// Print each found line
						results.forEach(System.out::println);
					}

				} catch (IOException e) {
					System.err.println("Error reading file: " + e.getMessage());
				}
				break;

			case 4: // VIEW ALL
				File file = new File(filePath);
				if (!file.exists()) {
					System.out.println(">> No records found. Add a visitor first!");
					break;
				}

				System.out.println("\n--- ALL VISITOR RECORDS ---");
				try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
					String line;
					while ((line = reader.readLine()) != null) {
						System.out.println(line);
					}
				} catch (IOException e) {
					System.err.println("Error reading file: " + e.getMessage());
				}
				break;

			case 5: // VIEW PEOPLE INSIDE
				System.out.println("\n--- VISITORS CURRENTLY INSIDE ---");
				try {
					
					long count = Files.lines(Paths.get(filePath)).filter(line -> line.contains("PENDING"))
							.peek(System.out::println).count();

					System.out.println("\nTotal People Inside: " + count);
				} catch (IOException e) {
					System.out.println("Error reading file: " + e.getMessage());
				}
				break;

			case 6:
				System.out.println("Exiting System... Goodbye!");
				choice = 0; // Break loop
				break;

			default:
				System.out.println("Invalid choice.");
			}

		} while (choice != 0);

//        System.out.prin
	}
}