package navin;
import java.util.Scanner;

public class Student {
	

	public static void main(String [] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("welcome to my restrunt what your choice sir!!");
		System.out.print("Enter the options veg or non-veg :");
		String option=sc.nextLine();
		int total=0;
		switch(option) {
		
		case "veg":
		{
		 System.out.println("menu:");
		 System.out.println("1.mashroom briyani");
		 System.out.println("2.parrota");
		 System.out.println("3.veg meals");
		 System.out.println("4.dosa");
		 System.out.println("5.fried rice");
		 System.out.print("enter you you like:");
		 String list=sc.nextLine();
		 switch(list) {
		 
		 case "mashroom briyani":{
			 short briyani_price=150;
			 byte alva_price=50;
			 byte water=20;
			 total=	briyani_price + alva_price + water;
			 System.out.println("price of mashroom briyani is:"+briyani_price);
			// System.out.println("if you need bread ahlva is "+alva_price);
			// System.out.println("if you need  water bottel is "+water);
			 System.out.println("price of bread alva is "+alva_price);
			 System.out.println("price of  water bottel is "+water);
		     System.out.println("total bill is "+total);
		     System.out.print("Are you sure can i place the oredr:(yes/no)");
		 	String confrim=sc.nextLine();
		 	switch(confrim) {
		 	case "yes":
		 	{
		 		System.out.println("your total bill amount is :"+total);
		 		System.out.print("enter your name sir:");
		 		String name=sc.nextLine();
		 		System.out.print("enter your address sir:");
		 		String address=sc.nextLine();
		 		System.out.println("-------------------------------------------------");
		 		System.out.println("pay the amount of "+total);
		 		System.out.println("-------------------------------------------------");
		 		System.out.print("order is placed by  "+ name +"delivered to the location of  "+ address);
		 	}
		 	break;
		 	case "no":
		 		System.out.print("oredr is cancelled!!!");
		 		default:
		 			System.out.println("Invalide input !!!");
		 	}

		 }
		 break;
		 case "parrota":
		 {
			 byte parrota_price=50;
			 byte steve =60;
			 total=parrota_price+steve;
			 System.out.println("price of parrota is"+parrota_price); 
			 System.out.println("price of sambar is"+steve); 
			 System.out.println("total price"+total); 
			 System.out.print("Are you sure can i place the oredr:(yes/no)");
				String confrim=sc.nextLine();
				switch(confrim) {
				case "yes":
				{
					System.out.println("your total bill amount is :"+total);
					System.out.print("enter your name sir:");
					String name=sc.nextLine();
					System.out.print("enter your address sir:");
					String address=sc.nextLine();
					System.out.println("-------------------------------------------------");
			 		System.out.println("pay the amount of "+total);
			 		System.out.println("-------------------------------------------------");
			 		System.out.print("order is placed by " +  name  +"delivered to the location of "+ address);
				}
				break;
				case "no":
					System.out.print("oredr is cancelled!!!");
					default:
						System.out.println("Invalide input !!!");
				}

			 
		 }
		 break;
		 case "veg meals":
		 {
			 byte meals=100;
			 byte complement=50;
			 total=meals+complement;
			 System.out.println("price of veg meals is"+meals); 
			 System.out.println("price of complement is"+complement); 
			 System.out.println("total price"+total); 
			 System.out.print("Are you sure can i place the oredr:(yes/no)");
				String confrim=sc.nextLine();
				switch(confrim) {
				case "yes":
				{
					System.out.println("your total bill amount is :"+total);
					System.out.print("enter your name sir:");
					String name=sc.nextLine();
					System.out.print("enter your address sir:");
					String address=sc.nextLine();
					System.out.println("-------------------------------------------------");
			 		System.out.println("pay the amount of "+total);
			 		System.out.println("-------------------------------------------------");
			 		System.out.print("order is placed by " +  name  + "delivered  to the location of " +  address);
				}
				break;
				case "no":
					System.out.print("oredr is cancelled!!!");
					default:
						System.out.println("Invalide input !!!");
				}

		 }
		 break;
		 case "dosa":
		 {
		 byte dosa_price=70;
		 byte sambar=60;
		 total=dosa_price+sambar;
		 System.out.println("price of dosa is"+dosa_price); 
		 System.out.println("price of sambar is"+sambar); 
		 System.out.println("total price"+total); 
		 System.out.print("Are you sure can i place the oredr:(yes/no)");
			String confrim=sc.nextLine();
			switch(confrim) {
			case "yes":
			{
				System.out.println("your total bill amount is :"+total);
				System.out.print("enter your name sir:");
				String name=sc.nextLine();
				System.out.print("enter your address sir:");
				String address=sc.nextLine();
				System.out.println("-------------------------------------------------");
		 		System.out.println("pay the amount of "+total);
		 		System.out.println("-------------------------------------------------");
		 		System.out.print("order is placed by " + name + "delivered  to the location of " + address);
			}
			break;
			case "no":
				System.out.print("oredr is cancelled!!!");
				default:
					System.out.println("Invalide input !!!");
			}

		 
		 }
		 break;
		 case "fried rice":
		 {
		 short fried_Rice_Price=150;
		 byte souce=30;
		 total=fried_Rice_Price + souce;
		 System.out.println("price of  fried rice is"+fried_Rice_Price);
		 System.out.println("price of souce is"+souce);
		 System.out.println("total bill is "+total); 
		 System.out.print("Are you sure can i place the oredr:(yes/no)");
			String confrim=sc.nextLine();
			switch(confrim) {
			case "yes":
			{
				System.out.println("your total bill amount is :"+total);
				System.out.print("enter your name sir:");
				String name=sc.nextLine();
				System.out.print("enter your address sir:");
				String address=sc.nextLine();
				System.out.println("-------------------------------------------------");
		 		System.out.println("pay the amount of "+total);
		 		System.out.println("-------------------------------------------------");
		 		System.out.print("order is placed by " +  name  + "delivered to the location of "  + address);
			}
			break;
			case "no":
				System.out.print("oredr is cancelled!!!");
				default:
					System.out.println("Invalide input !!!");
			}

		 }
		 break;
		 default:
			 System.out.println("Invalide menu please enter correct operator"); 
		}
		}
		break;
		case "non-veg":
		{
			
			 System.out.println("menu:");
			 System.out.println("1.mutton briyani");
			 System.out.println("2.fish fry");
			 System.out.println("3.chicken 65");
			 System.out.println("4.egg masala");
			 System.out.println("5.chicken rice");
			 System.out.print("enter you you like:");
			 String list=sc.nextLine();
			
			 switch(list) {
			 
			 case "mutton briyani":{
				 short briyani_price=150;
				 byte alva_price=50;
				 byte water=20;
				 total=briyani_price+alva_price+water;
				 System.out.println("price of mutton briyani is:"+briyani_price);
				 System.out.println("price of bread alva is "+alva_price);
				 System.out.println("price of  water bottel is "+water);
			     System.out.println("total bill is "+total);
			     System.out.print("Are you sure can i place the oredr:(yes/no)");
			 	String confrim=sc.nextLine();
			 	switch(confrim) {
			 	case "yes":
			 	{
			 		System.out.println("your total bill amount is :"+total);
			 		System.out.print("enter your name sir:");
			 		String name=sc.nextLine();
			 		System.out.print("enter your address sir:");
			 		String address=sc.nextLine();
			 		System.out.println("-------------------------------------------------");
			 		System.out.println("pay the amount of "+total);
			 		System.out.println("-------------------------------------------------");
			 		System.out.print("order is placed by " +  name  + "delivered to the location of " + address);
			 	}
			 	break;
			 	case "no":
			 		System.out.print("oredr is cancelled!!!");
			 		default:
			 			System.out.println("Invalide input !!!");
			 	}

			 }
			 break;
			 case "fish fry":
			 {
				 short fish_price=150;
				 byte toppings =60;
				 total=fish_price+toppings;
				 System.out.println("price of fish fry is"+fish_price); 
				 System.out.println("price of toppings is"+toppings); 
				 System.out.println("total price"+total); 
				 System.out.print("Are you sure can i place the oredr:(yes/no)");
					String confrim=sc.nextLine();
					switch(confrim) {
					case "yes":
					{
						System.out.println("your total bill amount is :"+total);
						System.out.print("enter your name sir:");
						String name=sc.nextLine();
						System.out.print("enter your address sir:");
						String address=sc.nextLine();
						System.out.println("-------------------------------------------------");
				 		System.out.println("pay the amount of "+total);
				 		System.out.println("-------------------------------------------------");
				 		System.out.print("order is placed by "  +  name  + "delivered to the location of " + address);
					}
					break;
					case "no":
						System.out.print("oredr is cancelled!!!");
						default:
							System.out.println("Invalide input !!!");
					}

				 
			 }
			 break;
			 case "chicken 65":
			 {
				 byte chicken=100;
				 byte toppings=50;
				 total=(chicken+toppings);
				 System.out.println("price of chicken 65 is"+chicken); 
				 System.out.println("price of toppings is"+toppings); 
				 System.out.println("total price"+total); 
				 System.out.print("Are you sure can i place the oredr:(yes/no)");
					String confrim=sc.nextLine();
					switch(confrim) {
					case "yes":
					{
						System.out.println("your total bill amount is :"+total);
						System.out.print("enter your name sir:");
						String name=sc.nextLine();
						System.out.print("enter your address sir:");
						String address=sc.nextLine();
						System.out.println("-------------------------------------------------");
				 		System.out.println("pay the amount of "+total);
				 		System.out.println("-------------------------------------------------");
				 		System.out.print("order is placed by " + name + " delivered to the location of  " + address);
					}
					break;
					case "no":
						System.out.print("oredr is cancelled!!!");
						default:
							System.out.println("Invalide input !!!");
					}

			 }
			 break;
			 case "egg masala":
			 {
			 byte egg_price=110;
			 total=egg_price;
			 System.out.println("price of dosa is"+egg_price);  
			 System.out.println("total price"+egg_price); 
			 System.out.print("Are you sure can i place the oredr:(yes/no)");
				String confrim=sc.nextLine();
				switch(confrim) {
				case "yes":
				{
					System.out.println("your total bill amount is :"+total);
					System.out.print("enter your name sir:");
					String name=sc.nextLine();
					System.out.print("enter your address sir:");
					String address=sc.nextLine();
					System.out.println("-------------------------------------------------");
			 		System.out.println("pay the amount of "+total);
			 		System.out.println("-------------------------------------------------");
			 		System.out.print("order is placed by " + name + "delivered  to the location of " + address);
				}
				break;
				case "no":
					System.out.print("oredr is cancelled!!!");
					default:
						System.out.println("Invalide input !!!");
				}

			 
			 }
			 break;
			 case "chicken rice":
			 {
			 short chicken_Rice_Price=150;
			 byte souce=30;
			 total=(chicken_Rice_Price + souce);
			 System.out.println("price of  fried rice is"+chicken_Rice_Price);
			 System.out.println("price of souce is"+souce);
			 System.out.println("total bill is "+total); 
			 System.out.print("Are you sure can i place the oredr:(yes/no)");
				String confrim=sc.nextLine();
				switch(confrim) {
				case "yes":
				{
					System.out.println("your total bill amount is :"+total);
					System.out.print("enter your name sir:");
					String name=sc.nextLine();
					System.out.print("enter your address sir:");
					String address=sc.nextLine();
					System.out.println("-------------------------------------------------");
			 		System.out.println("pay the amount of "+total);
			 		System.out.println("-------------------------------------------------");
			 		System.out.print("order is placed by  "+   name + "delivered to the location of  " + address);
				}
				break;
				case "no":
					System.out.print("oredr is cancelled!!!");
					default:
						System.out.println("Invalide input !!!");
				}

			 }
			 break;
			 default:
				 System.out.println("Invalide menu please enter correct operator"); 
			}
		}
		break;
		default:
			System.out.println("Invalide choice choose correct choice");
		}
		
	

	}   
}
