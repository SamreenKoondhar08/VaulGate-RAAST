package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;

/**
 * Created by HP on 5/10/2017.
 */
@Entity
@Table(name = "CMS_TRACKFORMAT")
//@PrimaryKeyJoinColumn(name = "CARDTRACKFORMAT_ID")
public class CMSTrackFormat implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_TRACKFORMAT_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_TRACKFORMAT_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_TRACKFORMAT_ID_SEQ")
            })
    @Column(name="CARDTRACKFORMAT_ID")
    private Long id;

//    @OneToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "CARDTRACKDETAIL_ID", insertable = true, updatable = true)
//    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
//    @ForeignKey(name="CMS_TRACKFORMAT_CMS_TRACK_FK1")
//    private CMSTrackFormatDetail CARDTRACKDETAIL_ID;

    @Column(unique = true, name="FORMAT_NAME")
    private String formatName;

    @Column(name="FORMAT_DESCRIPTION")
    private String formatDescription;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "TRACKFORMAT1_ID", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    @ForeignKey(name="CMS_TRACKFORMAT_CMS_TRACK_FK1")
    private CMSTrack1Format trackFormat1;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "TRACKFORMAT2_ID", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    @ForeignKey(name="CMS_TRACKFORMAT_CMS_TRACK_FK2")
    private CMSTrack2Format trackFormat2;


    public CMSTrackFormat()
    {}

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long cardTrackFormatID) {
        this.id = cardTrackFormatID;
    }

//    public CMSTrackFormatDetail getTrackFormatDetail()
//    {
//        return this.CARDTRACKDETAIL_ID;
//    }
//
//    public void setTrackFormatDetail(CMSTrackFormatDetail cardTrackFormatDetail)
//    {
//        this.CARDTRACKDETAIL_ID = cardTrackFormatDetail;
//    }

    public String getCardFormatName()
    {
        return this.formatName;
    }

    public void setCardFormatName(String cardFormatName)
    {
        this.formatName = cardFormatName;
    }

    public String getCardFormatDescription()
    {
        return this.formatDescription;
    }

    public void setCardFormatDescription(String cardFormatDescription)
    {
        this.formatDescription = cardFormatDescription;
    }

    public CMSTrack1Format getTrackFormat1() {
        return trackFormat1;
    }

    public void setTrackFormat1(CMSTrack1Format trackFormat1) {
        this.trackFormat1 = trackFormat1;
    }

    public CMSTrack2Format getTrackFormat2() {
        return trackFormat2;
    }

    public void setTrackFormat2(CMSTrack2Format trackFormat2) {
        this.trackFormat2 = trackFormat2;
    }

    @Override
    public String toString() {
        return formatName;
    }
}
