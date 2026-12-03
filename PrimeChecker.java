public class PrimeChecker {
public int randomPrime;
private  int count;
private  int numInput1;
private int numInput2;
public   int num1;
public   int num2;
private  int depth;
private  boolean isPrime;
private  boolean isEven;
private  boolean isOdd;
private  String allPrimes;

// List of Primes checks and prints each prime number from num1 inclusive to num2 inclusive
// (simply looping by the absolute-value distance of num1 and num2 and checking each number 
// by dividing up to the depth 
// and starting the increment from the smaller or equal number)
// if PrimeCheck is true, it adds that value with a space, and it repeatedly calls primecheck with its own parameters
public void ListOfPrimesFrom(int num1, int num2, int depth) {

this.num1 = num1;
this.num2 = num2;
this.depth = depth;
this.allPrimes = allPrimes;

}
// getRandomizerPrime gets (prints) a number from 1 to 100 (2, 3, 5, 7, 11, 13, 17, 21, 23...)
// It does this by generating numbers from 1 to 100 until PrimeCheck approves one and returns that, with 50 depth,
// as 100, the greatest possible answer, has the greatest factor of 50

public int getRandomizerPrime() {
this.randomPrime = randomPrime;
this.depth = depth;
this.randomPrime = ((int)((Math.random() * 99) + 1));

while (!(PrimeCheck(this.randomPrime, 50))) {
this.randomPrime = ((int)((Math.random() * 99) + 1));
}
return this.randomPrime;
}

public int getRandomizerPrime(int numInput1, int depth, int numInput2) {
this.randomPrime = randomPrime;
this.depth = depth;
this.numInput1 = numInput1;
this.numInput2 = numInput2;

this.randomPrime = ((int)((Math.random() * this.numInput1) + 1));
while (!(PrimeCheck(this.randomPrime, this.depth)) || this.randomPrime < this.numInput2) {
this.randomPrime = ((int)((Math.random() * this.numInput1) + 1));
}
return this.randomPrime;
}




// PrimeCheck repeatedly divides an input by increments of one for as long as its depth demands.
// Once depth has been exhausted, it checks for any clean dividends
// besides the input--if so,it is not prime, otherwise it is.
public boolean PrimeCheck(int numInput1, int depth) {
this.isPrime = isPrime;
this.isPrime = false;

this.numInput1 = numInput1;
this.depth = depth;

for (int i = 2; i <= this.depth; i++) {
if (this.numInput1 % i == 0 && this.numInput1 != i) {
this.isPrime = false;
i += this.depth;
} else {
this.isPrime = true;
} 
}
return this.isPrime;
}
}
// To be efficient, evenchecknix 2 is called within primecheck first, but makes a special exception for 2


