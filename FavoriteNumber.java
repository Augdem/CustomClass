public class FavoriteNumber {
private String name;
private int intValue;
private double value;
private boolean isPrime;
private double roundValue;
private boolean isOdd;
private boolean isEven;
private Number N;

public FavoriteNumber() {
this.name = "Undefined";
this.value = 0;
this.isPrime = false;
this.isOdd = false;
this.isEven = false;
this.N = null;
}

public FavoriteNumber(String name, double value, boolean isPrime, boolean isOdd, boolean isEven, Number N) { 
this.name = name;
this.value = value;
this.isPrime = isPrime;
this.isOdd = isOdd;
this.isEven = isEven;
this.N = N;
}

public FavoriteNumber(String name, double value, Number N) { 
this.name = name;
this.value = value;
this.isPrime = isPrime;
this.isOdd = false;
this.isEven = false;
this.N = N;
}

public double round(double value) {
roundValue = intValue((value + 5e-4) * 1e3);
roundValue = (double) (roundValue / 1e3);
return roundValue;
}

public int intValue(double value) { 
intValue = (int) value;
return intValue;
}

public void checkPrime() {
isPrime = false;

for (int i = 2; i <= value / 2; i++) {
if (value % i == 0 && value != i) {
isPrime = false;
i += value;
} 
else {
isPrime = true;
} 
}
}

public void checkEven() {
isEven = false;
if (value % 2.0 == 0) {
isEven = true;
}

}

public void checkOdd() {
isOdd = false;
if (value % 2.0 != 0) {
isOdd= true;
}

}



public void rename(String newName) {
name = newName;
}

public String toString () {
value = round(value);
if (value == intValue(value)) 
{

intValue = intValue(value);
return "First name: " + name + " | Value: " + intValue + " | " + N + " | Prime: " + isPrime 
+ " | Odd: " + isOdd + " | Even: " + isEven;

} else
return "First name: " + name + " | Value: " + value + " | " + N + " | Prime: " + isPrime 
+ " | Odd: " + isOdd + " | Even: " + isEven;
}
}






