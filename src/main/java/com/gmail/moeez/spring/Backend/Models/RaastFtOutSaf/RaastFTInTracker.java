package com.gmail.moeez.spring.Backend.Models.RaastFtOutSaf;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.util.Date;
/**
 * Created by Samreen Koondhar on 2025/10/1.
 */
@Entity
@DynamicUpdate
@Table(name = "RAAST_FT_IN_TRACKER")
public class RaastFTInTracker extends BaseEntity<Long> {

    @Id
    @GeneratedValue(generator="RAAST_FT_IN_TRACKER_SEQ-gen")
    @GenericGenerator(name = "RAAST_FT_IN_TRACKER_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @Parameter(name = "optimizer", value = "pooled"),
                    @Parameter(name = "increment_size", value = "1"),
                    @Parameter(name = "sequence_name", value = "RAAST_FT_IN_TRACKER_SEQ")
            })
    private Long id;

    @Column(name = "SERVICENAME", length = 50)
    private String serviceName;


    @Column(name = "ORIG_DATA_ELEMENT", length = 1000)
//    @Type(type = "string")
    private String origDataElement;

    @Column(name = "LOG_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date logDate = new Date();

    public RaastFTInTracker() {
    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }


    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getOrigDataElement() {
        return origDataElement;
    }

    public void setOrigDataElement(String origDataElement) {
        this.origDataElement = origDataElement;
    }

    public Date getLogDate() {
        return logDate;
    }

    public void setLogDate(Date logDate) {
        this.logDate = logDate;
    }
}