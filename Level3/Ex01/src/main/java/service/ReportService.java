package service;

import interface_strategy.ReportStrategy;

public class ReportService {
    private ReportStrategy strategy;


    public ReportService(ReportStrategy strategy){
        this.strategy = strategy;
    }

    public void setStrategy(ReportStrategy strategy) {
        this.strategy = strategy;
    }

    public String generateReport(String report) {
        if (this.strategy == null) {
            throw new IllegalStateException("You must choose a strategy");
        }
        return  this.strategy.generateReport(report);
    }
}
