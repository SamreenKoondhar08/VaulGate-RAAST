package com.gmail.moeez.spring.ui.views.ChannelConfiguration;

import com.vaadin.flow.data.binder.Binder;

/**
 * Created by Dawood on 3/2/2020.
 */
public class ChannelConfigurationFilter {

    //private String channelNameFilter = null;
    private String channelIpFilter = null;
    private String channelPortFilter = null;

    public Binder<ChannelConfigurationFilter> binder = null;

    public ChannelConfigurationFilter() {
        this.binder = new Binder<>();
    }

//    public String getChannelNameFilter() {
//        return channelNameFilter;
//    }
//
//    public void setChannelNameFilter(String channelNameFilter) {
//        this.channelNameFilter = channelNameFilter;
//    }


    public String getChannelIpFilter() {
        return channelIpFilter;
    }

    public void setChannelIpFilter(String channelIpFilter) {
        this.channelIpFilter = channelIpFilter;
    }

    public String getChannelportFilter() { return channelPortFilter; }

    public void setChannelportFilter(String channelPortFilter) { this.channelPortFilter = channelPortFilter; }

    public Binder<ChannelConfigurationFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<ChannelConfigurationFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "ChannelConfigurationFilter{" +
                //"channelName=" + channelNameFilter +
                ",channelIpFilter=" + channelIpFilter +
                ",channelPortFilter=" +channelPortFilter+
                '}';
    }

}
