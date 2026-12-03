public class PrimeCheckerTester {

public static void main(String[] args) {
PrimeChecker olin = new PrimeChecker();
for (int i = 1; i <= 10; i++) {
System.out.println(olin.getRandomizerPrime());
}
olin.num1 = olin.getRandomizerPrime(100, 50, 50);
olin.num2 = olin.getRandomizerPrime(100, 50, 50);
System.out.println("Special prime code: " + (olin.num1 * olin.num2) + ". Factors: " + olin.num1 + ", " + olin.num2);
}

}