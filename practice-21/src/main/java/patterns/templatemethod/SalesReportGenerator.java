package patterns.templatemethod;

class SalesReportGenerator extends ReportGenerator {
    @Override
    protected void loadData() {
        emit("Завантаження даних продажі");
    }

    @Override
    protected String reportName() {
        return "продажі";
    }
}
