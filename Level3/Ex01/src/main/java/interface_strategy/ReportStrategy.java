package interface_strategy;

public interface ReportStrategy {
    String generateReport(String report);

    static ReportStrategy htmlReport() {
        return report -> String.format("<html><body><h1>Report</h1><p>%s</p></body></html>", report);
    }

    static ReportStrategy jsonReport() {
        return report -> String.format("{\"report\": {\"content\": \"%s\"}}", report);
    }

    static ReportStrategy xmlReport() {
        return report -> String.format("<xml><content>%s</content></xml>", report);
    }

    static ReportStrategy pdfReport() {
        return report -> String.format("[PDF-Header] %s [PDF-Footer]", report);
    }

    static ReportStrategy csvReport() {
        return report -> String.format("Header_Report\n\"%s\"", report);
    }

    static ReportStrategy excelReport() {
        return report -> String.format("Sheet1\nRow1: %s", report);
    }

    static ReportStrategy wordReport() {
        return report -> String.format("{MS-WORD-DATA: %s}", report);
    }

}
