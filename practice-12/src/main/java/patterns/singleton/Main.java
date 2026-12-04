package patterns.singleton;

class Main {
    public static void main(String[] args) {
        ReportService service = new ReportService(AppConfig.INSTANCE); // єдине місце що знає про сінглтон
        System.out.println(service.header());
    }
}
