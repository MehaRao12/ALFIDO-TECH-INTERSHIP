class Animal {
    
    void makeSound() {
        System.out.println("Animal makes a sound");
    }

    void sleep() {
        System.out.println("Animal is sleeping...");
    }
}


class Dog extends Animal {
   
    @Override
    void makeSound() {
        System.out.println("Dog barks");
    }

    void fetch() {
        System.out.println("Dog is fetching the ball");
    }
}


class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("Cat meows");
    }

    void scratch() {
        System.out.println("Cat is scratching the furniture");
    }
}


public class OOPDemo {
    public static void main(String[] args) {
        
        Animal myAnimal = new Animal();   
        Dog myDog = new Dog();           
        Cat myCat = new Cat();           

     
        myAnimal.makeSound();  
        myDog.makeSound();     
        myCat.makeSound();     

        
        myDog.fetch();        
        myCat.scratch();       
        
        myDog.sleep();         
        myCat.sleep();         
    }
}
