package com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastFtOutSafImplementation;

import com.gmail.moeez.spring.Backend.Models.RaastFtOutSaf.RaastFtOutSaf;
import com.gmail.moeez.spring.Backend.Repositories.RaastFtOutSafRepo.RaastFtOutSafRepo;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import javax.persistence.criteria.Predicate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class RaastFtOutSafImplementation {

    @Autowired
    private RaastFtOutSafRepo raastFtOutSafRepository;

    public Specification<RaastFtOutSaf> getRetransmitCriteriaSpecification() {
        return (root, query, builder) -> {

            Predicate reversal = builder.or(
                    builder.isNull(root.get("isOnlyReversal")),
                    builder.equal(root.get("isOnlyReversal"), "0")
            );
            Predicate counter = builder.lessThanOrEqualTo(root.get("counter"), 0);

            Predicate respcode = builder.or(
                    builder.isNull(root.get("respcode")),
                    builder.notEqual(root.get("respcode"), "200")
            );

            return builder.and(reversal, counter, respcode);
        };
    }

    public List<RaastFtOutSaf> findRaastRecordsForSearch(
            @Param("offset") Integer offset,
            @Param("limit") Integer limit,
            @Param("sortOrders") List<GridSortFields> sortFields,
            @Param("logDateStart") Date logDateStart,
            @Param("logDateEnd") Date logDateEnd, // 💡 Naya Parameter Add Kiya
            @Param("isDeleted") String isDeleted,
            @Param("respcode") String respcode,
            @Param("retransmitSignal") String retransmitSignal,
            @Param("isFirstAttempt") String isFirstAttempt,
            @Param("txnRefNum") String txnRefNum,
            @Param("serviceName") String serviceName,
            @Param("isOnlyReversal") String isOnlyReversal,
            @Param("isRetransmitCandidate") Boolean isRetransmitCandidate
    ) {


        if (isRetransmitCandidate != null && isRetransmitCandidate) {
            int pageNumber = offset / limit;

            PageRequest pageRequest = PageRequest.of(
                    pageNumber,
                    limit,
                    Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
            );
            Page<RaastFtOutSaf> page = this.raastFtOutSafRepository.findAll(
                    getRetransmitCriteriaSpecification(),
                    pageRequest
            );
            return page.getContent();
        }

        return this.raastFtOutSafRepository.findRaastOutboundRecordsByFilters(
                logDateStart,
                logDateEnd, // 💡 Parameter Pass Kiya
                isDeleted,
                respcode,
                retransmitSignal,
                isFirstAttempt,
                txnRefNum,
                serviceName,
                isOnlyReversal,
                new OffsetBasedPageRequest(
                        offset,
                        limit,
                        Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
                )
        );
    }


    public Integer countRaastRecordsForSearch(
            @Param("logDateStart") Date logDateStart,
            @Param("logDateEnd") Date logDateEnd, // 💡 Naya Parameter Add Kiya
            @Param("isDeleted") String isDeleted,
            @Param("respcode") String respcode,
            @Param("retransmitSignal") String retransmitSignal,
            @Param("isFirstAttempt") String isFirstAttempt,
            @Param("txnRefNum") String txnRefNum,
            @Param("serviceName") String serviceName,
            @Param("isOnlyReversal") String isOnlyReversal,
            @Param("isRetransmitCandidate") Boolean isRetransmitCandidate
    ) {

        if (isRetransmitCandidate != null && isRetransmitCandidate) {

            return (int) this.raastFtOutSafRepository.count(getRetransmitCriteriaSpecification());
        }

        return this.raastFtOutSafRepository.countRaastOutboundRecordsByFilters(
                logDateStart,
                logDateEnd, // 💡 Parameter Pass Kiya
                isDeleted,
                respcode,
                retransmitSignal,
                isFirstAttempt,
                txnRefNum,
                serviceName,
                isOnlyReversal
        );
    }

    @Transactional
    public void updateForRetransmit(Long recordId) {
        this.raastFtOutSafRepository.updateRecordForRetransmit(recordId);
    }



    /// //Added by Samreen Koondhar on 04/11/2025///////////////
    public List<RaastFtOutSaf> findAllRaastRecordsForDownload(
            @Param("logDateStart") Date logDateStart,
            @Param("logDateEnd") Date logDateEnd,
            @Param("isDeleted") String isDeleted,
            @Param("respcode") String respcode,
            @Param("retransmitSignal") String retransmitSignal,
            @Param("isFirstAttempt") String isFirstAttempt,
            @Param("txnRefNum") String txnRefNum,
            @Param("serviceName") String serviceName,
            @Param("isOnlyReversal") String isOnlyReversal
    ) {

        return this.raastFtOutSafRepository.findAllForDownload(
                logDateStart,
                logDateEnd,
                isDeleted,
                respcode,
                retransmitSignal,
                isFirstAttempt,
                txnRefNum,
                serviceName,
                isOnlyReversal
        );
    }
/// ////////////////////end///////
}