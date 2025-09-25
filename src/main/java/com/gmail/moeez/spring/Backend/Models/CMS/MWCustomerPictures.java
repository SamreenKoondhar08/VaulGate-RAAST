package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;


@Entity
@DynamicUpdate
@Table(name = "mw_cust_pictures")
public class MWCustomerPictures extends BaseEntity<Long> { //Raza This Class should be ReadOnly, Not removing public Setter as this class is also used by UI

    @Id
    @GeneratedValue(generator="CMS_CUSTOMER_PICTURES_SEQ-gen")
    @GenericGenerator(name = "CMS_CUSTOMER_PICTURES_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_CUSTOMER_PICTURES_SEQ")
            })
    private Long id;

    @Column(name = "ID_PIC_FRONT")
    private String cnicPictureFront;

    @Column(name = "ID_PIC_BACK")
    private String cnicPictureBack;

    @Column(name = "CUSTOMERPICTURE")
    private String customerPicture;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getCnicPictureFront() {
        return cnicPictureFront;
    }

    public void setCnicPictureFront(String cnicPictureFront) {
        this.cnicPictureFront = cnicPictureFront;
    }

    public String getCnicPictureBack() {
        return cnicPictureBack;
    }

    public void setCnicPictureBack(String cnicPictureBack) {
        this.cnicPictureBack = cnicPictureBack;
    }

    public String getCustomerPicture() {
        return customerPicture;
    }

    public void setCustomerPicture(String customerPicture) {
        this.customerPicture = customerPicture;
    }
}
