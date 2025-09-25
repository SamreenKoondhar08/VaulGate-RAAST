package com.gmail.moeez.spring.Backend.Models.User;

//import ir.fanap.nanoswitch.calendar.DateTime;
//import ir.fanap.nanoswitch.calendar.DayDate;
//import ir.fanap.nanoswitch.contact.Contact;
//import ir.fanap.nanoswitch.entity.impl.Branch;
//import ir.fanap.nanoswitch.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

@Entity
@DynamicUpdate
@Table(name = "u_user_roles")
public class UserRoles {        //implements IEntity<Integer>

    @Id
    @GeneratedValue(generator="U_USER_ROLES_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "U_USER_ROLES_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "U_USER_ROLES_SEQ")
            })
    private Integer id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ROLES_ID", referencedColumnName = "ID")
    private Role roles;
//
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "U_USER_ID", referencedColumnName = "ID")
    private User user;
//
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CREATORUSER_ROLES_ID", referencedColumnName = "ID")
    private User creatorUser;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Role getRoles() {
        return roles;
    }

    public void setRoles(Role roles) {
        this.roles = roles;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public User getCreatorUser() {
        return creatorUser;
    }

    public void setCreatorUser(User creatorUser) {
        this.creatorUser = creatorUser;
    }

    @Override
    public String toString() {
        return "UserRoles{" +
                "id=" + id +
                '}';
    }
}
