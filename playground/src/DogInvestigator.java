class DogInvestigator {
    void main() {
        Dog lildog = new Dog(5);
        Dog clifford = new Dog(100 );
        clifford.makeNoise();

       // Dog bigger = lildog.maxDog(new Dog(1000));
       // bigger.makeNoise();
        Dog bigger = Dog.maxDog(lildog, clifford);
        bigger.makeNoise();
    }
}
