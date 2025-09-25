package com.gmail.moeez.spring.Backend.Models.graphModels;

public class TimePeriod {

    private TimePeriodValues timePeriodValues;

    public TimePeriod() {
    }

    public enum TimePeriodValues {
        TODAY("TODAY", "HomePage.Today", "Reporting of today.")
        , YESTERDAY("YESTERDAY", "HomePage.Yesterday", "Reporting of  yesterday.")
        , LAST7DAYS("LAST7DAYS", "HomePage.Last7Days", "Reporting of last 7 days.")
        , LAST30DAYS("LAST30DAYS", "HomePage.Last30Days", "Reporting of last 30 days.")
        , THISYEAR("THISYEAR", "HomePage.ThisYear", "Reporting of this year."),
        ;

        private String key;
        private String name;
        private String desc;

        TimePeriodValues(String key, String name, String desc) {
            this.key = key;
            this.name = name;
            this.desc = desc;
        }

        TimePeriodValues(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
        public String getDesc() {
            return desc;
        }

        public String getKey() {
            return key;
        }
    }

    public TimePeriodValues getTimePeriodValues() {
        return timePeriodValues;
    }

    public void setTimePeriodValues(TimePeriodValues timePeriodValues) {
        this.timePeriodValues = timePeriodValues;
    }
}
