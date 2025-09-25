package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.MWSessionConfig;
import com.gmail.moeez.spring.Backend.Repositories.MWSessionConfigRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SessionConfigImplementation {

    @Autowired
    private MWSessionConfigRepository mwSessionConfigRepository;

    public SessionConfigImplementation(MWSessionConfigRepository mwSessionConfigRepository) {
        this.mwSessionConfigRepository = mwSessionConfigRepository;
    }

    public List<MWSessionConfig> findAllSessionConfig() {
        return this.mwSessionConfigRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
    }

    public List<MWSessionConfig> findAllSessionConfig(
            Integer offset,
            Integer limit,
            List<GridSortFields> sortFields,
            String customerType,
            String deviceBinding
    ) {
        return this.mwSessionConfigRepository.findAllSessionConfig(
                customerType,
                deviceBinding,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );
    }

    public Integer countAll(
            String customerType,
            String deviceBinding
    ) {
        return this.mwSessionConfigRepository.countAllBy(
                customerType,
                deviceBinding
        );
    }

    public MWSessionConfig save(MWSessionConfig sessionConfig) {
        return this.mwSessionConfigRepository.save(sessionConfig);
    }
}
