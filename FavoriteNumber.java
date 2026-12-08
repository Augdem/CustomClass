public class FavoriteNumber {
private String name;
private int intValue;
private double value;
private boolean isPrime;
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
return (intValue(value * 10000)) / 10000;
}

public double intValue(double value) { 
value = (int) (value);
return value;

}

public void checkPrime() {
isPrime = false;
this.value = intValue(value);
for (int i = 2; i <= value / 2; i++) {
if (value % i == 0 && value != i) {
isPrime = false;
i += value;
} 
else {
this.isPrime = true;
} 
}
}

public void rename(String newName) {
name = newName;
}

public String toString () {


return "First name: " + name + " | Value: " + value + " | " + N + " | Prime: " + isPrime 
+ " | Odd: " + isOdd + " | Even: " + isEven;
}
}






