public class Number {
private String name;

public String toString() {
return "Number name: " + name;
}

public Number(String name) {
this.name = name;
}

public void rename(String newName) {
this.name = newName;
}

public String getName() {
return name;
}


}