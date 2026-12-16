package collections;

class Data{
    public String name;
    public int age;

    Data(String _name, int _age){
        this.name = _name;
        this.age = _age;
    }

    public void getName(String _name) {
        this.name = _name;
    }
    public void getAge(int _age) {
        this.age = _age;
    }

    public Integer getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

}

public class Main {
    public static void main(String[] args){
        Data dataObj1 = new Data("Akshata", 23);
        Data dataObj2 = new Data("Akshatass", 25);
        dataObj1.getName("Aishwarya");
        System.out.println(dataObj1.getName());
    }
}
