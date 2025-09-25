package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.MWCustDeviceLog;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.DeviceBindLogImplementation;
import com.vaadin.flow.data.provider.DataProvider;

import java.util.List;

public class MWDeviceDataProvider {
    private DeviceBindLogImplementation deviceBindLogImplementation;

    public MWDeviceDataProvider(DeviceBindLogImplementation deviceBindLogImplementation) {
        this.deviceBindLogImplementation = deviceBindLogImplementation;
    }

    public DataProvider<MWCustDeviceLog, String> getDataProvider() {
        return DataProvider.fromFilteringCallbacks(
                query -> {
                    String filter = query.getFilter().orElse("");
                    List<MWCustDeviceLog> devices = deviceBindLogImplementation.findAllDevices();

                    // Apply text filter if provided
                    return devices.stream()
                            .filter(device -> filter.isEmpty() ||
                                    (device.getDeviceModel() != null &&
                                            device.getDeviceModel().toLowerCase().contains(filter.toLowerCase())))
                            .skip(query.getOffset())
                            .limit(query.getLimit());
                },
                query -> {
                    String filter = query.getFilter().orElse("");
                    List<MWCustDeviceLog> devices = deviceBindLogImplementation.findAllDevices();

                    return (int) devices.stream()
                            .filter(device -> filter.isEmpty() ||
                                    (device.getDeviceModel() != null &&
                                            device.getDeviceModel().toLowerCase().contains(filter.toLowerCase())))
                            .count();
                }
        );
    }
}