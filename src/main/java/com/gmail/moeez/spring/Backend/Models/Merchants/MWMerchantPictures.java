package com.gmail.moeez.spring.Backend.Models.Merchants;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;

/**
 * Created by Raza on 10/04/2019.
 */

@Entity
@Table(name = "MW_MERCHANT_PICTURES")
public class MWMerchantPictures implements IEntity<Long> {

    @Id
    @GeneratedValue(generator="MW_MERC_PICS_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "MW_MERC_PICS_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "MW_MERC_PICS_ID_SEQ")
            })
    private Long id;

    @Column(name = "CUSTOMERPICTURE")
    private String customerpicture;

    @Column(name = "ID_PIC_FRONT")
    private String cnicpicturefront;

    @Column(name = "ID_PIC_BACK")
    private String cnicpictureback;


    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerpicture() {
        return customerpicture;
    }

    public void setCustomerpicture(String customerpicture) {
        this.customerpicture = customerpicture;
    }

    public String getCnicpicturefront() {
        return cnicpicturefront;
    }

    public void setCnicpicturefront(String cnicpicturefront) {
        this.cnicpicturefront = cnicpicturefront;
    }

    public String getCnicpictureback() {
        return cnicpictureback;
    }

    public void setCnicpictureback(String cnicpictureback) {
        this.cnicpictureback = cnicpictureback;
    }

}
