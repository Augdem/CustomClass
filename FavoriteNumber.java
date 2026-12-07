public class FavoriteNumber {
private String name;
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

public FavoriteNumber(String name, boolean isPrime, Number N) { 
this.name = name;
this.value = 0;
this.isPrime = isPrime;
this.isOdd = false;
this.isEven = false;
this.N = N;
}

public int intValue(double value) { 
return (int) value;
}

public void checkPrime(double value) {
isPrime = false;
value = intValue(value);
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

public void rename(String newName) {
name = newName;
}

public String toString () {
return "";
}


}




