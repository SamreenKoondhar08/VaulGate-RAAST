package com.gmail.moeez.spring.ui.components.graphs.charts_graphs;

import com.github.appreciated.apexcharts.ApexCharts;
import com.github.appreciated.apexcharts.config.builder.*;
import com.github.appreciated.apexcharts.config.chart.Type;
import com.github.appreciated.apexcharts.config.chart.builder.ZoomBuilder;
import com.github.appreciated.apexcharts.config.fill.builder.GradientBuilder;
import com.github.appreciated.apexcharts.config.grid.builder.RowBuilder;
import com.github.appreciated.apexcharts.config.stroke.Curve;
import com.github.appreciated.apexcharts.config.subtitle.Align;
import com.github.appreciated.apexcharts.helper.Series;
import com.vaadin.flow.component.html.Div;

import java.util.ArrayList;
import java.util.List;

public class LineChart extends Div {
        public LineChart(Series[] series, String[] categories, String title, String widthOfBarChart) {
            List<String> gradientColors = new ArrayList<>();
            gradientColors.add(0,"#f0134d");
            gradientColors.add(0, "#ff6f5e");

            ApexCharts lineChart = new ApexCharts()
                    .withChart(ChartBuilder.get()
                            .withType(Type.line)
                            .withZoom(ZoomBuilder.get()
                                    .withEnabled(false)
                                    .build())
                            .build())

                    .withFill(FillBuilder.get()
                            .withType("gradient")
                            .withGradient(GradientBuilder.get()
                                    .withShade("dark")
                                    .withType("horizontal")
                                    .withShadeIntensity(0.5)

//                                    .withGradientToColors(gradientColors)
//                                    .withGradientToColors("#ABE5A1")
//                                    .withGradientToColors("#f0134d")
//                                    .withGradientToColors(gradientColors)
//                                    .withInverseColors(true)
                                    .withOpacityFrom(1.0)
                                    .withOpacityTo(1.0)
                                    .withStops(0.0, 100.0)
                                    .build())
                            .build())

                    .withStroke(StrokeBuilder.get()
                            .withCurve(Curve.straight)
                            .build())
                    .withTitle(TitleSubtitleBuilder.get()
//                            .withText("Product Trends by Month")
                            .withText(title)
                            .withAlign(Align.left)
                            .build())
                    .withGrid(GridBuilder.get()
                            .withRow(RowBuilder.get()
                                    .withColors("#f3f3f3", "transparent")
                                    .withOpacity(0.5).build()
                            ).build())
                    .withXaxis(XAxisBuilder.get()
                            .withCategories(categories)
                            .build())
                    .withSeries(series);
            add(lineChart);
            setWidth(widthOfBarChart);
        }
    }

