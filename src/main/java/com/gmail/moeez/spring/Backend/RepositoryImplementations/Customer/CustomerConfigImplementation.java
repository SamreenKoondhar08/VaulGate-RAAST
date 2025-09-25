    package com.gmail.moeez.spring.Backend.RepositoryImplementations.Customer;

    import com.gmail.moeez.spring.Backend.Models.Customer.CustomerConfig;
    import com.gmail.moeez.spring.Backend.Repositories.CustomerRepository.CustomerConfigRepository;
    import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
    import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
    import com.gmail.moeez.spring.ui.util.GridSortFields;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.data.domain.Sort;
    import org.springframework.data.repository.query.Param;
    import org.springframework.stereotype.Service;

    import java.util.List;

    /**
     * Created by Fatima on 17/6/2025.
     */
    @Service
    public class CustomerConfigImplementation {

        @Autowired
        private CustomerConfigRepository customerConfigRepository;

        public CustomerConfigImplementation(CustomerConfigRepository customerConfigRepository) {
            this.customerConfigRepository = customerConfigRepository;
        }

        public List<CustomerConfig> findAllCustomerConfig(){
            return this.customerConfigRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
        }

        public List<CustomerConfig> findAllCustomerConfig(
                @Param("offset") Integer offset,
                @Param("limit")Integer limit,
                @Param("sortOrders") List<GridSortFields>sortFields,
                @Param("customerType")String customerType,
                @Param("mobileNumber")String mobileNumber,
                @Param("category")String category
        ){

            return this.customerConfigRepository.findAllCustomerConfig(customerType,mobileNumber,category,
                    new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
        }

        public Integer countAll(@Param("customerType")String customerType,
                                @Param("mobileNumber")String mobileNumber,
                                @Param("category")String category){
            return this.customerConfigRepository.countAllBy(customerType,mobileNumber,category);
        }

        public CustomerConfig save(CustomerConfig customerConfig){
            return this.customerConfigRepository.save(customerConfig);
        }
    }
