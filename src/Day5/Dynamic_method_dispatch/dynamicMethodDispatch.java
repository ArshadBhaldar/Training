package Day5.Dynamic_method_dispatch;

public class dynamicMethodDispatch {
    class Animal{
        void sound(){
            System.out.println("Animal Sound");
        }
    }

    class Dog extends Animal{
        @Override
        void sound(){
            System.out.println("Dog Barks");
        }
    }

    class Cat extends Animal{
        @Override
        void sound(){
            System.out.println("Cat meows");
        }
    }
        public void main(String[] args){
            Animal a1 = new Dog();
            a1.sound();

            Animal a2 = new Cat();

            a2.sound();
        }

}
