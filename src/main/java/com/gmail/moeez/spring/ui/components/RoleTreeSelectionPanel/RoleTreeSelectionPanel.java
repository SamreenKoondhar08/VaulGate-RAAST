package com.gmail.moeez.spring.ui.components.RoleTreeSelectionPanel;

import com.gmail.moeez.spring.Backend.Models.AccessModel;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.AccessService;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.MyBitSet;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.Tree;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.Tree;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.hierarchy.AbstractBackEndHierarchicalDataProvider;
import com.vaadin.flow.data.provider.hierarchy.HierarchicalQuery;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.*;
import java.util.stream.Stream;

//@CssImport(value = "./styles/components/custom-tree-component.css")
public class RoleTreeSelectionPanel extends FlexBoxLayout {
    private MyLogger Logger = MyLogger.getLogger(RoleTreeSelectionPanel.class);
    private Tree<Access> grid;
    private FlexBoxLayout treePanelContainer;
    private MyBitSet myBitSet;


    public RoleTreeSelectionPanel(byte[] permissions){
        try {
            this.myBitSet = new MyBitSet(permissions);
            makeTreeGrid();
            makeTreePanelContainer();
            setRolesSelectionFromUserData();
        }catch(Exception e){
            this.Logger.error("Error making tree selection panel: \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private void setRolesSelectionFromUserData(){
        for(Integer roleByteInInteger : this.myBitSet.getBits()){
            this.grid.select(Access.findByBitNo(roleByteInInteger));

            if(Access.findByBitNo(roleByteInInteger).getChildren().size() > 0){
                selectRolesFromUserData(Access.findByBitNo(roleByteInInteger));
            }
        }
    }

    private void makeTreeGrid(){
        this.grid = new Tree<Access>(Access :: getName, "Role Name", false);
        this.grid.setSelectionMode(Grid.SelectionMode.MULTI);
        this.grid.asMultiSelect();
        this.grid.setDataProvider(getHierarchicalDataProvider());
        this.grid.addClassName("custom-tree-grid");
        this.grid.setWidth("500px");
//        this.grid.setHeightByRows(true);
        this.grid.setMaxHeight("350px");
        this.grid.addThemeVariants(GridVariant.LUMO_WRAP_CELL_CONTENT, GridVariant.LUMO_COMPACT);

//		this.grid.setClassNameGenerator(access -> {
//			if(access.getChildren().size() > 0){
//				return "success";
//			}else {
//				return "error";
//			}
//		});

        //Working ok but heavy as all roles are processed on each selection
        this.grid.addSelectionListener(event -> {
            for(Access access : event.getAllSelectedItems()) {
                if (access.getChildren().size() > 0) {
                    selectRoles(access);
                }
            }
        });
    }


    private void makeTreePanelContainer(){
        this.add(this.grid);
        this.setFlexDirection(FlexDirection.COLUMN);
        this.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
    }


    public SortedSet<Integer> setBitsFromSelectedAccesses( List<Access>accesses){
        SortedSet<Integer> bits = new TreeSet<Integer>();

        List<Access> tempList = new ArrayList<>();
        tempList.addAll(accesses);

        for(Access access : accesses){
            if(access.getChildren().size() > 0){
                tempList.removeAll(access.getChildren());
            }
        }

        for(Access access : tempList){
            bits.add(access.getBitNo());
        }

        return bits;
    }

    public String getAllowedPermissions() {
        return AccessService.encode(setBitsFromSelectedAccesses( getSelectedAccessess()));
    }


    /**
     * Helper Methods
     */
    private DataProvider getHierarchicalDataProvider(){
        return new AbstractBackEndHierarchicalDataProvider<Access, Void>() {
            @Override
            public Stream<Access> fetchChildren(HierarchicalQuery<Access, Void> query) {
                return getChildren(query.getParent()).stream();
            }

            @Override
            public boolean isInMemory() {
                return true;
            }

            @Override
            public int getChildCount(HierarchicalQuery<Access, Void> query) {
                return (int) getChildrenSize(query.getParent());
            }

            @Override
            public boolean hasChildren(Access item) {
                return getChildrenSize(item) > 0;
            }

            @Override
            protected Stream<Access> fetchChildrenFromBackEnd(HierarchicalQuery<Access, Void> query) {
                return getChildren(query.getParent()).stream();
            }
        };
    }

    private int getChildrenSize(Access access){
        if(access != null){
            return access.getChildren().size();
        }

        return Access.ROOT.getChildren().size();
    }

    private List<Access> getChildren(Access access){
        if(access != null){
            return access.getChildren();
        }

//		return Access.ROOT.getChildren();
        return Arrays.asList(Access.ROOT);
    }

    private void selectRoles(Access access){
        for(Access childAccess : access.getChildren()) {
            this.grid.select(childAccess);
            if(childAccess.getChildren().size() > 0){
                selectRoles(childAccess);
            }
        }
    }

    private void selectRolesFromUserData(Access access){
        for(Access childAccess : access.getChildren()) {
            /**
             * Check Child Access and also check if the child has further child nodes and check them as well
             */
            this.grid.select(childAccess);
            if(childAccess.getChildren().size() > 0){
                selectRoles(childAccess);
            }
        }
    }

    public List<Access> getSelectedAccessess(){
        return new ArrayList<>(this.grid.getSelectedItems());
    }

    public Tree<Access> getGrid() {
        return grid;
    }

    public FlexBoxLayout getTreePanelContainer() {
        return treePanelContainer;
    }
}
