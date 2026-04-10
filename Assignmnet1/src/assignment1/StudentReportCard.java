package assignment1;

public class StudentReportCard {

	public static void main(String[] args) {
		int maths= 88;
		int science = 76;
		int english = 92;
		int history = 68;
		int javaProgramming = 95;
		
		int totalMarks = maths + science + english + history + javaProgramming;
		double percentage = (double)totalMarks / 5;
		
		char grade;
		if(percentage >= 90) {
			grade = 'A';
		}
		else if(percentage >= 80) {
			grade = 'A';
		}
		else if(percentage >= 70) {
			grade = 'B';
		}
		else if(percentage >= 60) {
			grade = 'C';
		}
		else if(percentage >= 50) {
			grade = 'D';
		}
		else {
			grade = 'F';
		}
		
		boolean passedAll =(maths >= 40 && english >= 40 && english >= 40 && history >= 40 && javaProgramming >= 40);
		
		String passStatus = passedAll ? "PASS" : "FAIL";
		
		int highest = Math.max(maths, Math.max(science, Math.max(english, Math.max(history, javaProgramming))));
		int lowest = Math.min(maths, Math.min(science, Math.min(english, Math.min(history, javaProgramming))));
		
		boolean isEligibleForScholarship = (percentage >= 85 && passedAll);
		
		String scholarshipStatus = isEligibleForScholarship ? "Eligible for Merit Scholarship" : "Not Eligible (below 85%)";
		
		System.out.println("*****Student Report*****");
		System.out.println("Maths: "+maths+" Science: "+science+" English: "+english+" History: "+history+" Java Programming: "+javaProgramming);
		System.out.println("Total: "+totalMarks+" Percentage: "+percentage+"%");
		System.out.println("Grade: "+grade+" Status: "+passStatus);
		System.out.println("Highest Score: "+highest+" Lowest Score: "+lowest);
		System.out.println("Scholarship: "+scholarshipStatus);
		
		
		

	}

}
