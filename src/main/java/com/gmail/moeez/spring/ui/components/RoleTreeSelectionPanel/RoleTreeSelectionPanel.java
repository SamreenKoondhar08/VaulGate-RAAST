//package com.gmail.moeez.spring.ui.components.RoleTreeSelectionPanel;
//
//import com.gmail.moeez.spring.Backend.Models.AccessModel;
//import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
//import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
//import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.AccessService;
//import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.MyBitSet;
//import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
//import com.gmail.moeez.spring.ui.components.Tree;
//import com.gmail.moeez.spring.ui.layout.size.Horizontal;
//import com.gmail.moeez.spring.ui.layout.size.Vertical;
//import com.gmail.moeez.spring.ui.util.css.FlexDirection;
//import com.vaadin.flow.component.dependency.CssImport;
//import com.vaadin.flow.component.grid.Grid;
//import com.vaadin.flow.component.grid.GridVariant;
//import com.vaadin.flow.data.provider.DataProvider;
//import com.vaadin.flow.data.provider.hierarchy.AbstractBackEndHierarchicalDataProvider;
//import com.vaadin.flow.data.provider.hierarchy.HierarchicalQuery;
//import org.apache.commons.lang3.exception.ExceptionUtils;
//
//import java.util.*;
//import java.util.stream.Stream;
//
//public class RoleTreeSelectionPanel extends FlexBoxLayout {
//    private MyLogger Logger = MyLogger.getLogger(RoleTreeSelectionPanel.class);
//    private Tree<Access> grid;
//    private FlexBoxLayout treePanelContainer;
//    private MyBitSet myBitSet;
//
//    private boolean isSelectionUpdating = false;
//    private Set<Access> previousSelection = new HashSet<>();
//    private static final Access HOME_ACCESS = null;
//
//
//    public RoleTreeSelectionPanel(byte[] permissions){
//        try {
//            this.myBitSet = new MyBitSet(permissions);
//            makeTreeGrid();
//            makeTreePanelContainer();
//            setRolesSelectionFromUserData();
//
//            this.previousSelection = new HashSet<>(this.grid.getSelectedItems());
//        }catch(Exception e){
//            this.Logger.error("Error making tree selection panel: \n" + ExceptionUtils.getStackTrace(e));
//        }
//    }
//
//    private void setRolesSelectionFromUserData(){
//        Set<Access> itemsToSelect = new HashSet<>();
//
//        for(Integer roleByteInInteger : this.myBitSet.getBits()){
//            Access access = Access.findByBitNo(roleByteInInteger);
//
//            if(access == null){
//                this.Logger.error(String.format(
//                        "Invalid permission bit [%d] found. This bit does not exist in Access enum. Skipping this bit.",
//                        roleByteInInteger
//                ));
//                continue;
//            }
//
//            itemsToSelect.add(access);
//
//            if(access.getChildren().size() > 0){
//                addAllDescendants(access, itemsToSelect);
//            }
//        }
//
//        this.grid.asMultiSelect().setValue(itemsToSelect);
//    }
//
//    private void addAllDescendants(Access access, Set<Access> targetSet){
//        for(Access child : access.getChildren()){
//            targetSet.add(child);
//            if(child.getChildren().size() > 0){
//                addAllDescendants(child, targetSet);
//            }
//        }
//    }
//
//
//    private void makeTreeGrid(){
//        this.grid = new Tree<Access>(Access :: getName, "Role Name", false);
//        this.grid.setSelectionMode(Grid.SelectionMode.MULTI);
//        this.grid.asMultiSelect();
//        this.grid.setDataProvider(getHierarchicalDataProvider());
//        this.grid.addClassName("custom-tree-grid");
//        this.grid.setWidth("500px");
//        this.grid.setMaxHeight("350px");
//        this.grid.addThemeVariants(GridVariant.LUMO_WRAP_CELL_CONTENT, GridVariant.LUMO_COMPACT);
//
//        this.grid.addSelectionListener(event -> {
//            if (isSelectionUpdating) return;
//
//            try {
//                isSelectionUpdating = true;
//
//                Set<Access> currentSelection = event.getAllSelectedItems();
//
//                Set<Access> addedItems = new HashSet<>(currentSelection);
//                addedItems.removeAll(previousSelection);
//
//                Set<Access> removedItems = new HashSet<>(previousSelection);
//                removedItems.removeAll(currentSelection);
//
//                for (Access access : addedItems) {
//                    if (access.getChildren().size() > 0) {
//                        selectAllChildren(access);
//                    }
//                }
//
//                for (Access access : removedItems) {
//                    if (access.getChildren().size() > 0) {
//                        deselectAllChildren(access);
//                    }
//                    deselectParentIfNeeded(access);
//                }
//
//                if (HOME_ACCESS != null && !currentSelection.contains(HOME_ACCESS)) {
//                    this.grid.select(HOME_ACCESS);
//                }
//
//                previousSelection = new HashSet<>(this.grid.getSelectedItems());
//            } finally {
//                isSelectionUpdating = false;
//            }
//        });
//    }
//
//    private void makeTreePanelContainer(){
//        this.add(this.grid);
//        this.setFlexDirection(FlexDirection.COLUMN);
//        this.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
//    }
//
//
//    public SortedSet<Integer> setBitsFromSelectedAccesses(List<Access> accesses){
//        SortedSet<Integer> bits = new TreeSet<Integer>();
//
//        for(Access access : accesses){
//            if(access.getChildren().isEmpty()){
//                bits.add(access.getBitNo());
//            }
//            else {
//                if(areAllDescendantsSelected(access, accesses)){
//                    bits.add(access.getBitNo());
//                    continue;
//                }
//            }
//        }
//
//        return bits;
//    }
//
//    private boolean areAllDescendantsSelected(Access access, List<Access> selectedAccesses){
//        for(Access child : access.getChildren()){
//            if(!selectedAccesses.contains(child)){
//                return false;
//            }
//            if(child.getChildren().size() > 0){
//                if(!areAllDescendantsSelected(child, selectedAccesses)){
//                    return false;
//                }
//            }
//        }
//        return true;
//    }
//
//
//    public String getAllowedPermissions() {
//        return AccessService.encode(setBitsFromSelectedAccesses( getSelectedAccessess()));
//    }
//
//
//    private void selectAllChildren(Access access){
//        for(Access childAccess : access.getChildren()) {
//            this.grid.select(childAccess);
//            if(childAccess.getChildren().size() > 0){
//                selectAllChildren(childAccess);
//            }
//        }
//    }
//
//    private void deselectAllChildren(Access access) {
//        for (Access childAccess : access.getChildren()) {
//            if (childAccess == HOME_ACCESS) {
//                continue;
//            }
//            this.grid.deselect(childAccess);
//            if (childAccess.getChildren().size() > 0) {
//                deselectAllChildren(childAccess);
//            }
//        }
//    }
//
//
//    private void deselectParentIfNeeded(Access access) {
//        Access parent = access.getParent();
//        if (parent != null && parent != Access.ROOT && parent != HOME_ACCESS) {
//
//            boolean allChildrenDeselected = parent.getChildren().stream()
//                    .filter(child -> child != HOME_ACCESS)
//                    .noneMatch(child -> this.grid.getSelectedItems().contains(child));
//
//            if (allChildrenDeselected) {
//                this.grid.deselect(parent);
//                deselectParentIfNeeded(parent);
//            }
//        }
//    }
//
//    private DataProvider getHierarchicalDataProvider(){
//        return new AbstractBackEndHierarchicalDataProvider<Access, Void>() {
//            @Override
//            public Stream<Access> fetchChildren(HierarchicalQuery<Access, Void> query) {
//                return getChildren(query.getParent()).stream();
//            }
//
//            @Override
//            public boolean isInMemory() {
//                return true;
//            }
//
//            @Override
//            public int getChildCount(HierarchicalQuery<Access, Void> query) {
//                return (int) getChildrenSize(query.getParent());
//            }
//
//            @Override
//            public boolean hasChildren(Access item) {
//                return getChildrenSize(item) > 0;
//            }
//
//            @Override
//            protected Stream<Access> fetchChildrenFromBackEnd(HierarchicalQuery<Access, Void> query) {
//                return getChildren(query.getParent()).stream();
//            }
//        };
//    }
//
//    private int getChildrenSize(Access access){
//        if(access != null){
//            return access.getChildren().size();
//        }
//
//        return Access.ROOT.getChildren().size();
//    }
//
//    private List<Access> getChildren(Access access){
//        if(access != null){
//            return access.getChildren();
//        }
//
//        return Arrays.asList(Access.ROOT);
//    }
//
//    public List<Access> getSelectedAccessess(){
//        return new ArrayList<>(this.grid.getSelectedItems());
//    }
//
//    public Tree<Access> getGrid() {
//        return grid;
//    }
//
//    public FlexBoxLayout getTreePanelContainer() {
//        return treePanelContainer;
//    }
//}

