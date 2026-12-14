public class FavoriteNumberTester {

public static void main(String[] args) {
Number N7 = new Number("Seven");
Number N13 = new Number("Thirteen");
Number I1 = new Number("Pi");
FavoriteNumber FN1 = new FavoriteNumber("Paul", 7,  N7); 
FN1.checkPrime();
FavoriteNumber FN2 = new FavoriteNumber();

FavoriteNumber FN3 = new FavoriteNumber("Mark", 14, true, true, false, N13); 
FavoriteNumber FN4 = new FavoriteNumber("Oily", Math.E,  I1);
FN1.checkOdd();
I1.rename("e");
FN4.rename("Euler");

FN4.checkPrime();
FN3.checkPrime();
N13.rename("Fourteen");

System.out.println(FN1);
System.out.println(FN2);
System.out.println(FN3);
System.out.println(FN4);
}

}