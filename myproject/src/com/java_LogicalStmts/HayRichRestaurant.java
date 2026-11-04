package com.java_LogicalStmts;

import java.util.Scanner;
// WA POC For RESTARUNT SCENARIO

public class HayRichRestaurant {

	public static void main(String[] args) {
		System.out.println("WeloCome to HAYRICH Bar&Restro");
		Scanner sc = new Scanner(System.in);
		String yn="";
		double totalBill=0;
		do {

			System.out.println("Select Item from MENU ");
			String menu = sc.next();

			switch (menu) {
			case "Food" -> {

				String fyn = "";
				double allFoodPrice = 0;

				do {
					System.out.println("Enter FoodItem");
					String foodItem = sc.next().toLowerCase();

					switch (foodItem) {
					case "biryani" -> {
						System.out.println("Biryani = 180rs");
						double biryaniPrice = 180.0;
						allFoodPrice += biryaniPrice;
					}

					case "staters" -> {
						System.out.println("Staters = 260rs");
						double statersPrice = 260.0;
						allFoodPrice += statersPrice;
					}

					case "pizza" -> {
						System.out.println("Pizza = 300rs");
						double pizzaPrice = 300.0;
						allFoodPrice += pizzaPrice;
					}

					case "icecream" -> {
						System.out.println("Ice Cream = 100rs");
						double iceCreamPrice = 100.0;
						allFoodPrice += iceCreamPrice;
					}

					default -> System.out.println("Entered Item is Not Available");
					}

					System.out.println("Do you want to continue? Enter Y or N");
					fyn = sc.next();

				} while (fyn.equalsIgnoreCase("y"));

				System.out.println("Total Food Price is: " + allFoodPrice);
				totalBill+=allFoodPrice;
				
			}
			case "Alcohol" -> {

			    String fyn = "";
			    double allAlcoholPrice = 0;

			    do {
			        System.out.println("Enter AlcoholItem");

			        String alcoholItem = sc.next().toLowerCase();

			        switch (alcoholItem) {

			            case "beer" -> {
			                System.out.println("Beer = 200rs");
			                double beerPrice = 200.0;
			                allAlcoholPrice += beerPrice;
			            }

			            case "whisky" -> {
			                System.out.println("Whisky = 500rs");
			                double whiskyPrice = 500.0;
			                allAlcoholPrice += whiskyPrice;
			            }

			            case "vodka" -> {
			                System.out.println("Vodka = 400rs");
			                double vodkaPrice = 400.0;
			                allAlcoholPrice += vodkaPrice;
			            }

			            case "rum" -> {
			                System.out.println("Rum = 350rs");
			                double rumPrice = 350.0;
			                allAlcoholPrice += rumPrice;
			            }

			            case "wine" -> {
			                System.out.println("Wine = 600rs");
			                double winePrice = 600.0;
			                allAlcoholPrice += winePrice;
			            }

			            default ->
			                System.out.println("Entered Alcohol Item is Not Available");
			        }

			        System.out.println("Do you want to continue? Enter Y or N");
			        fyn = sc.next();

			    } while (fyn.equalsIgnoreCase("y"));

			    System.out.println("Total Alcohol Price is: " + allAlcoholPrice);

			    totalBill += allAlcoholPrice;
			}
			
			case"Beverges"->{
				 String fyn = "";
				    double allBeveragesPrice = 0;

				    do {
				        System.out.println("Enter BeverageItem");

				        String beverageItem = sc.next().toLowerCase();

				        switch (beverageItem) {

				            case "tea" -> {
				                System.out.println("Tea = 20rs");
				                double teaPrice = 20.0;
				                allBeveragesPrice += teaPrice;
				            }

				            case "coffee" -> {
				                System.out.println("Coffee = 40rs");
				                double coffeePrice = 40.0;
				                allBeveragesPrice += coffeePrice;
				            }

				            case "cooldrink" -> {
				                System.out.println("Cool Drink = 50rs");
				                double coolDrinkPrice = 50.0;
				                allBeveragesPrice += coolDrinkPrice;
				            }

				            case "juice" -> {
				                System.out.println("Juice = 80rs");
				                double juicePrice = 80.0;
				                allBeveragesPrice += juicePrice;
				            }

				            case "milkshake" -> {
				                System.out.println("Milkshake = 120rs");
				                double milkshakePrice = 120.0;
				                allBeveragesPrice += milkshakePrice;
				            }

				            default ->
				                System.out.println("Entered Beverage is Not Available");
				        }

				        System.out.println("Do you want to continue? Enter Y or N");
				        fyn = sc.next();

				    } while (fyn.equalsIgnoreCase("y"));

				    System.out.println("Total Beverages Price is: " + allBeveragesPrice);
				    totalBill+=allBeveragesPrice;
				}
				
			}

			
			
			System.out.println("Do you want to continue with Menu..? Click Y for Yes N for No");
			yn = sc.next();
			

			
		}while(yn.equalsIgnoreCase("y"));
		System.out.println("Total_Bill is:"+totalBill);

	}
}
