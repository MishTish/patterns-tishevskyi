package patterns.templatemethod;

class InventoryReportGenerator extends ReportGenerator {
    @Override
    protected void loadData() {
        emit("Завантаження даних інвентар");
    }

    @Override
    protected String reportName() {
        return "інвентар";
    }
}
