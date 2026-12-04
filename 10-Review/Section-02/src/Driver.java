abstract class Pet {
    public abstract void eatFood(String foodItem);
    public abstract void doTrick(String trickName);
    public String toString(){
        return "This is a pet!";
    }
}


class MovingTruck <T, E extends Comparable<E>> {

}

/**
 *  Trainable
 */
interface Trainable {
    public void train();
}

class Dog extends Pet implements Trainable {

    @Override
    public void eatFood(String foodItem) {
        System.out.println("Eats food");
    }

    @Override
    public void doTrick(String trickName) {
        System.out.println("Does trick");
    }

    @Override
    public void train() {
        System.out.println("Dog was trained");
    }

}

interface Foo {
    public int bar(int boo);
}

public class Driver {
    public static void main(String[] args) {

        // declared type doesnt need to have all its impls defined
        // runtime (actual) type does need all its impls defined
        String s = new String();

        Pet p = new Pet() {

            @Override
            public void eatFood(String foodItem) {
                System.out.println("Eats food (via anonymous inner class)");
            }

            @Override
            public void doTrick(String trickName) {
                System.out.println("Does trick (via anonymous inner class)");
            }
            
        };

        p.doTrick("backflip");

        Trainable cat = new Trainable() {

            @Override
            public void train() {
                System.out.println("The cat was trainned");
            }
            
        };

        goToSchool(cat);

        Trainable fish = () -> {
            System.out.println("Fish was trained");
        };

        goToSchool(fish);

        Foo f = (i) -> {
            return i + 1;
        };

        System.out.println(f.bar(5));



        // MovingTruck mt = new MovingTruck();
    }

    public static void goToSchool(Trainable t){
        System.out.println("Has gone to school");
        t.train();
    }
}