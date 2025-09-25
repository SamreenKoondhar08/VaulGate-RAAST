package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.MWCustDeviceBindConfig;
import com.gmail.moeez.spring.Backend.Models.MWSessionConfig;
import com.gmail.moeez.spring.Backend.Repositories.MWCustDeviceBindConfigRepository;
import com.gmail.moeez.spring.Backend.Repositories.MWSessionConfigRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MWCustDeviceBindConfigImplementation {

    @Autowired
    private MWCustDeviceBindConfigRepository mwCustDeviceBindConfigRepository;

    public MWCustDeviceBindConfigImplementation(MWCustDeviceBindConfigRepository mwCustDeviceBindConfigRepository) {
        this.mwCustDeviceBindConfigRepository = mwCustDeviceBindConfigRepository;
    }

    public List<MWCustDeviceBindConfig> findAllCustDeviceBindConfig() {
        return this.mwCustDeviceBindConfigRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
    }


    public List<MWCustDeviceBindConfig> findAllCustDeviceBindConfig(
            Integer offset,
            Integer limit,
            List<GridSortFields> sortFields,
            String customerType
    ) {
        return this.mwCustDeviceBindConfigRepository.findAllCustDeviceBindConfig(
                customerType,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );
    }

    public Integer countAll(
            String customerType
    ) {
        return this.mwCustDeviceBindConfigRepository.countAllBy(
                customerType
        );
    }

    public MWCustDeviceBindConfig save(MWCustDeviceBindConfig mwCustDeviceBindConfig) {
        return this.mwCustDeviceBindConfigRepository.save(mwCustDeviceBindConfig);
    }
}
