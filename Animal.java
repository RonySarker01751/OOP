public class Animal {
    String name;
    String eyeColor;
    int age;


    public static void main(String[] args) {
        Animal dog1 = new Animal();
        dog1.name = "Dog 1";
        dog1.eyeColor = "Black";
        dog1.age = 5;

        dog1.age(dog1.age);

        // Sit(dog1.name, dog1.eyeColor,dog1.age);
    }

    int age( int age){
        System.out.println(age);
        return age;
    }


    public static void Sit(String name, String eyeColor, int age){
        System.out.println("The " +name+ " is sitted" );
        
        Test test = new Test();
        System.out.println(test.max);
        // System.out.println(Test.var);
        
    }
}