package com.gmail.moeez.spring.ui.components.graphs.charts_graphs;


import com.github.appreciated.apexcharts.ApexCharts;
import com.github.appreciated.apexcharts.config.builder.ChartBuilder;
import com.github.appreciated.apexcharts.config.builder.LegendBuilder;
import com.github.appreciated.apexcharts.config.builder.ResponsiveBuilder;
import com.github.appreciated.apexcharts.config.builder.StrokeBuilder;
import com.github.appreciated.apexcharts.config.chart.Type;
import com.github.appreciated.apexcharts.config.legend.Position;
import com.github.appreciated.apexcharts.config.responsive.builder.OptionsBuilder;
import com.github.appreciated.apexcharts.helper.Series;
import com.vaadin.flow.component.html.Div;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PieChart extends Div {

//    public PieChart(List<Double> series, String[] labels, String widthOfBarChart) {
//
//        ApexCharts pieChart = new ApexCharts()
//                .withChart(ChartBuilder.get().withType(Type.pie).build())
//
//                .withSeries()
//                .withStroke(StrokeBuilder.get()
//                        .withShow(true)
//                        .withWidth(2.0)
//                        .withColors("#f3f3f3", "transparent")
//                        .build())
//
//                .withLabels(labels)
//                .withLegend(LegendBuilder.get()
//                        .withPosition(Position.right)
//                        .build())
//
//                .withSeries(series)
////                    .withSeries(411112224.0, 52221111125.0, 1211112223.0, 2211112243.0, 2211112222.0)
//
//                .withResponsive(ResponsiveBuilder.get()
//                        .withBreakpoint(480.0)
//                        .withOptions(OptionsBuilder.get()
//                                .withLegend(LegendBuilder.get()
//                                        .withPosition(Position.bottom)
//                                        .build())
//                                .build())
//                        .build());
//        add(pieChart);
//        setWidth(widthOfBarChart);
//    }


        public PieChart(Double[] series, String[] labels, String widthOfBarChart) {
//            Series series1 = new Series();
//            series1.setData(series);
            ApexCharts pieChart = new ApexCharts()
                    .withChart(ChartBuilder.get().withType(Type.pie).build())

                    .withStroke(StrokeBuilder.get()
                            .withShow(true)
                            .withWidth(2.0)
                            .withColors("#f3f3f3", "transparent")
                            .build())

                    .withLabels(labels)
                    .withLegend(LegendBuilder.get()
                            .withPosition(Position.right)
                            .build())

                    .withSeries(series[0], series[1], series[2], series[3], series[4])
//                    .withSeries(411112224.0, 52221111125.0, 1211112223.0, 2211112243.0, 2211112222.0)

                    .withResponsive(ResponsiveBuilder.get()
                            .withBreakpoint(480.0)
                            .withOptions(OptionsBuilder.get()
                                    .withLegend(LegendBuilder.get()
                                            .withPosition(Position.bottom)
                                            .build())
                                    .build())
                            .build());
            add(pieChart);
            setWidth(widthOfBarChart);
        }

    public PieChart(Series[] series, String[] labels, String widthOfBarChart) {

        ApexCharts pieChart = new ApexCharts()
                .withChart(ChartBuilder.get().withType(Type.pie).build())

                .withStroke(StrokeBuilder.get()
                        .withShow(true)
                        .withWidth(2.0)
                        .withColors("#f3f3f3", "transparent")
                        .build())

//                .withLabels(labels)
                .withLegend(LegendBuilder.get()
                        .withPosition(Position.right)
                        .build())

                .withSeries(series)
//                .withSeries(411112224.0, 52221111125.0, 1211112223.0, 2211112243.0, 2211112222.0)

                .withResponsive(ResponsiveBuilder.get()
                        .withBreakpoint(480.0)
                        .withOptions(OptionsBuilder.get()
                                .withLegend(LegendBuilder.get()
                                        .withPosition(Position.bottom)
                                        .build())
                                .build())
                        .build());
        add(pieChart);
        setWidth(widthOfBarChart);
    }
}
