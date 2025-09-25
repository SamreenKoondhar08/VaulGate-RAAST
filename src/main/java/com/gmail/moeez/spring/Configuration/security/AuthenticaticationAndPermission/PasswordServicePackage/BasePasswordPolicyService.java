package com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.PasswordServicePackage;

import com.gmail.moeez.spring.Backend.RepositoryImplementations.PasswordHistoryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserPwdPolicyImplementation;
import com.gmail.moeez.spring.Backend.Models.User.PasswordHistory;
import com.gmail.moeez.spring.Backend.Models.User.UserPwdPolicy;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.PasswordService;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;


/**
 * Created by HP on 9/19/2019.
 */

@Service
public class BasePasswordPolicyService {

    @Autowired
    private PasswordHistoryImplementation passwordHistoryImplementation;

    @Autowired
    private UserPwdPolicyImplementation userPwdPolicyImplementation;



//    public BasePasswordPolicyService() {
//    }

    public BasePasswordPolicyService(PasswordHistoryImplementation passwordHistoryImplementation,
                                     UserPwdPolicyImplementation userPwdPolicyImplementation) {
        this.passwordHistoryImplementation = passwordHistoryImplementation;
        this.userPwdPolicyImplementation = userPwdPolicyImplementation;
    }


    public List<UserPwdPolicy> findByType(String policyType) {
        return this.userPwdPolicyImplementation.findByType(policyType);
    }

    public UserPwdPolicy findByCode(String policyCode) {
        return this.userPwdPolicyImplementation.findByCode(policyCode);
    }

//    public  List<UserPwdPolicy> quickFind(String policyType) {
////        Query query = session.createQuery("from UserPwdPolicy ent where ent.policyType=:policyType");
//    }

    public Boolean isOldPassword(String userId, String password) {
//        Query query = session.createQuery("from PasswordHistory ent where ent.userId=:userId");
        List<PasswordHistory> history  = this.passwordHistoryImplementation.findByUserId(userId);

        Boolean err = false;
        try {
            for (PasswordHistory hist : history) {
                if(hist.getOldPwd().equals(PasswordService.encrypt(password, hist.getSalt()))) {
                    err = true;
                    break;
                }
            }
        }catch (Exception e) {

        }
        return err;
    }

    public Boolean isPasswordExpired(String date){
        Boolean err = false;
        Long exp  = Long.parseLong(findByCode("P_CHANGE").getValue());
        if(getDiffDayy(date) >= exp)
            err = true;
        return err;
    }

    public static long getDiffDayy(String date){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        LocalDate today = LocalDate.now();
        LocalDate yesterday = LocalDate.parse(date, formatter);
        return Duration.between(yesterday.atStartOfDay(), today.atStartOfDay()).toDays();
    }

    public List<PasswordHistory> list(PasswordHistoryCriteria cri, int first, int count, String sortProp, boolean isAscending) {
//            applyPasswordHistoryCriteria(builder, cri);
        return this.passwordHistoryImplementation.findByCriteria(cri.userId, cri.modifiedByUser, cri.pwdChangeDateFrom, cri.pwdChangeDateTo);
    }

    public  List<UserPwdPolicy> list(PasswordPolicyCriteria cri, int first, int count, String sortProp, boolean isAscending) {
//        Session session = getCurrentSession();
//
//        HQLBuilder builder = new HQLBuilder(session, "select ent", " from UserPwdPolicy ent");
//        if (cri != null)
//            applyPasswordPolicyCriteria(builder, cri);
//        if (sortProp != null)
//            builder.addOrder(sortProp, isAscending);
//        Query query = builder.createQuery();
//
//        if ((cri.creationDateFrom != null && !cri.creationDateFrom.equals("0")) && (cri.creationDateTo != null && !cri.creationDateTo.equals("0"))) {
//            query.setParameter("creationDateFrom", cri.creationDateFrom);
//            query.setParameter("creationDateTo", cri.creationDateTo);
//        }
//
//        query.setFirstResult(first).setMaxResults(count);
//        return query.list();

        return this.userPwdPolicyImplementation.findByCriteria(cri.policyName, cri.policyType, cri.isApplicable, cri.creationDateFrom, cri.creationDateTo);
    }

//    public static HQLBuilder hqlBuilder(PasswordHistoryCriteria criteria) {
//        HQLBuilder builder = new HQLBuilder();
//        if (criteria != null)
//            applyPasswordHistoryCriteria(builder, criteria);
//        return builder;
//    }
//
//    public static HQLBuilder hqlBuilder(PasswordPolicyCriteria criteria) {
//        HQLBuilder builder = new HQLBuilder();
//        if (criteria != null)
//            applyPasswordPolicyCriteria(builder, criteria);
//        return builder;
//    }

