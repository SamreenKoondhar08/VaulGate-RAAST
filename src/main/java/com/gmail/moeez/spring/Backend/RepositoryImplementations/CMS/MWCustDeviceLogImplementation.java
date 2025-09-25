    package com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS;

    import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
    import com.gmail.moeez.spring.Backend.Models.MWCustDeviceBindLog;
    import com.gmail.moeez.spring.Backend.Models.MWCustDeviceLog;
    import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.MWCustomerRepository;
    import com.gmail.moeez.spring.Backend.Repositories.MWCustDeviceBindLogRepository;
    import com.gmail.moeez.spring.Backend.Repositories.MWCustDeviceLogRepository;
    import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
    import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
    import com.gmail.moeez.spring.ui.util.GridSortFields;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.data.domain.PageRequest;
    import org.springframework.data.domain.Pageable;
    import org.springframework.data.domain.Sort;
    import org.springframework.data.repository.query.Param;
    import org.springframework.stereotype.Service;

    import java.time.LocalDate;
    import java.util.List;

    @Service
    public class MWCustDeviceLogImplementation {

        @Autowired
        private MWCustDeviceLogRepository mwCustDeviceLogRepository;

        public List<MWCustDeviceLog> getDeviceLogs(String deviceId,
                                                   Long customerId,
                                                   int page,
                                                   int size) {

            Pageable pageable = PageRequest.of(page, size);

            return mwCustDeviceLogRepository.findAllDeviceLogs(
                    deviceId,
                    customerId,
                    pageable
            );
        }

        public int countDeviceLogs(String deviceId,
                                   Long customerId) {

            return mwCustDeviceLogRepository.countAllDeviceLogs(
                    deviceId,
                    customerId
            );
        }
    }
