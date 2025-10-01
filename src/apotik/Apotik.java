package apotik;

import java.util.Random;
import java.util.Scanner;
import java.util.Vector;

public class Apotik {
	
	Scanner scan = new Scanner(System.in);
	Random rand = new Random();

	String name, address, medicine, ID, confirm, number;
	int menu, quantity, totalPrice, change, money, medicinePrice;
	
	Vector<String> namelist = new Vector<String>();
	Vector<String> medicinelist = new Vector<String>();
	Vector<String> addresslist = new Vector<String>();
	Vector<String> numberlist = new Vector<String>();
	Vector<Integer> quantitylist = new Vector<Integer>();
	
	public Apotik() {
		do {
			System.out.println("Apotik Transaction Recorder");
			System.out.println("===========================");
			System.out.println("1. Order Medicine");
			System.out.println("2. View Order History");
			System.out.println("3. Update Order History");
			System.out.println("4. Delete Order History");
			System.out.println("5. Exit");
			System.out.println(">> ");
			menu = scan.nextInt(); scan.nextLine();
			
			switch (menu) {
			case 1:
				do {
					System.out.println("Input customer name [ Must be alphanumberic and more than 5 characters ] : ");
					name = scan.nextLine();
				} while (alphanumberic(name) != true || !(name.length() > 5));
				
				do {
					System.out.println("Input Phone Number: ");
					number = scan.nextLine();
				} while (checkNum(number) != true || number.startsWith("0"));
				
				do {
					System.out.println("Input order address: ");
					address = scan.nextLine();
				} while (!(address.contains("Street") || address.contains("RT") || address.contains("RW")));
			
				do {
					System.out.println("Input Medicine: ");
					medicine = scan.nextLine();
				} while (!(medicine.equals("Panadola") || medicine.equals("Vitaciman") || medicine.equals("Combin")));
				
				do {
					System.out.println("Input Quantity: ");
					quantity = scan.nextInt(); scan.nextLine();
				} while (quantity > 0);
				
				do {
					System.out.println("Are u sure want to order this medicine?");
					confirm = scan.nextLine();
				} while (confirm.equals("Y") || confirm.equals("N"));
				
				if (confirm.equals("Y")) {
					do {
						System.out.println("Input money: ");
						money = scan.nextInt();
					} while (money < totalPrice);
					totalPrice = medicinePrice * quantity;
					change = money - totalPrice;
				}
				
				namelist.add(name);
				numberlist.add(number);
				addresslist.add(address);
				medicinelist.add(medicine);
				quantitylist.add(quantity);
				
				
				break;
			case 2:
				if (namelist.isEmpty()) {
					System.out.println("There is no prder medicine history!");
					System.out.println("Press enter to continue");
					scan.nextLine();
				} else {
					viewdata();
				}
				break;
			case 3:
				
				break;
			case 4:
				
				break;

			default:
				break;
			}
			
		} while (menu != 5);
	}
	
	private void viewdata() {
		for (int i = 0; i < numberlist.size(); i++) {
			for (int j = 0; j < numberlist.size() - i - 1; j++) {
				if (numberlist.get(j).compareTo(numberlist.get(j+1)) > 0) {
					int
					
				}
			}
		}
		
	}

	private boolean checkNum(String num) {
		for (int i = 0; i < num.length(); i++) {
			char c = num.charAt(i);
			if (!(c >= '0' && c <= '9')) {
				return false;
			}
		}
		return true;
	}

	private Boolean alphanumberic(String alphanumberic) {
		boolean huruf = false;
		boolean angka = false;
		for (int i = 0; i < alphanumberic.length(); i++) {
			char c = alphanumberic.charAt(i);
			if ((c >= 'A' && c <= 'Z' || c >= 'a' && c <= 'z')) {
				huruf = true;
			} else if (c >= '0' && c <= '9'){
				angka = true;
			} else {
				return false;				
			}
		} return huruf && angka;
	}
	
	public static void main(String[] args) {
		new Apotik();

	}

}
