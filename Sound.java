interface Animal{
    void voice();
}
class Dog implements Animal{
    public void voice(){
        System.out.println("Dog Barks");

    }
}
public class Sound{
public static void main(String[]args){
            Dog d = new Dog();
            d.voice();

        }
    }