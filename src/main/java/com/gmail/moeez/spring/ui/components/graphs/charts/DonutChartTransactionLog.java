package com.gmail.moeez.spring.ui.components.graphs.charts;

import com.github.appreciated.apexcharts.ApexCharts;
import com.github.appreciated.apexcharts.config.builder.ChartBuilder;
import com.github.appreciated.apexcharts.config.builder.LegendBuilder;
import com.github.appreciated.apexcharts.config.builder.ResponsiveBuilder;
import com.github.appreciated.apexcharts.config.chart.Type;
import com.github.appreciated.apexcharts.config.legend.Position;
import com.github.appreciated.apexcharts.config.responsive.builder.OptionsBuilder;
import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Backend.Models.TransactionLogServiceNamePieGraph;
import com.vaadin.flow.component.html.Div;

import java.util.ArrayList;
import java.util.List;

public class DonutChartTransactionLog extends Div {
    List<TransactionLogServiceNamePieGraph> transactionLogServiceNamePieGraphList = new ArrayList<>();
    List<TransactionLog> transactionLogList = new ArrayList<>();
//    Series[] series;

    Double[] series;
    String[] labels;

    public DonutChartTransactionLog() {
//        transactionLogList = makeTlogData();
//        makeSeriesList();

//        transactionLogList = makeTlogServiceNameData();

        transactionLogServiceNamePieGraphList = makeTlogServiceNameData();
        makeArrayList(transactionLogServiceNamePieGraphList);
        ApexCharts donutChart = new ApexCharts()

                .withChart(ChartBuilder.get().withType(Type.donut).build())
                .withLegend(LegendBuilder.get()
                        .withPosition(Position.right)
                        .build())
//                .withSeries(44.0, 55.0, 41.0, 17.0, 15.0)
                .withLabels(this.labels)

                .withSeries(this.series)
                .withResponsive(ResponsiveBuilder.get()
                        .withBreakpoint(480.0)
                        .withOptions(OptionsBuilder.get()
                                .withLegend(LegendBuilder.get()
                                        .withPosition(Position.bottom)
                                        .build())
                                .build())
                        .build());
        add(donutChart);
        setWidth("100%");
    }

    private void makeArrayList (List<TransactionLogServiceNamePieGraph> transactionLogServiceNamePieGraphs){

        this.series = new Double[transactionLogServiceNamePieGraphs.size()];
        this.labels = new String[transactionLogServiceNamePieGraphs.size()];

        for(int initializer = 0; initializer < transactionLogServiceNamePieGraphs.size(); initializer ++){
            this.labels[initializer] = transactionLogServiceNamePieGraphs.get(initializer).getServiceName();
            this.series[initializer] = transactionLogServiceNamePieGraphs.get(initializer).getTxnAmount();
        }

    }


    private List<TransactionLogServiceNamePieGraph> makeTlogServiceNameData(){
        List<TransactionLogServiceNamePieGraph> transactionLogServiceNamePieGraphs = new ArrayList<>();

        TransactionLogServiceNamePieGraph transactionLogServiceNamePieGraph = new TransactionLogServiceNamePieGraph("AddMerchantCategory", 45.00);
        TransactionLogServiceNamePieGraph transactionLogServiceNamePieGraph2 = new TransactionLogServiceNamePieGraph("CashWithdrawal", 87.00);
        TransactionLogServiceNamePieGraph transactionLogServiceNamePieGraph3 = new TransactionLogServiceNamePieGraph("DebitCardRequest", 94.99);

        transactionLogServiceNamePieGraphs.add(transactionLogServiceNamePieGraph);
        transactionLogServiceNamePieGraphs.add(transactionLogServiceNamePieGraph2);
        transactionLogServiceNamePieGraphs.add(transactionLogServiceNamePieGraph3);

        return transactionLogServiceNamePieGraphs;
    }

//    private void makeSeriesList (){
//        for(int initializer = 0; initializer < this.transactionLogList.size(); initializer++){
//            series[initializer] = new Series(
//                    this.transactionLogList.get(initializer).getServiceName()
//                    , this.transactionLogList.get(initializer).getServiceName());
//        }
//    }

    public List<TransactionLogServiceNamePieGraph> getTransactionLogServiceNamePieGraphList() {
        return transactionLogServiceNamePieGraphList;
    }

    public void setTransactionLogServiceNamePieGraphList(List<TransactionLogServiceNamePieGraph> transactionLogServiceNamePieGraphList) {
        this.transactionLogServiceNamePieGraphList = transactionLogServiceNamePieGraphList;
    }


//    private List<TransactionLog> makeTlogData(){
//        List<TransactionLog> transactionLogList = new ArrayList<>();
//        String[] serviceName = {"AddMerchantCategory", "MerchantRetailTransaction", "CashWithdrawal", "DebitCardRequest"};
//
//        for(int outerLoop = 15 ; outerLoop < 20; outerLoop ++) {
//            for (int initializer = 0; initializer < 4; initializer++) {
//                TransactionLog transactionLog = new TransactionLog();
//                transactionLog.setServiceName(serviceName[initializer]);
//                transactionLogList.add(transactionLog);
//            }
//        }
//
//        return transactionLogList;
//    }

//    public List<TransactionLog> getTransactionLogList() {
//        return transactionLogList;
//    }
//
//    public void setTransactionLogList(List<TransactionLog> transactionLogList) {
//        this.transactionLogList = transactionLogList;
//    }
}
