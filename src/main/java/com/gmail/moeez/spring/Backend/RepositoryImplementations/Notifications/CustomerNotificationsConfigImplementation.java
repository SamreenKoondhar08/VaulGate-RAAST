package com.gmail.moeez.spring.Backend.RepositoryImplementations.Notifications;

import com.gmail.moeez.spring.Backend.Models.Notifications.CustomerNotificationsConfig;
import com.gmail.moeez.spring.Backend.Repositories.NotificationsRepository.CustomerNotificationsConfigRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Dawood on 4/2/2020.
 */
@Service
public class CustomerNotificationsConfigImplementation {

        @Autowired
        private CustomerNotificationsConfigRepository customerNotificationsConfigRepository;

        public CustomerNotificationsConfigImplementation(CustomerNotificationsConfigRepository customerNotificationsConfigRepository) {
            this.customerNotificationsConfigRepository = customerNotificationsConfigRepository;
        }

        public List<CustomerNotificationsConfig> findAllCustomerNotificationsConfig(){
            return this.customerNotificationsConfigRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
        }

        public List<CustomerNotificationsConfig> findAllCustomerNotificationsConfig(
                @Param("offset") Integer offset,
                @Param("limit")Integer limit,
                @Param("sortOrders") List<GridSortFields> sortFields,
                @Param("customerType")String customerType,
                @Param("englishTitle")String englishTitle,
                @Param("frenchTitle")String frenchTitle,
                @Param("destinationEnglishTitle")String destinationEnglishTitle,
                @Param("destinationFrenchTitle")String destinationFrenchTitle,
                @Param("category")String category){

            return this.customerNotificationsConfigRepository.findAllCustomerNotificationsConfig(customerType,
                    englishTitle,frenchTitle,destinationEnglishTitle,destinationFrenchTitle,category,
                    new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
        }

        public Integer countAll(@Param("customerType")String customerType,
                                @Param("englishTitle")String englishTitle,
                                @Param("frenchTitle")String frenchTitle,
                                @Param("destinationEnglishTitle")String destinationEnglishTitle,
                                @Param("destinationFrenchTitle")String destinationFrenchTitle,
                                @Param("category")String category)
        {
            return this.customerNotificationsConfigRepository.countAllBy(customerType,englishTitle,frenchTitle,destinationEnglishTitle,destinationFrenchTitle,category);
        }

        public CustomerNotificationsConfig save(CustomerNotificationsConfig customerNotificationsConfig){
            return this.customerNotificationsConfigRepository.save(customerNotificationsConfig);
        }
   }

