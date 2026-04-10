package assignment1;

public class CelsiusToFaranheit {

	public static void main(String[] args) {
		
		double celsius = 12.0;
		
		double faranheit = (celsius * 9/5) + 32;
		
		double kelvin = celsius + 273.15;
		
	
		System.out.println("*****Temperature Coversion Result is..*****");
		System.out.println(celsius + " Degrees Celsius is:");
		System.out.println(faranheit + " Degrees faranheit..");
		System.out.println(kelvin + " Degrees kelvin..");

	}

}
