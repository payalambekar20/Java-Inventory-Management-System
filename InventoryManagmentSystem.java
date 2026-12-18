package com.Practice;
import java.lang.Exception;


import java.util.HashMap;

import java.util.Scanner;

class DuplicateProductException extends Exception{
	public DuplicateProductException(String message) {
		super(message);
	}
}
class InvalidPriceException extends Exception{
	public InvalidPriceException (String message) {
		super(message);
	}
}
class InvalidProductIdException extends Exception{
	public InvalidProductIdException(String message) {
		super(message);
	}
}

class Product{
	int productId;
	String productName;
	String category;
	double price;
	int quantity;
	Product(int pid,String pname,String category,double price,int quantity){
		this.productId=pid;
		this.productName=pname;
		this.category=category;
		this.price=price;
		this.quantity=quantity;
		
	}
	void display() {
		System.out.println("Product ID:"+productId);
		System.out.println("Product Name:"+productName);
		System.out.println("Category:"+category);
		System.out.println("Price:"+price);
		System.out.println("Quantity:"+quantity);
		System.out.println();
	}
}


public class InventoryManagmentSystem {
	static HashMap<Integer,Product>products=new  HashMap<>();
	static Scanner sc=new Scanner(System.in);
	
	//adding product in system
	static void addProduct() throws DuplicateProductException, InvalidPriceException {
		
		System.out.println("Enter product ID:");
		int id=sc.nextInt();
		sc.nextLine();
		if (products.containsKey(id)){
			throw new DuplicateProductException("Product ID alredy exist");
		}
		System.out.println("Enter product name:");
		String name=sc.nextLine();
		System.out.println("Enter category:");
		String category=sc.nextLine();
		System.out.println("Enter price:");
		double price=sc.nextDouble();
		if(price<=0) {
			throw new InvalidPriceException("Price must be greater than zero!");
		}
		System.out.println("Enter Quantity:");
		int quantity=sc.nextInt();
		if(quantity<0) {
			System.out.println("Quantity cannot be negetive!");
			return;
		}
		Product P=new Product(id,name,category,price,quantity);
		products.put(id, P);
		System.out.println("Product added successfully");
	}
	static void displayProduct() {     //display 
		if(products.isEmpty()) {
			System.out.println("No products available");
			return;
		}
		for(Product p:products.values()) {
			p.display();
		}
	}
	static void searchProduct() {  //searching product
		System.out.println("Enter product id to search:");
		int id=sc.nextInt();
		if(products.containsKey(id)) {
			Product p=products.get(id); //find and retrives product object stored under that id
			System.out.println("Prdouct found");
			p.display();
		}
		else {
			System.out.println("Product not found");
		}
	}
	static void updateProduct() { //updating product
		System.err.println("Enter product Id to update:");
		int id=sc.nextInt();
		sc.nextLine();
		if(products.containsKey(id)) {
			Product p=products.get(id);
			System.out.println("Enter new product name:");
			p.productName=sc.nextLine();
			System.out.println("Enter new category");
			p.category=sc.nextLine();
			System.out.println("Enter new price");
			p.price=sc.nextDouble();
			System.out.println("Enter new quantity");
			p.quantity=sc.nextInt();
			System.out.println("Product update successfully..");
			
		}
		else {
			System.out.println("product not foundzz");
		}
	}
	static void deleteProduct() {//deleting product
	    System.out.print("Enter Product Id to delete: ");
	    int id = sc.nextInt();

	    if (products.containsKey(id)) {//check if id exist or not
	        products.remove(id);
	        System.out.println("Product deleted successfully!");
	    } else {
	        System.out.println("Product not found!");
	    }
	}
	static void checkLowStock() {     //Low stock
		boolean found=false;
		for(Product p : products.values()) {
			if(p.quantity<=5) {
				System.out.println(p.productName+"-only"+" "+p.quantity+" "+"items left!");
				found=true;
			}
		}
		if(!found) {
			System.out.println("No low stock products!");
		}
	}
	static void checkProductStock() {     //Check available stock
		if(products.isEmpty()) {
			System.out.println("No products avaialble!");
			return;
		}
		System.out.println("*-------- PRODUCT STOCK REPORT --------*");
		for(Product p:products.values()) {
			System.out.println("Product ID:"+p.productId);
			System.out.println("Product Name:"+p.productName);
			System.out.println("Availabe Stock:"+p.quantity);
			System.out.println();
		}
	}
	static void generateBill() throws InvalidProductIdException{               //generating bill
	    System.out.print("Enter Product ID: ");
	    int id = sc.nextInt();
	        
	        if(!products.containsKey(id)) {
	        	throw new InvalidProductIdException("Invalid Product ID! Product does not exist.");
	        }
	        Product p= products.get(id);

	        System.out.print("Enter purchase quantity: ");
	        int qty = sc.nextInt();

	        if (qty > 0 && qty <= p.quantity) {
	            double total = p.price * qty;

	            p.quantity = p.quantity - qty;

	            System.out.println("*------ BILL ------*");
	            System.out.println("Product: " + p.productName);
	            System.out.println("Price: " + p.price);
	            System.out.println("Quantity: " + qty);
	            System.out.println("Total Amount: " + total);
	            System.out.println("=========Thank You for Shopping=======");
	        
	    } else {
            System.out.println("Invalid quantity or insufficient stock!");

	    }
	}

	public static void main(String[] args) {
	    int choice;
		    do {
		        System.out.println("\n*------ INVENTORY MANAGEMENT SYSTEM------*");
		        System.out.println("1. Add Product");
		        System.out.println("2. Display Products");
		        System.out.println("3. Search Product");
		        System.out.println("4. Update Product");
		        System.out.println("5. Delete Product");
		        System.out.println("6. Check Low Stock");
		        System.out.println("7. Check Product Stock");
		        System.out.println("8. Generate Bill");
		        System.out.println("9. Exit");

		        System.out.print("Enter your choice: ");
		        choice = sc.nextInt();

		        switch (choice) {
		            case 1:
		                try {
		                	addProduct();
		                }
		                catch(DuplicateProductException|InvalidPriceException e) {
		                	System.out.println(e.getMessage());
		                }
		                break;

		            case 2:
		                displayProduct();
		                break;

		            case 3:
		                searchProduct();
		                break;

		            case 4:
		                updateProduct();
		                break;

		            case 5:
		                deleteProduct();
		                break;
		                
		            case 6:
		            	checkLowStock();
		            	break;
		            	
		            case 7:
		            	checkProductStock();
		            	break;
		            	
		            case 8:
			               try {
			            	   generateBill();
			               }
			               catch(InvalidProductIdException e) {
			            	   System.out.println(e.getMessage());
			               }
			                break;

		            case 9:
		                System.out.println("Thank you for using Inventory Management System!");
		                break;

		            default:
		                System.out.println("Invalid choice!");
		        }

		    } while (choice != 9);
		

	}

}
