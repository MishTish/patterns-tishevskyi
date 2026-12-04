package patterns.proxy;

class ImageProxy implements ImageLoader {
    private final java.util.function.Supplier<ImageLoader> factory;
    private ImageLoader real; // створюється за вимогою

    ImageProxy(String fileName) {
        this(() -> new RealImage(fileName));
    }

    ImageProxy(java.util.function.Supplier<ImageLoader> factory) { // seam for tests
        this.factory = factory;
    }

    public void display() {
        if (real == null) {
            real = factory.get(); // ресурсомістке створення відбувається один раз, під час першого використання
        }
        real.display();
    }
}
