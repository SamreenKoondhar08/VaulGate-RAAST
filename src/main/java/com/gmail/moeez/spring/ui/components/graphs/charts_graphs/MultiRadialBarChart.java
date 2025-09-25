package com.gmail.moeez.spring.ui.components.graphs.charts_graphs;

import com.github.appreciated.apexcharts.ApexCharts;
import com.github.appreciated.apexcharts.config.builder.ChartBuilder;
import com.github.appreciated.apexcharts.config.chart.Type;
import com.github.appreciated.apexcharts.helper.Series;
import com.vaadin.flow.component.html.Div;

public class MultiRadialBarChart extends Div {

        public MultiRadialBarChart(Double[] series, String[] labels, String widthOfBarChart) {
            ApexCharts multiRadialBarChart = new ApexCharts()
                    .withChart(ChartBuilder.get()
                            .withType(Type.radialBar)
                            .build())

                    .withSeries(series[0], series[1], series[2], series[3], series[4])
                    .withLabels(labels);
            add(multiRadialBarChart);
            setWidth(widthOfBarChart);
        }

}