    public Long count(PasswordHistoryCriteria cri, String sortProp, boolean isAscending) {
//        Session session = HibernateUtil.getCurrentSession();
//        HQLBuilder builder = new HQLBuilder(session, PasswordHistory.class, "select count(*)");
//        if (cri != null)
//            applyPasswordHistoryCriteria(builder, cri);
//        if (sortProp != null)
//            builder.addOrder(sortProp, isAscending);
//        Query query = builder.createQuery();
//
//        if ((cri.pwdChangeDateFrom != null && !cri.pwdChangeDateFrom.equals("0")) && (cri.pwdChangeDateTo != null && !cri.pwdChangeDateTo.equals("0"))) {
//            query.setParameter("pwdChangeDateFrom", cri.pwdChangeDateFrom);
//            query.setParameter("pwdChangeDateTo", cri.pwdChangeDateTo);
//        }
//
//        return (Long) query.uniqueResult();

        return this.passwordHistoryImplementation.countByCriteria(cri.userId, cri.modifiedByUser, cri.pwdChangeDateFrom, cri.pwdChangeDateTo);
    }

    public  Long count(PasswordPolicyCriteria cri, String sortProp, boolean isAscending) {
//        Session session = HibernateUtil.getCurrentSession();
//        HQLBuilder builder = new HQLBuilder(session, UserPwdPolicy.class, "select count(*)");
//        if (cri != null)
//            applyPasswordPolicyCriteria(builder, cri);
//        if (sortProp != null)
//            builder.addOrder(sortProp, isAscending);
//        Query query = builder.createQuery();
//
//        if ((cri.creationDateFrom != null && !cri.creationDateFrom.equals("0")) && (cri.creationDateTo != null && !cri.creationDateTo.equals("0"))) {
//            query.setParameter("creationDateFrom", cri.creationDateFrom);
//            query.setParameter("creationDateTo", cri.creationDateTo);
//        }
//
//        return (Long) query.uniqueResult();

        return this.userPwdPolicyImplementation.countByCriteria(cri.policyName, cri.policyType, cri.isApplicable, cri.creationDateFrom, cri.creationDateTo);
    }

//    public static void applyPasswordHistoryCriteria(HQLBuilder builder, PasswordHistoryCriteria cri) {
//
//        if (cri.userId != null)
//            if(!cri.userId.equals(""))
//                builder.addClause("and ent.userId like :userId_", "userId_", HQLBuilder.like(cri.userId));
//
//        if (cri.modifiedByUser != null)
//            if(!cri.modifiedByUser.equals(""))
//                builder.addClause("and ent.modifiedByUser like :modifiedByUser_", "modifiedByUser_", HQLBuilder.like(cri.modifiedByUser));
//
//        if ((cri.pwdChangeDateFrom != null && !cri.pwdChangeDateFrom.equals("0")) && (cri.pwdChangeDateTo != null && !cri.pwdChangeDateTo.equals("0")))
//            builder.addClause("and ent.passwordChangeDate between :pwdChangeDateFrom and :pwdChangeDateTo");
//        //==============================================================================
//    }
//
//    public static void applyPasswordPolicyCriteria(HQLBuilder builder, PasswordPolicyCriteria cri) {
//
//        if (cri.policyName != null)
//            if(!cri.policyName.equals(""))
//                builder.addClause("and ent.policyName like :policyName_", "policyName_", HQLBuilder.like(cri.policyName));
//
//        if (cri.policyType != null)
//            if(!cri.policyType.equals(""))
//                builder.addClause("and ent.policyType =:policyType_", "policyType_", cri.policyType);
//
//
//        if (cri.isApplicable != null)
//            if(!cri.isApplicable.equals(""))
//                builder.addClause("and ent.isApplicable like :isApplicable_", "isApplicable_", cri.isApplicable);
//
//        if ((cri.creationDateFrom != null && !cri.creationDateFrom.equals("0")) && (cri.creationDateTo != null && !cri.creationDateTo.equals("0")))
//            builder.addClause("and ent.creationDate between :creationDateFrom and :creationDate");
//        //==============================================================================
//    }

    public static class PasswordHistoryCriteria implements Serializable {
        public String userId;
        public String modifiedByUser;
        public String pwdChangeDateFrom;
        public String pwdChangeDateTo;

        @Override
        public String toString() {
            return ToStringBuilder.reflectionToString(this, ToStringStyle.MULTI_LINE_STYLE);
        }
    }

    public static class PasswordPolicyCriteria implements Serializable {
        public String policyName;
        public String policyType;
        public Boolean isApplicable;
        public String creationDateFrom;
        public String creationDateTo;

        @Override
        public String toString() {
            return ToStringBuilder.reflectionToString(this, ToStringStyle.MULTI_LINE_STYLE);
        }
    }
}
