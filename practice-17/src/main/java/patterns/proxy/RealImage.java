package patterns.proxy;

class RealImage implements ImageLoader {
    private final String fileName;

    RealImage(String fileName) {
        this.fileName = fileName;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println("Завантаження " + fileName + " з диску (ресурсомістно)");
    }

    public void display() {
        System.out.println("Відображення " + fileName);
    }
}
