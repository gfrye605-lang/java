package javafiles;

public class Magic {
	public static void main(String[] args) {
  int myNumber = 2; // original number - can be any num > 0
  int stepOne = myNumber*myNumber;
  int stepTwo = stepOne+myNumber;
  int stepThree = stepTwo / myNumber;
  int stepFour = stepThree + 17;
  int stepFive = stepFour - myNumber;
  int stepSix = stepFive / 6;
  System.out.println(stepSix);

  // Outputs 3 no matter what!!

		

	}
}
