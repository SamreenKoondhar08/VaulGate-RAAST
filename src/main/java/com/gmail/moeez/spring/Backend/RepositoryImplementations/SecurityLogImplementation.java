package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.BeanUtility.BeanUtil;
import com.gmail.moeez.spring.Backend.Models.User.LogLevel;
import com.gmail.moeez.spring.Backend.Models.User.SecurityLog;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.Repositories.SecurityLogRepository;
import com.gmail.moeez.spring.Backend.Repositories.TransactionLogRepository;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Authorize;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SecurityLogImplementation {
    @Autowired
    private SecurityLogRepository securityLogRepository;

    public List<SecurityLog> findTransactionLogByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields> sortFields,
            @Param("username") String username,
            @Param("action") UserAction action,
            @Param("DateFrom") LocalDateTime DateFrom,
            @Param("DateTo") LocalDateTime DateTo
    ){
        return this.securityLogRepository.findByFilterCriteria(
                username,
                action,
                DateFrom,
                DateTo,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFindTransactionLogByFilterCriteria(
            @Param("username") String username,
            @Param("action") UserAction action,
            @Param("DateFrom") LocalDateTime DateFrom,
            @Param("DateTo") LocalDateTime DateTo
    ){
        return this.securityLogRepository.countFindByFilterCriteria(
                username,
                action,
                DateFrom,
                DateTo
        );
    }

    public SecurityLog save(SecurityLog log) {
        return this.securityLogRepository.save(log);
    }



    public void saveVIAEntityManager(SecurityLog log) {
        try {
            /**
             * Not Working
             */
//            EntityManager entityManager = BeanUtil.getBean(EntityManager.class);

            String desc = log.getAccessDesc();
//            log.setAccessDesc(String.format("DB_ID=[%s],%s", HibernateUtil.getCurrentDbSessionId(), desc == null ? "" : desc));
            log.setAccessDesc(String.format("DB_ID=[%s],%s", SpringVaadinSession.getCurrent().getSession().getId(), desc == null ? "" : desc));
            if (log.getAccessDesc() != null) {
                byte[] b = log.getAccessDesc().getBytes("UTF-8");
                if (b.length > 4000)
                    log.setAccessDesc(new String(b, 0, 3995, "UTF-8"));
            }

            this.securityLogRepository.save(log);
//            entityManager.persist(log);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void info(SecurityLog log) {
        log.setLogLevel(LogLevel.INFO);
        saveVIAEntityManager(log);
    }

    public void error(SecurityLog log) {
        log.setLogLevel(LogLevel.ERROR);
        saveVIAEntityManager(log);
    }

    public void warn(SecurityLog log) {
        log.setLogLevel(LogLevel.WARN);
        saveVIAEntityManager(log);
    }

//    ##############################################################################################################
    /**
     * Making SecLog
     */
    public void secLog(UserAction action, Object descObj, String name) {
//        Authorize authorize = panel.getClass().getAnnotation(Authorize.class);
//        if (!SwitchApplication.isInTestMode()) {
//            String ip = ((WebRequest) RequestCycle.get().getRequest()).getHttpServletRequest().getRemoteHost();
//        String ip = SpringVaadinSession.getCurrent().getBrowser().getAddress();

        String desc = null;
            if (descObj != null) {
//                if (UserAction.SEARCH.equals(action)) {
//                    desc = ToStringBuilder.reflectionToString(descObj, ToStringStyle.MULTI_LINE_STYLE);
//                    desc = desc.substring(desc.indexOf('['));
//                } else{
                desc = descObj.toString();
//              }
            }
            SecurityLog log = new SecurityLog(
                    ((User)SpringVaadinSession.getCurrent().getAttribute("User")) != null ? ((User)SpringVaadinSession.getCurrent().getAttribute("User")).getUsername() : "No Session User"
                    , action
                    , SpringVaadinSession.getCurrent().getBrowser().getAddress()
                    , true
                    , name
                    , desc
            );
            this.info(log);
//        }
//        return this;
    }


//    #############################################################################################################


    // --- BULK EXPORT/DOWNLOAD METHOD Added by Samreen koondhar 06/11/2025----START ---

    public List<SecurityLog> findAllForDownload(
            @Param("username") String username,
            @Param("action") UserAction action,
            @Param("DateFrom") LocalDateTime DateFrom,
            @Param("DateTo") LocalDateTime DateTo
    ){
        return this.securityLogRepository.findAllForDownload(
                username,
                action,
                DateFrom,
                DateTo
        );
    }
    // --- BULK EXPORT/DOWNLOAD METHOD Added by Samreen koondhar 06/11/2025----END ---


}
