package com.gmail.moeez.spring.ui.views.UserManagement.Roles;

import com.gmail.moeez.spring.Backend.Models.User.Role;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RoleRepositoryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.AccessService;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.MyBitSet;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.server.InputStreamFactory;
import com.vaadin.flow.server.StreamRegistration;
import com.vaadin.flow.server.StreamResource;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.util.*;

public class UserRolePermissionsExcelReport extends FlexBoxLayout {
    protected MyLogger Logger = MyLogger.getLogger(UserRolePermissionsExcelReport.class);

    private RoleRepositoryImplementation roleRepositoryImplementation;
    private UserRepositoryImplementation userRepositoryImplementation;

    public Button createDownloadButtonForUser(UserRepositoryImplementation userRepositoryImplementation, User user){
        this.userRepositoryImplementation = userRepositoryImplementation;

        Button downloadReport = UIUtils.createSmallButton(getTranslation("main.DownloadUserRolesPermissions"));
        downloadReport.setDisableOnClick(true);
        downloadReport.addClickListener(e -> {
            makeExcelFile(user != null ? this.userRepositoryImplementation.findUserRoles(user) : new ArrayList<>());
            downloadReport.setEnabled(true);
        });
        downloadReport.setWidth("250");
        downloadReport.addClassName("custom-primary-button");
        downloadReport.addClassName("list-item");
        downloadReport.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_USER_PERMISSION_REPORT));

        return downloadReport;
    }

    public Button createDownloadButtonGlobalReport(RoleRepositoryImplementation roleRepositoryImplementation){
        this.roleRepositoryImplementation = roleRepositoryImplementation;

        Button downloadReport = UIUtils.createSmallButton(getTranslation("main.DownloadUserRolesPermissions"));

        downloadReport.setDisableOnClick(true);
        downloadReport.addClickListener(e -> {
                makeExcelFile(this.roleRepositoryImplementation.findAll());
                downloadReport.setEnabled(true);
        });
        downloadReport.setWidth("250");
        downloadReport.addClassName("custom-primary-button");
        downloadReport.addClassName("list-item");
        downloadReport.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_USER_ROLE_PERMISSION_REPORT));

        return downloadReport;
    }


    private void makeExcelFile(List<Role> roleList){
        List<Role> rolesList = roleList;
        List<Access> accesses = Arrays.asList(Access.values());

        try {
            Logger.info("Making Excel File For Download (UserRolePermissionsReport) \n");

            XSSFWorkbook workbook = new XSSFWorkbook();

            CellStyle CellStyle = workbook.createCellStyle();
            CellStyle.setFillBackgroundColor(IndexedColors.BLUE_GREY.index);
            CellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
            CellStyle.setAlignment(HorizontalAlignment.CENTER);

            XSSFSheet sheet = workbook.createSheet("grid");

            int rowNum = 0;
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            CellStyle headerCellStyle = workbook.createCellStyle();
            headerCellStyle.setFont(headerFont);
            headerCellStyle.setRotation((short)90);
            // Create a Row

            Row headerRow = sheet.createRow(0);

            Cell productNameCell = sheet.getRow(0).createCell(0);
            //productNameCell.setCellValue("Vaulsys VaulPurse System");
            productNameCell.setCellValue(getTranslation("main.RolePermissionName"));


            productNameCell.setCellStyle(CellStyle);

            Font newFont = productNameCell.getSheet().getWorkbook().createFont();
            newFont.setBold(true);
            newFont.setFontHeightInPoints((short)72);
            newFont.setItalic(false);

            for (Access data : Access.values()) {
                if(!data.equals(Access.ROOT)) {
                    int index = 0;
                    Row row = sheet.createRow(++rowNum);
                    Cell cell = row.createCell(index++);
                    cell.setCellValue(data.getName());
                }
            }

            List<Access> parentList;
            int TailOfAccess = FindTailofAccesses();

            for (int initializer = 0; initializer < rolesList.size() ; initializer++) {

                List<Access> childrenList = new ArrayList<>();

                String roleName = rolesList.get(initializer).getName();
                MyBitSet myBitSet = new MyBitSet(AccessService.getPermissionsBytes(rolesList.get(initializer).getPermissions()));
                Cell cell = headerRow.createCell(initializer + 1 );
                cell.setCellStyle(headerCellStyle);
                cell.setCellValue(roleName);

                boolean isRootOrBasePermissions = checkRootOrBasePermissions(myBitSet);

                for(int iterator = 0; iterator < (accesses.size() - 1); iterator++) {

                    parentList = new ArrayList<>();
                    String accessName = sheet.getRow(iterator + 1).getCell(0).getStringCellValue();
                    String permissionflag = "";

                    if(!isRootOrBasePermissions) {
                        for (Integer bit : myBitSet) {
                            Access access = Access.findByBitNo(bit);

                            if(access != null && access.getChildren() != null && access.getChildren().size() > 0 //&& access.getName().equals(accessName)
                                        ){
                                if(!isBitPresentInList(access,parentList)) {
                                    parentList.add(access);
//                                    childrenList.addAll(access.getChildren());
                                }
                            }

                            if (access != null && (access.getName().equals(accessName) || isAccessParentBitPresentInList(access,parentList))) {
                                permissionflag = "x";
                                break;
                            }
                        }
                    }
                    else {
                        permissionflag = "x";
                    }

                    if(permissionflag.equals("")){
                        if(parentList.size() > 0) {
                           childrenList = getAllChildrensOfAccess(parentList,TailOfAccess);
                        }

                        childrenList = removeDuplicatesFromList(childrenList);

                        if(childrenList.stream()
                                .filter(access1 -> accessName.equals(access1.getName()))
                                .findAny()
                                .isPresent())
                            permissionflag = "x";
                    }

                    sheet.getRow(iterator + 1).createCell(initializer + 1).setCellValue(permissionflag);
                }
            }

            for (int initializer = 0; initializer < rolesList.size(); initializer++) {
                sheet.autoSizeColumn(initializer);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource("RolePermissionsReport.xlsx",  new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());
            secLog(UserAction.DOWNLOAD,roleList);

        }
        catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(UserRolePermissionsReport): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(UserRolePermissionsReport): \n" + ExceptionUtils.getStackTrace(e));
        } catch (Exception e) {
            Logger.error("Error in Downloading File(UserRolePermissionsReport): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private boolean checkRootOrBasePermissions(MyBitSet bitSet){
        boolean isRootOrBasePermission = false;
        for (Integer bit : bitSet) {
            Access access = Access.findByBitNo(bit);
            if (access != null && (access.equals(Access.ROOT) || access.equals(Access.PARENT_NODE))) {
                isRootOrBasePermission = true;
                break;
            }
        }
        return isRootOrBasePermission;
    }

    private boolean isBitPresentInList(Access access, List<Access> parentAccessList){
        boolean isPresentFlag = parentAccessList.stream()
                .filter(access1 -> access.equals(access1))
                .findAny()
                .isPresent();

        return isPresentFlag;
    }

    private boolean isAccessParentBitPresentInList(Access access, List<Access> parentAccessList){
        boolean isPresentFlag = parentAccessList.stream()
                .filter(access1 -> access.getParent().equals(access1))
                .findAny()
                .isPresent();

        return isPresentFlag;
    }

    private List<Access> removeDuplicatesFromList(List<Access> accessList){
        Set<Access> set = new HashSet<>(accessList);
        accessList.clear();
        accessList.addAll(set);

        return accessList;
    }

    private List<Access> getAllChildrensOfAccess(List<Access> accessList, int tailOfAccess){
        List<Access> childrenList = new ArrayList<>();
        childrenList.addAll(accessList);
        int size = accessList.size();
        for(int initializer=0; initializer < tailOfAccess; initializer++){
            for(int iterator = 0 ; iterator < size ; iterator++){
                    if (childrenList.get(iterator).getChildren() != null && childrenList.get(iterator).getChildren().size() > 0) {
                        childrenList.addAll(childrenList.get(iterator).getChildren());
                    }
            }
            size = childrenList.size();
        }
        return childrenList;
    }


    private int FindTailofAccesses(){
        List<Access> accessList = Arrays.asList(Access.values());
        int accessTail = 0;
        Access access;
        for(int iterator=0 ; iterator < accessList.size() ; iterator++) {
            access = accessList.get(iterator);
            if (access != null && !access.equals(Access.ROOT)) {
                int count = 0;
                while (true) {
                    if (access.getParent() != null && access.getParent().equals(Access.ROOT)) {
                        if (count > accessTail) {
                            accessTail = count;
                        }
                        break;
                    }
                    else {
                        count = count + 1;
                        access = access.getParent();
                    }
                }
            }
        }
        return accessTail;
    }

//    private int[] getBitArrayFromPermissionsBitsAndMapWithAccess(MyBitSet bitSet){
//        int accessSize = Access.values().length;
//        int[] permissions = new int[(accessSize)];
//        for(int i=0 ; i < accessSize ; i++){
//            permissions[i] = -1;
//        }
//
//        for(Integer bit : bitSet.getBits()){
//            if(accessSize > bit) {
//                permissions[bit] = bit;
//            }
//        }
//        return permissions;
//    }

//    private void makeExcelFile(Role role) {
//        try {
//            Logger.info("Making Excel File For Download Grid(RolePermissionsExcelReport)");
//
//            List<Role> rolesList = new ArrayList<>();
//
//            MyBitSet myBitSet = new MyBitSet();
////            Access access;
//
//            List<Access> parentsAccessList = new ArrayList<>();
//                if(role != null){
//                    rolesList.add(role);
//                }
//            XSSFWorkbook workbook = new XSSFWorkbook();
//
//            XSSFSheet sheet = workbook.createSheet("Role Permissions");
//
//            int rowNum = 1;
//            Font headerFont = workbook.createFont();
//            headerFont.setBold(true);
//            CellStyle headerCellStyle = workbook.createCellStyle();
//            headerCellStyle.setFont(headerFont);
//            headerCellStyle.setBorderBottom(BorderStyle.MEDIUM);
//            headerCellStyle.setBorderTop(BorderStyle.MEDIUM);
//            headerCellStyle.setBorderLeft(BorderStyle.MEDIUM);
//            headerCellStyle.setBorderRight(BorderStyle.MEDIUM);
//            headerCellStyle.setFillForegroundColor(IndexedColors.BRIGHT_GREEN1.index);
//            // and solid fill pattern produces solid grey cell fill
//            headerCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
//            // Create a Row
//
//            Row roleheaderRow = sheet.createRow(rowNum);
//
//            String[] roleColumnHeading = {
//                    getTranslation("main.Roles"),
//            };
//
//            for (int initializer = 0; initializer < roleColumnHeading.length; initializer++) {
//                sheet.autoSizeColumn(initializer);
//                Cell cell = roleheaderRow.createCell(initializer);
//                cell.setCellValue(roleColumnHeading[initializer]);
//                cell.setCellStyle(headerCellStyle);
//            }
//
//            String[] rolesHeaderColumns = {
//                    getTranslation("Role.roleName"),
//                    getTranslation("Role.status"),
//                    getTranslation("Role.creatorUser"),
//            };
//
//            Row rolesHeaderRow = sheet.createRow(rowNum +=2);
//
//            for (int initializer = 0; initializer < rolesHeaderColumns.length; initializer++) {
//                sheet.autoSizeColumn(initializer);
//                Cell cell = rolesHeaderRow.createCell(initializer);
//                cell.setCellValue(rolesHeaderColumns[initializer]);
//                cell.setCellStyle(headerCellStyle);
//            }
//
//            List<Access> childList = new ArrayList<>();
//            List<Access> othersAccessList = new ArrayList<>();
//
//            int index = 0;
//            Row row;
//
//            for(Role roles : rolesList) {
//                if(roles != null) {
//                    myBitSet = new MyBitSet(AccessService.getPermissionsBytes(role.getPermissions()));
//                    if (myBitSet != null) {
//                        for(Integer roleByteInInteger : myBitSet.getBits()) {
//                            Access access1 = Access.findByBitNo(roleByteInInteger);
////                            if(access1 != null && access1.getParent() != null && access1.getParent().equals(Access.PARENT_NODE)){
////                                parentsAccessList.add(access1);
////                            }
////                            else{
////                                othersAccessList.add(access1);
////                            }
//                            if(access1 != null && access1.getChildren().size() > 0){
//
//                                parentsAccessList.add(access1);
//                            }
//                            else if(access1 != null && !checkParentBitPresentInMyBitSet(access1.getParent().getBitNo(),myBitSet) && access1.getChildren().size() == 0){
//                                othersAccessList.add(access1);
//                            }
//                        }
//                    }
//
//                    index = 0;
//                    row = sheet.createRow(++rowNum);
//                    row.createCell(index++).setCellValue(role.getName() != null ? role.getName() : "NA");
//                    row.createCell(index++).setCellValue(role.getStatus() != null ? getTranslation(EnumCaptions.ActiveInactiveEnum.valueOfKey(role.getStatus()).getName()) : "NA");
//                    row.createCell(index++).setCellValue(role.getCreatorUser() != null ? role.getCreatorUser().getUsername() : "NA");
//                }
//            }
//
//            Row permissionsheaderRow = sheet.createRow(rowNum +=2);
//
//            String[] permissionsColumnHeading = {
//                    "Role Permissions",
//            };
//
//            for (int initializer = 0; initializer < permissionsColumnHeading.length; initializer++) {
//                sheet.autoSizeColumn(initializer);
//                Cell cell = permissionsheaderRow.createCell(initializer);
//                cell.setCellValue(permissionsColumnHeading[initializer]);
//                cell.setCellStyle(headerCellStyle);
//
//            }
//
//            String[] nodeColumns = {
////                    getTranslation("Role.roleName"),
//                    "First Node",
//                    "Second Node",
//                    "Third Node",
//                    "Fourth Node",
//                    "Fifth Node",
//                    "Sixth Node",
//                    "Seventh Node",
//                    "Eighth Node",
//                    "Ninth Node",
//                    "Tenth Node"
//            };
//
//            Row nodesHeaderRow = sheet.createRow(rowNum+=2);
//
//            for (int initializer = 0; initializer < nodeColumns.length; initializer++) {
//                sheet.autoSizeColumn(initializer);
//                Cell cell2 = nodesHeaderRow.createCell(initializer);
//                cell2.setCellValue(nodeColumns[initializer]);
//                cell2.setCellStyle(headerCellStyle);
//            }
//
//            List<Access> myDataListTemp = new ArrayList<>();
//            List<Access> myDataListFinal = new ArrayList<>();
////            for(;;){
////                List<Access> tempList = new ArrayList<>();
////                boolean breakFlag = false;
////                for(Access parentAccess : parentsAccessList){
////                    if(parentAccess != null && parentAccess.getChildren().size() > 0){
////                        if (!checkIfAlreadyPresentInList(myDataListTemp, parentAccess)) {
////                            myDataListTemp.add(parentAccess);
////                        }
////                        myDataListTemp.addAll(Access.findByBitNo(parentAccess.getBitNo()).getChildren());
////                    }
////                    if(parentAccess.getChildren().size() == 0){
////                        breakFlag = true;
////                        break;
////                    }
////                }
////                if(breakFlag){
////                    break;
////                }
////            }
//            for(Access parentAccess : parentsAccessList){
//                if(parentAccess != null){
//                    if(Access.findByBitNo(parentAccess.getBitNo()).getChildren().size() > 0){
////                        if (!checkIfAlreadyPresentInList(myDataListTemp, parentAccess)) {
//                            myDataListTemp.add(parentAccess);
////                        }
////                        for(Integer bitSet : myBitSet.getBits()) {
////                            if (parentAccess.getBitNo().equals(bitSet)) {
//                                myDataListTemp.addAll(Access.findByBitNo(parentAccess.getBitNo()).getChildren());
////                            }
////                        }
//                    }
//                }
//            }
//
//            for(Access parentAccess : myDataListTemp) {
//                if (parentAccess != null) {
//                    if (Access.findByBitNo(parentAccess.getBitNo()).getChildren().size() > 0) {
////                        if (!checkIfAlreadyPresentInList(myDataListFinal, parentAccess)) {
//                            myDataListFinal.add(parentAccess);
////                        }
////                        for (Integer bitSet : myBitSet.getBits()) {
////                            if (parentAccess.getBitNo().equals(bitSet)) {
//                        myDataListFinal.addAll(Access.findByBitNo(parentAccess.getBitNo()).getChildren());
////                            }
////                        }
//                    }
//                }
//            }
//
////            for(Access parentAccess : myDataListTemp2) {
////                if (parentAccess != null) {
////                    if (Access.findByBitNo(parentAccess.getBitNo()).getChildren().size() > 0) {
////                        if (!checkIfAlreadyPresentInList(myDataListFinal, parentAccess)) {
////                            myDataListFinal.add(parentAccess);
////                        }
//////                        for (Integer bitSet : myBitSet.getBits()) {
//////                            if (parentAccess.getBitNo().equals(bitSet)) {
////                                myDataListFinal.addAll(Access.findByBitNo(parentAccess.getBitNo()).getChildren());
//////                            }
//////                        }
////                    }
////                }
////            }
//
//            for(Access access1 : othersAccessList){
//                if(access1 != null){
//                    if(access1.getParent() != null && access1.getChildren().size() == 0) {
//                        if (!checkIfAlreadyPresentInList(childList, access1.getParent())) {
//                            childList.add(access1.getParent());
//                        }
//                        childList.add(access1);
//                    }
//                }
//            }
//
//            myDataListFinal.addAll(childList);
//
//
//                row = sheet.createRow(++rowNum);
//                row.createCell(0).setCellValue("root");
//                row = sheet.createRow(++rowNum);
//                row.createCell(1).setCellValue("Illicocash Permssions");
//
//            for(Access access1 : myDataListFinal) {
//                if(!access1.equals(Access.ROOT)){
//                    if(!access1.equals(Access.PARENT_NODE)) {
//                        if (access1 != null) {
//                            row = sheet.createRow(++rowNum);
//                            row.createCell(findNodeNumberUptoRoot(access1)).setCellValue(access1.getName() != null ? access1.getName() : "NA");
////                        if (access1.getParent() != null && access1.getParent().equals(Access.ROOT)) {
////                            row.createCell(2).setCellValue(access1.getName() != null ? access1.getName() : "NA");
////                        } else if (access1.getParent() != null && access1.getParent().getParent() != null && access1.getParent().getParent().equals(Access.ROOT)) {
////                            row.createCell(3).setCellValue(access1.getName() != null ? access1.getName() : "NA");
////                        } else if (access1.getParent() != null && access1.getParent().getParent() != null && access1.getParent().getParent().getParent() != null && access1.getParent().getParent().getParent().equals(Access.ROOT)) {
////                            row.createCell(4).setCellValue(access1.getName() != null ? access1.getName() : "NA");
////                        } else if (access1.getParent() != null && access1.getParent().getParent() != null && access1.getParent().getParent().getParent().getParent() != null && access1.getParent().getParent().getParent().getParent() != null && access1.getParent().getParent().getParent().getParent().equals(Access.ROOT)) {
////                            row.createCell(5).setCellValue(access1.getName() != null ? access1.getName() : "NA");
////                        }else if (access1.getParent() != null && access1.getParent().getParent() != null && access1.getParent().getParent().getParent() != null && access1.getParent().getParent().getParent().getParent() != null && access1.getParent().getParent().getParent().getParent().getParent() != null && access1.getParent().getParent().getParent().getParent().getParent().equals(Access.ROOT)) {
////                            row.createCell(6).setCellValue(access1.getName() != null ? access1.getName() : "NA");
////                        }
//                        }
//                    }
//                }
//            }
//
//            for (int initializer = 0; initializer < nodeColumns.length; initializer++) {
//                sheet.autoSizeColumn(initializer);
//            }
//
//            byte[] bytes = convertToByteArray(workbook);
//            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
//                    new StreamResource("RolesPermissions.xlsx",  new InputStreamFactory() {
//                        @Override
//                        public InputStream createInputStream() {
//                            return new ByteArrayInputStream(bytes);
//                        }
//                    })
//            );
//            UI.getCurrent().getPage().setLocation(registration.getResourceUri());
//
//        }
//        catch (FileNotFoundException e) {
//            Logger.error("Error in Downloading File(RolePermissionsExcelReport): \n" + ExceptionUtils.getStackTrace(e));
//        } catch (IOException e) {
//            Logger.error("Error in Downloading File(RolePermissionsExcelReport): \n" + ExceptionUtils.getStackTrace(e));
//        }
//        catch (Exception e) {
//            Logger.error("Error in Downloading File(RolePermissionsExcelReport): \n" + ExceptionUtils.getStackTrace(e));
//        }
//    }

//    private int findNumberOfNodesOfAccess(){
//        int countNodes = 0;
//        for(Access access1 : Access.values()){
//                if(access1.getChildren().size() > 0){
//                    countNodes = countNodes + 1;
//                }
//        }
//
//        return 0;
//    }

//    private boolean checkParentBitPresentInMyBitSet(Integer bitno, MyBitSet myBitSet){
//        boolean flag = false;
//        for(Integer i : myBitSet){
//             if(i == bitno){
//                 flag = true;
//                 break;
//             }
//         }
//        return flag;
//    }


//    private boolean checkIfAlreadyPresentInList(List<Access> accessList, Access accessElement){
//        boolean flag = false;
//        for(Access access : accessList){
//                if(access != null && accessElement != null){
//                    if(access.equals(accessElement)){
//                        flag = true;
//                    }
//                }
//            }
//        return flag;
//    }

//    private int findNodeNumberUptoRoot(Access access){
//        int countNode = 0;
//        Access access1 = access;
//        for (;;){
//            if(access1.equals(Access.ROOT)){
//                break;
//            }
//            access1 = access1.getParent();
//            countNode +=1;
//        }
//        return countNode;
//    }

    private byte[] convertToByteArray(XSSFWorkbook workbook) throws Exception{
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try {
            workbook.write(bos);
        }
        //Very important , never remove or never not use
        finally {
            bos.close();
        }
        return bos.toByteArray();
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}
