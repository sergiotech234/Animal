public class Main {
    public static void main(String[] args) {
// Polimorfismo: array de tipo Animal con objetos de distintas subclases
        Animal[] animales = {
                new perro(),
                new Gato(),
                new AnimalGenerico()
        };
// Se invoca el método sobrescrito correspondiente a cada objeto
        for (Animal a : animales) {
            a.hacerSonido();
        }
    }
}