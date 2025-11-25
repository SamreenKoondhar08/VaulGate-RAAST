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

            // is_only_reversal is null OR is_only_reversal= '0'
            Predicate reversal = builder.or(
                    builder.isNull(root.get("isOnlyReversal")),
                    builder.equal(root.get("isOnlyReversal"), "0")
            );
            // counter <= 0
            Predicate counter = builder.lessThanOrEqualTo(root.get("counter"), 0);

            // respcode is null OR respcode != '200' (Failed Inquiry condition)
            Predicate respcode = builder.or(
                    builder.isNull(root.get("respcode")),
                    builder.notEqual(root.get("respcode"), "200")
            );

            return builder.and(reversal, counter, respcode);
        };
    }

    // 💡 NEW: Log Date Range Specification
    public Specification<RaastFtOutSaf> logDateRangeSpecification(Date logDateStart, Date logDateEnd) {
        return (root, query, builder) -> {
            if (logDateStart != null && logDateEnd != null) {
                return builder.between(root.get("logDate"), logDateStart, logDateEnd);
            } else if (logDateStart != null) {
                return builder.greaterThanOrEqualTo(root.get("logDate"), logDateStart);
            } else if (logDateEnd != null) {
                return builder.lessThanOrEqualTo(root.get("logDate"), logDateEnd);
            }
            return builder.conjunction(); // No date filter applied if both are null
        };
    }

    public List<RaastFtOutSaf> findRaastRecordsForSearch(
            @Param("offset") Integer offset,
            @Param("limit") Integer limit,
            @Param("sortOrders") List<GridSortFields> sortFields,
            @Param("logDateStart") Date logDateStart,
            @Param("logDateEnd") Date logDateEnd,
            @Param("isDeleted") String isDeleted,
            @Param("respcode") String respcode,
            @Param("retransmitSignal") String retransmitSignal,
            @Param("isFirstAttempt") String isFirstAttempt,
            @Param("txnRefNum") String txnRefNum,
            @Param("serviceName") String serviceName,
            @Param("isOnlyReversal") String isOnlyReversal,
            @Param("isRetransmitCandidate") Boolean isRetransmitCandidate
    ) {
        // Fix: Ab isRetransmitCandidate true hone par sirf retransmit criteria use nahi hoga,
        // balkay date range ko bhi combine kiya jayega.

        if (isRetransmitCandidate != null && isRetransmitCandidate) {
            int pageNumber = offset / limit;
            PageRequest pageRequest = PageRequest.of(
                    pageNumber,
                    limit,
                    Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
            );

            // ✅ FIX: Failed Inquiry Criteria aur Log Date Range ko AND se combine karna
            Specification<RaastFtOutSaf> combinedSpec = Specification.where(logDateRangeSpecification(logDateStart, logDateEnd))
                    .and(getRetransmitCriteriaSpecification());

            Page<RaastFtOutSaf> page = this.raastFtOutSafRepository.findAll(
                    combinedSpec, // Combined Specification use hogi
                    pageRequest
            );
            return page.getContent();
        }

        // Agar isRetransmitCandidate FALSE hai, toh purana logic chalta rahega:
        return this.raastFtOutSafRepository.findRaastOutboundRecordsByFilters(
                logDateStart,
                logDateEnd,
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
            @Param("logDateEnd") Date logDateEnd,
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
            // ✅ FIX: Failed Inquiry Criteria aur Log Date Range ko AND se combine karna count ke liye
            Specification<RaastFtOutSaf> combinedSpec = Specification.where(logDateRangeSpecification(logDateStart, logDateEnd))
                    .and(getRetransmitCriteriaSpecification());

            return (int) this.raastFtOutSafRepository.count(combinedSpec);
        }

        return this.raastFtOutSafRepository.countRaastOutboundRecordsByFilters(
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