package com.gmail.moeez.spring.ui.components.graphs.charts;

import com.github.appreciated.apexcharts.ApexCharts;
import com.github.appreciated.apexcharts.config.builder.ChartBuilder;
import com.github.appreciated.apexcharts.config.builder.LegendBuilder;
import com.github.appreciated.apexcharts.config.builder.ResponsiveBuilder;
import com.github.appreciated.apexcharts.config.chart.Type;
import com.github.appreciated.apexcharts.config.legend.Position;
import com.github.appreciated.apexcharts.config.responsive.builder.OptionsBuilder;
import com.github.appreciated.apexcharts.helper.Series;
import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Backend.Models.TransactionLogServiceNamePieGraph2;
import com.vaadin.flow.component.html.Div;

import java.util.ArrayList;
import java.util.List;

public class DonutChartTransactionLog2 extends Div {
    List<TransactionLogServiceNamePieGraph2> transactionLogServiceNamePieGraphList = new ArrayList<>();
    List<TransactionLog> transactionLogList = new ArrayList<>();
    Series[] series;

//    Double[] series;
//    String[] labels;

    public DonutChartTransactionLog2() {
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
//                .withLabels(this.labels)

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

    private void makeArrayList (List<TransactionLogServiceNamePieGraph2> transactionLogServiceNamePieGraphs){

//        this.series = new Double[transactionLogServiceNamePieGraphs.size()];
//        this.labels = new String[transactionLogServiceNamePieGraphs.size()];

        for(int initializer = 0; initializer < transactionLogServiceNamePieGraphs.size(); initializer ++){
//            this.labels[initializer] = transactionLogServiceNamePieGraphs.get(initializer).getServiceName();
            this.series[initializer] = new Series( transactionLogServiceNamePieGraphs.get(initializer).getServiceName(),transactionLogServiceNamePieGraphs.get(initializer).getTransactionLog());
        }

    }


    private List<TransactionLogServiceNamePieGraph2> makeTlogServiceNameData(){
        List<TransactionLogServiceNamePieGraph2> transactionLogServiceNamePieGraphs = new ArrayList<>();

        List<TransactionLog> transactionLogs1 = new ArrayList<>();
        TransactionLog transactionLog1 = new TransactionLog();
        transactionLog1.setServiceName("AddMerchantCategory");
        transactionLog1.setId(1L);
        transactionLog1.setAmountTran("1010");

        TransactionLog transactionLog2 = new TransactionLog();
        transactionLog2.setServiceName("AddMerchantCategory");
        transactionLog2.setId(2L);
        transactionLog2.setAmountTran("11010");

        TransactionLog transactionLog3 = new TransactionLog();
        transactionLog3.setServiceName("AddMerchantCategory");
        transactionLog3.setId(3L);
        transactionLog3.setAmountTran("11010");

        transactionLogs1.add(transactionLog1);
        transactionLogs1.add(transactionLog2);
        transactionLogs1.add(transactionLog3);

        ////////////////////////////////////////////////////
        List<TransactionLog> transactionLogs2 = new ArrayList<>();
        TransactionLog transactionLog4 = new TransactionLog();
        transactionLog4.setServiceName("CashWithdrawal");
        transactionLog4.setId(4L);
        transactionLog4.setAmountTran("101120");

        TransactionLog transactionLog5 = new TransactionLog();
        transactionLog5.setServiceName("CashWithdrawal");
        transactionLog5.setId(5L);
        transactionLog5.setAmountTran("1134010");

        TransactionLog transactionLog6 = new TransactionLog();
        transactionLog6.setServiceName("CashWithdrawal");
        transactionLog6.setId(6L);
        transactionLog6.setAmountTran("1156010");

//        transactionLogs2.add(transactionLog4);
//        transactionLogs2.add(transactionLog5);
        transactionLogs2.add(transactionLog6);
        ///////////////////////////////////////////////////

        ////////////////////////////////////////////////////
        List<TransactionLog> transactionLogs3 = new ArrayList<>();
        TransactionLog transactionLog7 = new TransactionLog();
        transactionLog7.setServiceName("DebitCardRequest");
        transactionLog7.setId(1L);
        transactionLog7.setAmountTran("106610");

        TransactionLog transactionLog8 = new TransactionLog();
        transactionLog8.setServiceName("DebitCardRequest");
        transactionLog8.setId(2L);
        transactionLog8.setAmountTran("1111010");

        TransactionLog transactionLog9 = new TransactionLog();
        transactionLog9.setServiceName("DebitCardRequest");
        transactionLog9.setId(3L);
        transactionLog9.setAmountTran("1102210");

        transactionLogs3.add(transactionLog7);
        transactionLogs3.add(transactionLog8);
        transactionLogs3.add(transactionLog9);
        ///////////////////////////////////////////////////


        TransactionLogServiceNamePieGraph2 transactionLogServiceNamePieGraph = new TransactionLogServiceNamePieGraph2("AddMerchantCategory", transactionLogs1);


        TransactionLogServiceNamePieGraph2 transactionLogServiceNamePieGraph2 = new TransactionLogServiceNamePieGraph2("CashWithdrawal", transactionLogs2);


        TransactionLogServiceNamePieGraph2 transactionLogServiceNamePieGraph3 = new TransactionLogServiceNamePieGraph2("DebitCardRequest", transactionLogs3);

        transactionLogServiceNamePieGraphs.add(transactionLogServiceNamePieGraph);
        transactionLogServiceNamePieGraphs.add(transactionLogServiceNamePieGraph2);
        transactionLogServiceNamePieGraphs.add(transactionLogServiceNamePieGraph3);

        return transactionLogServiceNamePieGraphs;
    }

    public List<TransactionLogServiceNamePieGraph2> getTransactionLogServiceNamePieGraph2List() {
        return transactionLogServiceNamePieGraphList;
    }

    public void setTransactionLogServiceNamePieGraph2List(List<TransactionLogServiceNamePieGraph2> transactionLogServiceNamePieGraphList) {
        this.transactionLogServiceNamePieGraphList = transactionLogServiceNamePieGraphList;
    }

}
