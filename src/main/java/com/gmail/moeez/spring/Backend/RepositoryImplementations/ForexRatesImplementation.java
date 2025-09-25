package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.ForexRates.ForexRates;
import com.gmail.moeez.spring.Backend.Repositories.ForexRatesRepositories;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Dawood on 3/4/2020.
 */
@Service
public class ForexRatesImplementation {

        @Autowired
        private ForexRatesRepositories forexRatesRepositories;

        public ForexRatesImplementation(ForexRatesRepositories forexRatesRepositories) {
            this.forexRatesRepositories = forexRatesRepositories;
        }

        public List<ForexRates> findAllForexRates(){
            return this.forexRatesRepositories.findAll(Sort.by(Sort.Direction.ASC, "id"));
        }

        public List<ForexRates> findAllForexRates(
                @Param("offset") Integer offset,
                @Param("limit")Integer limit,
                @Param("sortOrders") List<GridSortFields>sortFields,
                @Param("currency")String currency
        ){

            return this.forexRatesRepositories.findAllForexRates(currency,
                    new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
        }

        public Integer countAll(@Param("currency")String currency){
            return this.forexRatesRepositories.countAllForexRates(currency);
        }

        public ForexRates save(ForexRates forexRates){
            return this.forexRatesRepositories.save(forexRates);
        }

}
