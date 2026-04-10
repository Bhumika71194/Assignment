package assignment1;

public class TrafficLight {

	public static void main(String[] args) {
		String light = "Red";
		String action;
		
		switch (light){
		case "Red":
			action = "STOP - Do not proceed";
			break;
		case "Yellow":
			action = "CAUTION - Prepare to stop";
			break;
		case "Green":
			action = "GO - Proceed safely";
			break;
		default:
			action = "UNKOWN signal - treat as Red.";
			break;
		}
		
		boolean isSafe = light.equals("Green");
		
		System.out.println("Light: "+light);
		System.out.println("Action: "+action);
		System.out.println("Safe to go: "+isSafe);

	}

}
