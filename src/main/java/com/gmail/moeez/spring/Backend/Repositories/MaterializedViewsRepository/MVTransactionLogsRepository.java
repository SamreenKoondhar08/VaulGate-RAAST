package com.gmail.moeez.spring.Backend.Repositories.MaterializedViewsRepository;

import com.gmail.moeez.spring.Backend.Models.MVTransactionLog;
import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface MVTransactionLogsRepository extends JpaRepository<MVTransactionLog, Long> {

    @Query("select transactionLog from MVTransactionLog transactionLog order by transactionLog.id desc")
    List<TransactionLog> findAllMVTransactionLogs(Pageable sort);

    @Query(value = "select * from (select * from mv_ws_log  order by id desc )  where rownum <= 15 ", nativeQuery = true)
    List<MVTransactionLog> findAllMVTransactionLogs();

    @Query("select count(transactionLog) from TransactionLog transactionLog")
    Integer countAllMVTransactionLogs();
}
