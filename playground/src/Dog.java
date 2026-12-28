

class Dog {
    int size;

    // constructor
    Dog(int s) {
        size = s;
    }

    void grow () {
        size += 1;
    }

    void makeNoise() {
        if (size < 10) {
            IO.println("yip");
        } else if (size < 30) {
            IO.println("bark");
        } else {
            IO.println("aroooooooo!");
        }
    }

    Dog maxDog(Dog otherDog) {
        if (otherDog.size > size) {
            return otherDog;
        }
        return this;
    }

    static Dog maxDog(Dog firstDog, Dog secondDog) {
        if (firstDog.size >= secondDog.size) {
            return firstDog;
        }
        return secondDog;
    }

    /*
    static void main() {
            Dog maya = new Dog(29);
            maya.makeNoise();
            maya.grow();
            maya.makeNoise();

    }
    */

}
