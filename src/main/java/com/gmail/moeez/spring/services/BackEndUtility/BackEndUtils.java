package com.gmail.moeez.spring.services.BackEndUtility;

import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchRespCodesImplementation;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.vaadin.flow.data.provider.DataProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BackEndUtils {

    public static List<Sort.Order> makeOrderListFromGridSortOrder(List<GridSortFields> sortFields){
        if (sortFields == null || sortFields.isEmpty()) {
//            throw new IllegalArgumentException("You have to provide at least one property to sort by!");
            sortFields.add(new GridSortFields("id",true) );
        }

        List<Sort.Order> orders = new ArrayList<>(sortFields.size());

        for (GridSortFields walletGeneralLedgerSort : sortFields) {
            if(walletGeneralLedgerSort.isDescending()) {
                orders.add(new Sort.Order(Sort.Direction.DESC, walletGeneralLedgerSort.getPropertyName()));
            }else{
                orders.add(new Sort.Order(Sort.Direction.ASC, walletGeneralLedgerSort.getPropertyName()));
            }
        }

        return orders;
    }

}
