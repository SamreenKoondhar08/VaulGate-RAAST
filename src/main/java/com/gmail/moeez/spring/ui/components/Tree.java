package com.gmail.moeez.spring.ui.components;

import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.RoleTreeSelectionPanel.RoleTreeSelectionPanel;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.treegrid.TreeGrid;
import com.vaadin.flow.function.ValueProvider;
import org.apache.commons.lang3.exception.ExceptionUtils;

public class Tree<T> extends TreeGrid<T> {
    private MyLogger Logger = MyLogger.getLogger(Tree.class);

    public Tree(ValueProvider<T, ?> valueProvider, String header, Boolean sortable) {
        try {
            addHierarchyColumn(valueProvider).setHeader(header).setSortable(sortable).setAutoWidth(true);
        }catch(Exception e){
            this.Logger.error("Error making role tree: \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    public Tree(ValueProvider<T, ?> valueProvider) {
        addHierarchyColumn(valueProvider);
    }


}