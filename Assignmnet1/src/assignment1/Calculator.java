package assignment1;

public class Calculator {

	public static void main(String[] args) {
		double ricePrice = 250.0;
		double oilPrice = 180.0;
		double breadPrice = 45.0;
		double milkPrice = 90.0;
		double eggPrice = 84.0;
		
		double subtotal = ricePrice + oilPrice + breadPrice + milkPrice + eggPrice;
		
		double gst = (subtotal > 500)?(subtotal * 0.05) :0.0;
		
		double total = subtotal;
		total += gst;
		
		double discount = (total > 600) ? (total * 0.10) : 0.0;
		
		total -= discount;
		
		System.out.println("Subtotal: Rs. "+subtotal);
		System.out.println("GST (5%): Rs. "+gst);
		System.out.println("Discount: Rs. "+discount);
		System.out.println("TOTAL: Rs. "+total);
		
		
		

	}

}
