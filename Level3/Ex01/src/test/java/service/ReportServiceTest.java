package service;

import interface_strategy.ReportStrategy;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ReportServiceTest {

    @Test
    void shouldGenerateHtmlRepot() {
        ReportService service = new ReportService(ReportStrategy.htmlReport());
        String result = service.generateReport("This is the report text.");
        Assertions.assertEquals("<html><body><h1>Report</h1><p>This is the report text.</p></body></html>", result);
    }

    @Test
    void shouldGenerateJsonRepot() {
        ReportService service = new ReportService(ReportStrategy.jsonReport());
        String result = service.generateReport("This is the report text.");
        Assertions.assertEquals("{\"report\": {\"content\": \"This is the report text.\"}}", result);
    }

    @Test
    void shouldGenerateXmlRepot() {
        ReportService service = new ReportService(ReportStrategy.xmlReport());
        String result = service.generateReport("This is the report text.");
        Assertions.assertEquals("<xml><content>This is the report text.</content></xml>", result);
    }

    @Test
    void shouldGeneratePdfRepot() {
        ReportService service = new ReportService(ReportStrategy.pdfReport());
        String result = service.generateReport("This is the report text.");
        Assertions.assertEquals("[PDF-Header] This is the report text. [PDF-Footer]", result);
    }

    @Test
    void shouldGenerateCsvRepot() {
        ReportService service = new ReportService(ReportStrategy.csvReport());
        String result = service.generateReport("This is the report text.");
        Assertions.assertEquals("Header_Report\n\"This is the report text.\"", result);
    }

    @Test
    void shouldGenerateExcelRepot() {
        ReportService service = new ReportService(ReportStrategy.excelReport());
        String result = service.generateReport("This is the report text.");
        Assertions.assertEquals("Sheet1\nRow1: This is the report text.", result);
    }

    @Test
    void shouldGenerateWordRepot() {
        ReportService service = new ReportService(ReportStrategy.wordReport());
        String result = service.generateReport("This is the report text.");
        Assertions.assertEquals("{MS-WORD-DATA: This is the report text.}", result);
    }

    @Test
    void shouldChangeStrategyAtRuntime() {
        ReportService service = new ReportService(ReportStrategy.xmlReport());
        String xmlResult = service.generateReport("Data");

        Assertions.assertTrue(xmlResult.startsWith("<xml>") && xmlResult.endsWith("</xml>"),
                "It should have an HTML structure with <html> tags");

        service.setStrategy(ReportStrategy.htmlReport());
        String htmlResult = service.generateReport("Data");

        Assertions.assertTrue(htmlResult.startsWith("<html>") && htmlResult.endsWith("</html>"),
                        "It should have an HTML structure with <html> tags");

        Assertions.assertNotEquals(xmlResult, htmlResult);
    }

}
