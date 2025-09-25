package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Repositories.RepSchedulerDefinitionRepository;
import com.gmail.moeez.spring.Backend.Models.RepSchedulerDefinition;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RepSchedulerDefinitionImplementation {

    @Autowired
    public RepSchedulerDefinitionRepository repSchedulerDefinitionRepository;

    public RepSchedulerDefinitionImplementation(RepSchedulerDefinitionRepository repSchedulerDefinitionRepository) {
        this.repSchedulerDefinitionRepository = repSchedulerDefinitionRepository;
    }

    public List<RepSchedulerDefinition> listReportToBeGenerated(String time, String date){
        return this.repSchedulerDefinitionRepository.listReportToBeGenerated(time, date);
    };

    public List<RepSchedulerDefinition> findByNameEndsWith(String chars){
        return this.repSchedulerDefinitionRepository.findByNameEndsWith(chars);
    };

    public RepSchedulerDefinition findByUserReportID( String userReportID){
        return this.repSchedulerDefinitionRepository.findByUserReportID(userReportID);
    };

    public List<RepSchedulerDefinition> findByUserReportNameStartsWithIgnoreCase(String lastName){
        return this.repSchedulerDefinitionRepository.findByUserReportNameStartsWithIgnoreCase(lastName);
    };

    public RepSchedulerDefinition save(RepSchedulerDefinition repSchedulerDefinition){
        return this.repSchedulerDefinitionRepository.save(repSchedulerDefinition);
    }


}
