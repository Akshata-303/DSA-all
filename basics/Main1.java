package basics;
//classes , objects and methods
class Test{
    int age;
    public void assignAge(int num){
        age = num;
    }

    //parametrized function
    public int sum(int num1, int num2){
        return num1 + num2;
    }
}

public class Main1 {

    private static void print(){
        System.out.println("hey its me akshata");
    }

    private static int num(){
        return 10;
    }

    public static void main(String[] args){
        Test test1 = new Test();
        test1.assignAge(10);

        Test test2 = new Test();
        test2.assignAge(30);

        System.out.println(test1.age);
        System.out.println(test2.age);

        print();
        System.out.println(num());

        Test s1 = new Test();
        System.out.println(s1.sum(10,20));


    }
}