//
//package com.gmail.moeez.spring.ui.components.RoleTreeSelectionPanel;
//
//import com.gmail.moeez.spring.Backend.Models.AccessModel;
//import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
//import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
//import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.AccessService;
//import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.MyBitSet;
//import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
//import com.gmail.moeez.spring.ui.components.Tree;
//import com.gmail.moeez.spring.ui.layout.size.Horizontal;
//import com.gmail.moeez.spring.ui.layout.size.Vertical;
//import com.gmail.moeez.spring.ui.util.css.FlexDirection;
//import com.vaadin.flow.component.dependency.CssImport;
//import com.vaadin.flow.component.grid.Grid;
//import com.vaadin.flow.component.grid.GridVariant;
//import com.vaadin.flow.data.provider.DataProvider;
//import com.vaadin.flow.data.provider.hierarchy.AbstractBackEndHierarchicalDataProvider;
//import com.vaadin.flow.data.provider.hierarchy.HierarchicalQuery;
//import org.apache.commons.lang3.exception.ExceptionUtils;
//
//import java.util.*;
//import java.util.stream.Collectors;
//import java.util.stream.Stream;
//
//public class RoleTreeSelectionPanel extends FlexBoxLayout {
//    private MyLogger Logger = MyLogger.getLogger(RoleTreeSelectionPanel.class);
//    private Tree<Access> grid;
//    private FlexBoxLayout treePanelContainer;
//    private MyBitSet myBitSet;
//
//    private boolean isSelectionUpdating = false;
//    private Set<Access> previousSelection = new HashSet<>();
//    private static final Access HOME_ACCESS = null;
//
//
//    public RoleTreeSelectionPanel(byte[] permissions){
//        try {
//            this.Logger.info("RoleTreeSelectionPanel initializing with permissions: " + Arrays.toString(permissions));
//            this.myBitSet = new MyBitSet(permissions);
//            this.Logger.info("MyBitSet initialized. Active bits: " + this.myBitSet.getBits().stream().map(Object::toString).collect(Collectors.joining(", ")));
//
//            makeTreeGrid();
//            makeTreePanelContainer();
//            setRolesSelectionFromUserData();
//
//            this.previousSelection = new HashSet<>(this.grid.getSelectedItems());
//            this.Logger.info(String.format("Initial selection complete. %d items selected.", this.previousSelection.size()));
//        }catch(Exception e){
//            this.Logger.error("Error making tree selection panel: \n" + ExceptionUtils.getStackTrace(e));
//        }
//    }
//
//    private void setRolesSelectionFromUserData(){
//        this.Logger.info("Starting role selection from user data (MyBitSet).");
//        Set<Access> itemsToSelect = new HashSet<>();
//        Set<Integer> initialBits = this.myBitSet.getBits();
//
//        for(Integer roleByteInInteger : initialBits){
//            Access access = Access.findByBitNo(roleByteInInteger);
//
//            this.Logger.debug(String.format("Processing initial bit no: %d", roleByteInInteger));
//
//            if(access == null){
//                this.Logger.error(String.format(
//                        "Invalid permission bit [%d] found. This bit does not exist in Access enum. Skipping this bit.",
//                        roleByteInInteger
//                ));
//                continue;
//            }
//
//            this.Logger.debug(String.format("Bit %d corresponds to Access: %s. Adding to selection set.", roleByteInInteger, access.getName()));
//            itemsToSelect.add(access);
//
//            if(access.getChildren().size() > 0){
//                this.Logger.debug(String.format("Access %s has children. Adding all descendants.", access.getName()));
//                addAllDescendants(access, itemsToSelect);
//            }
//        }
//
//        this.Logger.info(String.format("Total %d items (Accesses and their descendants) collected for selection.", itemsToSelect.size()));
//        String selectedAccessesNames = itemsToSelect.stream().map(Access::getName).collect(Collectors.joining(", "));
//        this.Logger.info("Accesses to be selected in the grid: " + selectedAccessesNames);
//
//
//        this.grid.asMultiSelect().setValue(itemsToSelect);
//        this.Logger.info("Grid selection set successfully.");
//    }
//
//    private void addAllDescendants(Access access, Set<Access> targetSet){
//        for(Access child : access.getChildren()){
//            if(targetSet.contains(child)) {
//                this.Logger.info(String.format("Descendant %s (Bit: %d) already in targetSet. Skipping.", child.getName(), child.getBitNo()));
//            } else {
//                this.Logger.info(String.format("Adding descendant %s (Bit: %d) to targetSet.", child.getName(), child.getBitNo()));
//                targetSet.add(child);
//            }
//            if(child.getChildren().size() > 0){
//                addAllDescendants(child, targetSet);
//            }
//        }
//    }
//
//
//    private void makeTreeGrid(){
//        // ... (no changes in this method, focusing on logic methods)
//        this.grid = new Tree<Access>(Access :: getName, "Role Name", false);
//        this.grid.setSelectionMode(Grid.SelectionMode.MULTI);
//        this.grid.asMultiSelect();
//        this.grid.setDataProvider(getHierarchicalDataProvider());
//        this.grid.addClassName("custom-tree-grid");
//        this.grid.setWidth("500px");
//        this.grid.setMaxHeight("350px");
//        this.grid.addThemeVariants(GridVariant.LUMO_WRAP_CELL_CONTENT, GridVariant.LUMO_COMPACT);
//
//        this.grid.addSelectionListener(event -> {
//            if (isSelectionUpdating) {
//                this.Logger.debug("Selection event ignored: isSelectionUpdating is true.");
//                return;
//            }
//
//            try {
//                isSelectionUpdating = true;
//                this.Logger.info("--- Starting Selection Listener Update ---");
//
//                Set<Access> currentSelection = event.getAllSelectedItems();
//
//                Set<Access> addedItems = new HashSet<>(currentSelection);
//                addedItems.removeAll(previousSelection);
//
//                Set<Access> removedItems = new HashSet<>(previousSelection);
//                removedItems.removeAll(currentSelection);
//
//                this.Logger.debug(String.format("Items Added: %s", addedItems.stream().map(Access::getName).collect(Collectors.joining(", "))));
//                this.Logger.debug(String.format("Items Removed: %s", removedItems.stream().map(Access::getName).collect(Collectors.joining(", "))));
//
//                for (Access access : addedItems) {
//                    if (access.getChildren().size() > 0) {
//                        this.Logger.info(String.format("Selecting children of added item: %s", access.getName()));
//                        selectAllChildren(access);
//                    }
//                }
//
//                for (Access access : removedItems) {
//                    if (access.getChildren().size() > 0) {
//                        this.Logger.info(String.format("Deselecting children of removed item: %s", access.getName()));
//                        deselectAllChildren(access);
//                    }
//                    this.Logger.info(String.format("Checking parent for deselected item: %s", access.getName()));
//                    deselectParentIfNeeded(access);
//                }
//
//                if (HOME_ACCESS != null && !currentSelection.contains(HOME_ACCESS)) {
//                    this.Logger.warn("HOME_ACCESS was not selected. Re-selecting it.");
//                    this.grid.select(HOME_ACCESS);
//                }
//
//                previousSelection = new HashSet<>(this.grid.getSelectedItems());
//                this.Logger.info(String.format("--- Selection Listener Update Finished. New selection size: %d ---", previousSelection.size()));
//            } finally {
//                isSelectionUpdating = false;
//            }
//        });
//    }
//
//    private void makeTreePanelContainer(){
//        this.add(this.grid);
//        this.setFlexDirection(FlexDirection.COLUMN);
//        this.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
//    }
//
//
//    public SortedSet<Integer> setBitsFromSelectedAccesses(List<Access> accesses){
//        this.Logger.info(String.format("Starting to calculate final bits from %d selected accesses.", accesses.size()));
//        SortedSet<Integer> bits = new TreeSet<Integer>();
//
//        for(Access access : accesses){
//
//            // Check for potential duplication
//            if (bits.contains(access.getBitNo())) {
//                this.Logger.warn(String.format("Access %s (Bit: %d) already considered for bits set. This should not happen if logic is correct, but continuing.", access.getName(), access.getBitNo()));
//                continue; // Just to be safe, though should not happen here.
//            }
//
//            if(access.getChildren().isEmpty()){
//                this.Logger.debug(String.format("Adding leaf Access %s (Bit: %d).", access.getName(), access.getBitNo()));
//                bits.add(access.getBitNo());
//            }
//            else {
//                this.Logger.debug(String.format("Checking non-leaf Access %s (Bit: %d) for complete descendant selection.", access.getName(), access.getBitNo()));
//                if(areAllDescendantsSelected(access, accesses)){
//                    this.Logger.info(String.format("All descendants of %s are selected. Adding parent bit %d.", access.getName(), access.getBitNo()));
//                    bits.add(access.getBitNo());
//                    // Descendant ke bits add nahi kiye jayenge, sirf parent ka bit add hoga.
//                    continue;
//                } else {
//                    this.Logger.debug(String.format("Not all descendants of %s are selected. Not adding parent bit %d.", access.getName(), access.getBitNo()));
//                }
//            }
//        }
//
//        String finalBits = bits.stream().map(Object::toString).collect(Collectors.joining(", "));
//        this.Logger.info("Final Calculated Bits: " + finalBits);
//        this.Logger.info("--- Complete Permissions Log ---");
//        for(Integer bitNo : bits) {
//            Access access = Access.findByBitNo(bitNo);
//            if (access != null) {
//                this.Logger.info(String.format("FINAL PERMISSION BIT: %d, Access Name: %s, Children: %d, Parent: %s",
//                        bitNo, access.getName(), access.getChildren().size(), access.getParent() != null ? access.getParent().getName() : "ROOT"));
//            } else {
//                this.Logger.error("Final calculated bit not found in Access enum: " + bitNo);
//            }
//        }
//        this.Logger.info("--- End Complete Permissions Log ---");
//
//
//        return bits;
//    }
//
//    private boolean areAllDescendantsSelected(Access access, List<Access> selectedAccesses){
//        for(Access child : access.getChildren()){
//            if(!selectedAccesses.contains(child)){
//                this.Logger.info(String.format("Descendant %s not selected.", child.getName()));
//                return false;
//            }
//            if(child.getChildren().size() > 0){
//                if(!areAllDescendantsSelected(child, selectedAccesses)){
//                    return false;
//                }
//            }
//        }
//        return true;
//    }
//
//
//    public String getAllowedPermissions() {
//        return AccessService.encode(setBitsFromSelectedAccesses( getSelectedAccessess()));
//    }
//
//
//    private void selectAllChildren(Access access){
//        // ... (no changes, uses grid.select)
//        for(Access childAccess : access.getChildren()) {
//            this.grid.select(childAccess);
//            if(childAccess.getChildren().size() > 0){
//                selectAllChildren(childAccess);
//            }
//        }
//    }
//
//    private void deselectAllChildren(Access access) {
//        // ... (no changes, uses grid.deselect)
//        for (Access childAccess : access.getChildren()) {
//            if (childAccess == HOME_ACCESS) {
//                continue;
//            }
//            this.grid.deselect(childAccess);
//            if (childAccess.getChildren().size() > 0) {
//                deselectAllChildren(childAccess);
//            }
//        }
//    }
//
//
//    private void deselectParentIfNeeded(Access access) {
//        // ... (no changes, uses grid.deselect)
//        Access parent = access.getParent();
//        if (parent != null && parent != Access.ROOT && parent != HOME_ACCESS) {
//
//            boolean allChildrenDeselected = parent.getChildren().stream()
//                    .filter(child -> child != HOME_ACCESS)
//                    .noneMatch(child -> this.grid.getSelectedItems().contains(child));
//
//            if (allChildrenDeselected) {
//                this.grid.deselect(parent);
//                deselectParentIfNeeded(parent);
//            }
//        }
//    }
//
//    private DataProvider getHierarchicalDataProvider(){
//        // ... (no changes)
//        return new AbstractBackEndHierarchicalDataProvider<Access, Void>() {
//            @Override
//            public Stream<Access> fetchChildren(HierarchicalQuery<Access, Void> query) {
//                return getChildren(query.getParent()).stream();
//            }
//
//            @Override
//            public boolean isInMemory() {
//                return true;
//            }
//
//            @Override
//            public int getChildCount(HierarchicalQuery<Access, Void> query) {
//                return (int) getChildrenSize(query.getParent());
//            }
//
//            @Override
//            public boolean hasChildren(Access item) {
//                return getChildrenSize(item) > 0;
//            }
//
//            @Override
//            protected Stream<Access> fetchChildrenFromBackEnd(HierarchicalQuery<Access, Void> query) {
//                return getChildren(query.getParent()).stream();
//            }
//        };
//    }
//
//    private int getChildrenSize(Access access){
//        if(access != null){
//            return access.getChildren().size();
//        }
//
//        return Access.ROOT.getChildren().size();
//    }
//
//    private List<Access> getChildren(Access access){
//        if(access != null){
//            return access.getChildren();
//        }
//
//        return Arrays.asList(Access.ROOT);
//    }
//
//    public List<Access> getSelectedAccessess(){
//        return new ArrayList<>(this.grid.getSelectedItems());
//    }
//
//    public Tree<Access> getGrid() {
//        return grid;
//    }
//
//    public FlexBoxLayout getTreePanelContainer() {
//        return treePanelContainer;
//    }
//}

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
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.hierarchy.AbstractBackEndHierarchicalDataProvider;
import com.vaadin.flow.data.provider.hierarchy.HierarchicalQuery;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class RoleTreeSelectionPanel extends FlexBoxLayout {
    private MyLogger Logger = MyLogger.getLogger(RoleTreeSelectionPanel.class);
    private Tree<Access> grid;
    private FlexBoxLayout treePanelContainer;
    private MyBitSet myBitSet;

    private boolean isSelectionUpdating = false;
    private Set<Access> previousSelection = new HashSet<>();
    private static final Access HOME_ACCESS = null;


    public RoleTreeSelectionPanel(byte[] permissions){
        try {
            this.Logger.info("RoleTreeSelectionPanel initializing with permissions: " + Arrays.toString(permissions));
            this.myBitSet = new MyBitSet(permissions);
            this.Logger.info("MyBitSet initialized. Active bits: " + this.myBitSet.getBits().stream().map(Object::toString).collect(Collectors.joining(", ")));

            makeTreeGrid();
            makeTreePanelContainer();
            setRolesSelectionFromUserData();

            this.previousSelection = new HashSet<>(this.grid.getSelectedItems());
            this.Logger.info(String.format("Initial selection complete. %d items selected.", this.previousSelection.size()));
        }catch(Exception e){
            this.Logger.error("Error making tree selection panel: \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private void setRolesSelectionFromUserData(){
        this.Logger.info("Starting role selection from user data (MyBitSet).");
        Set<Access> itemsToSelect = new HashSet<>();
        Set<Integer> initialBits = this.myBitSet.getBits();

        for(Integer roleByteInInteger : initialBits){
            Access access = Access.findByBitNo(roleByteInInteger);

            this.Logger.debug(String.format("Processing initial bit no: %d", roleByteInInteger));

            if(access == null){
                this.Logger.error(String.format(
                        "Invalid permission bit [%d] found. This bit does not exist in Access enum. Skipping this bit.",
                        roleByteInInteger
                ));
                continue;
            }

            this.Logger.debug(String.format("Bit %d corresponds to Access: %s. Adding to selection set.", roleByteInInteger, access.getName()));
            itemsToSelect.add(access);

            if(access.getChildren().size() > 0){
                this.Logger.debug(String.format("Access %s has children. Adding all descendants.", access.getName()));
                addAllDescendants(access, itemsToSelect);
            }
        }

        this.Logger.info(String.format("Total %d items (Accesses and their descendants) collected for selection.", itemsToSelect.size()));
        String selectedAccessesNames = itemsToSelect.stream().map(Access::getName).collect(Collectors.joining(", "));
        this.Logger.info("Accesses to be selected in the grid: " + selectedAccessesNames);


        this.grid.asMultiSelect().setValue(itemsToSelect);
        this.Logger.info("Grid selection set successfully.");
    }

    private void addAllDescendants(Access access, Set<Access> targetSet){
        for(Access child : access.getChildren()){
            if(targetSet.contains(child)) {
                this.Logger.info(String.format("Descendant %s (Bit: %d) already in targetSet. Skipping.", child.getName(), child.getBitNo()));
            } else {
                this.Logger.info(String.format("Adding descendant %s (Bit: %d) to targetSet.", child.getName(), child.getBitNo()));
                targetSet.add(child);
            }
            if(child.getChildren().size() > 0){
                addAllDescendants(child, targetSet);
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
        this.grid.setMaxHeight("350px");
        this.grid.addThemeVariants(GridVariant.LUMO_WRAP_CELL_CONTENT, GridVariant.LUMO_COMPACT);

        this.grid.addSelectionListener(event -> {
            if (isSelectionUpdating) {
                this.Logger.debug("Selection event ignored: isSelectionUpdating is true.");
                return;
            }

            try {
                isSelectionUpdating = true;
                this.Logger.info("--- Starting Selection Listener Update ---");

                Set<Access> currentSelection = event.getAllSelectedItems();

                Set<Access> addedItems = new HashSet<>(currentSelection);
                addedItems.removeAll(previousSelection);

                Set<Access> removedItems = new HashSet<>(previousSelection);
                removedItems.removeAll(currentSelection);

                this.Logger.debug(String.format("Items Added: %s", addedItems.stream().map(Access::getName).collect(Collectors.joining(", "))));
                this.Logger.debug(String.format("Items Removed: %s", removedItems.stream().map(Access::getName).collect(Collectors.joining(", "))));

                for (Access access : addedItems) {
                    if (access.getChildren().size() > 0) {
                        this.Logger.info(String.format("Selecting children of added item: %s", access.getName()));
                        selectAllChildren(access);
                    }
                }

                for (Access access : removedItems) {
                    if (access.getChildren().size() > 0) {
                        this.Logger.info(String.format("Deselecting children of removed item: %s", access.getName()));
                        deselectAllChildren(access);
                    }
                    this.Logger.info(String.format("Checking parent for deselected item: %s", access.getName()));
                    deselectParentIfNeeded(access);
                }

                if (HOME_ACCESS != null && !currentSelection.contains(HOME_ACCESS)) {
                    this.Logger.warn("HOME_ACCESS was not selected. Re-selecting it.");
                    this.grid.select(HOME_ACCESS);
                }

                previousSelection = new HashSet<>(this.grid.getSelectedItems());
                this.Logger.info(String.format("--- Selection Listener Update Finished. New selection size: %d ---", previousSelection.size()));
            } finally {
                isSelectionUpdating = false;
            }
        });
    }

    private void makeTreePanelContainer(){
        this.add(this.grid);
        this.setFlexDirection(FlexDirection.COLUMN);
        this.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
    }


    public SortedSet<Integer> setBitsFromSelectedAccesses(List<Access> accesses){
        this.Logger.info(String.format("Starting to calculate final bits from %d selected accesses.", accesses.size()));
        SortedSet<Integer> bits = new TreeSet<Integer>();

        // Ensure unique list for iteration, though the grid should handle it if Access.getChildren() is fixed.
        // But since 'accesses' comes from getSelectedAccessess(), which uses grid.getSelectedItems() (a Set),
        // this 'accesses' list should already be unique.

        for(Access access : accesses){

            // Check for potential duplication
            if (bits.contains(access.getBitNo())) {
                this.Logger.warn(String.format("Access %s (Bit: %d) already considered for bits set. This should not happen if logic is correct, but continuing.", access.getName(), access.getBitNo()));
                continue; // Just to be safe, though should not happen here.
            }

            if(access.getChildren().isEmpty()){
                this.Logger.debug(String.format("Adding leaf Access %s (Bit: %d).", access.getName(), access.getBitNo()));
                bits.add(access.getBitNo());
            }
            else {
                this.Logger.debug(String.format("Checking non-leaf Access %s (Bit: %d) for complete descendant selection.", access.getName(), access.getBitNo()));
                if(areAllDescendantsSelected(access, accesses)){
                    this.Logger.info(String.format("All descendants of %s are selected. Adding parent bit %d.", access.getName(), access.getBitNo()));
                    bits.add(access.getBitNo());
                    // Descendant ke bits add nahi kiye jayenge, sirf parent ka bit add hoga.
                    continue;
                } else {
                    this.Logger.debug(String.format("Not all descendants of %s are selected. Not adding parent bit %d.", access.getName(), access.getBitNo()));
                }
            }
        }

        String finalBits = bits.stream().map(Object::toString).collect(Collectors.joining(", "));
        this.Logger.info("Final Calculated Bits: " + finalBits);
        this.Logger.info("--- Complete Permissions Log ---");
        for(Integer bitNo : bits) {
            Access access = Access.findByBitNo(bitNo);
            if (access != null) {
                this.Logger.info(String.format("FINAL PERMISSION BIT: %d, Access Name: %s, Children: %d, Parent: %s",
                        bitNo, access.getName(), new LinkedHashSet<>(access.getChildren()).size(), access.getParent() != null ? access.getParent().getName() : "ROOT"));
            } else {
                this.Logger.error("Final calculated bit not found in Access enum: " + bitNo);
            }
        }
        this.Logger.info("--- End Complete Permissions Log ---");


        return bits;
    }

    private boolean areAllDescendantsSelected(Access access, List<Access> selectedAccesses){
        for(Access child : access.getChildren()){
            if(!selectedAccesses.contains(child)){
                this.Logger.info(String.format("Descendant %s not selected.", child.getName()));
                return false;
            }
            if(child.getChildren().size() > 0){
                if(!areAllDescendantsSelected(child, selectedAccesses)){
                    return false;
                }
            }
        }
        return true;
    }


    public String getAllowedPermissions() {
        return AccessService.encode(setBitsFromSelectedAccesses( getSelectedAccessess()));
    }


    private void selectAllChildren(Access access){
        for(Access childAccess : access.getChildren()) {
            this.grid.select(childAccess);
            if(childAccess.getChildren().size() > 0){
                selectAllChildren(childAccess);
            }
        }
    }

    private void deselectAllChildren(Access access) {
        for (Access childAccess : access.getChildren()) {
            if (childAccess == HOME_ACCESS) {
                continue;
            }
            this.grid.deselect(childAccess);
            if (childAccess.getChildren().size() > 0) {
                deselectAllChildren(childAccess);
            }
        }
    }


    private void deselectParentIfNeeded(Access access) {
        Access parent = access.getParent();
        if (parent != null && parent != Access.ROOT && parent != HOME_ACCESS) {

            boolean allChildrenDeselected = parent.getChildren().stream()
                    .filter(child -> child != HOME_ACCESS)
                    .noneMatch(child -> this.grid.getSelectedItems().contains(child));

            if (allChildrenDeselected) {
                this.grid.deselect(parent);
                deselectParentIfNeeded(parent);
            }
        }
    }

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
                return getChildrenSize(query.getParent());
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

    /**
     * UPDATED: Returns the count of UNIQUE children.
     * This prevents the Grid/Tree from reserving space for duplicate entries.
     */
    private int getChildrenSize(Access access){
        if(access != null){
            List<Access> children = access.getChildren();
            // Use LinkedHashSet to get unique count while preserving insertion order.
            if (children != null) {
                return new LinkedHashSet<>(children).size();
            }
            return 0;
        }

        // Root level access ke liye
        List<Access> rootChildren = Access.ROOT.getChildren();
        return new LinkedHashSet<>(rootChildren).size();
    }

    /**
     * UPDATED: Returns a list of UNIQUE children.
     * This is the core fix for UI duplication, as the Vaadin Tree renders based on this list.
     */
    private List<Access> getChildren(Access access){
        if(access != null){
            List<Access> children = access.getChildren();
            // LinkedHashSet ka istemaal karke unique children ki list banayenge,
            // taake insertion order bhi maintain rahe.
            if (children != null) {
                return new ArrayList<>(new LinkedHashSet<>(children));
            }
            return Collections.emptyList();
        }

        // Root level access ke liye
        List<Access> rootChildren = Access.ROOT.getChildren();
        // Access.ROOT ko khud list mein shamil karne ki bajaye uske children ko return karein.
        if (rootChildren != null) {
            return new ArrayList<>(new LinkedHashSet<>(rootChildren));
        }

        return Collections.emptyList(); // Agar ROOT ke children bhi null hain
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