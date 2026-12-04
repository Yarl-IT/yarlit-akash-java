import java.util.Scanner;

class StudentMarks2D{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		int numStudent = 4;
		String[] subjects = {"ICT","Tamil","Maths"};
		int numSubjects = subjects.length; 
		
		int[][] marks = new int[numStudent][numSubjects];
		
		for(int i = 0;i<numStudent;i++){
			System.out.println("Enter marks for Student "+(i+1));
			
			for(int j = 0;j<numSubjects;j++){
				System.out.print(subjects[j]+" : ");
				marks[i][j] = sc.nextInt();
			}
			System.out.println();
		}
		
		System.out.println("Student\tICT\tTamil\tMaths\tTotal\tAverage");
		
		for(int i = 0;i<numStudent; i++){
			int total = 0;
			
			for(int j = 0;j<numSubjects;j++){
				total += marks[i][j];
			}
			
			double avg = (double) total / numSubjects;
			
			System.out.println("S"+(i+1)+"\tmark[i][0]"+"\tmark[i][1]"+"\tmark[i][2]"+"\t"+total+"\t"+avg);
			
		}
		sc.close();
		
		
		
	}
}