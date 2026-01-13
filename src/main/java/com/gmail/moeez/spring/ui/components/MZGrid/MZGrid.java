package com.gmail.moeez.spring.ui.components.MZGrid;

import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.FontWeight;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BorderRadius;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.server.StreamRegistration;
import com.vaadin.flow.server.StreamResource;
import com.vaadin.flow.server.VaadinSession;
import org.vaadin.haijian.Exporter;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
import com.vaadin.flow.component.notification.Notification;

import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Stream;


import java.io.ByteArrayInputStream;
import java.util.function.Supplier;
import java.io.InputStream;

@CssImport(value = "./styles/styles.css")
public class MZGrid extends FlexBoxLayout{
    private PaginatedGrid grid;
    private Integer PageSize = 10;
    private TextField numberOfRecordsInput;
    public Button DownloadExcelFileButton;
    private FlexBoxLayout TableHeader;
    private FlexBoxLayout MZGridWithHeader = new FlexBoxLayout();
    private FlexBoxLayout NoRecordsBox = new FlexBoxLayout();
    private ConfigurableFilterDataProvider dataProvider;
    private String excelFileName = "grid";

    public MZGrid(Component... components) {
        super(components);
    }

    public MZGrid(PaginatedGrid grid, Component... components) {
        super(components);
        this.grid = grid;
        makeMZGridComponent();
    }

    public MZGrid(PaginatedGrid grid, Integer pageSize, Component... components) {
        super(components);
        this.grid = grid;
        this.PageSize = pageSize;
        makeMZGridComponent();
    }

    public void makeMZGridComponent(PaginatedGrid grid, Integer pageSize){
        this.grid = grid;
        this.PageSize = pageSize;
        makeNumberOfRecordsInput();
        makeDownloadExcelFileButton();
        makeTableHeader();
        makeGridProperties();
        makeMZGridWithHeader();
        makeNoRecords();

        this.setFlexDirection(FlexDirection.COLUMN);
        add(this.MZGridWithHeader, this.NoRecordsBox);
    }

    public void makeMZGridComponent(){
        makeNumberOfRecordsInput();
        makeDownloadExcelFileButton();
        makeTableHeader();
        makeGridProperties();
        makeMZGridWithHeader();
        makeNoRecords();

        this.setFlexDirection(FlexDirection.COLUMN);
        add(this.MZGridWithHeader, this.NoRecordsBox);
    }


    public TextField makeNumberOfRecordsInput() {
        this.numberOfRecordsInput = new TextField();
        final int MAX_RECORDS = 100;

        this.numberOfRecordsInput.addKeyPressListener(Key.ENTER, e -> {
            if (this.numberOfRecordsInput.getValue().isEmpty()) {
                this.grid.setPageSize(this.PageSize);
            } else {
                try {
                    int newPageSize = Integer.parseInt(this.numberOfRecordsInput.getValue());
                    if (newPageSize > MAX_RECORDS) {

                        this.numberOfRecordsInput.getElement().getStyle().set("border", "2px solid red");
                        Notification.show("You can enter a maximum of " + MAX_RECORDS + " records at once. Please reduce the number of records.",
                                3000,
                                Notification.Position.MIDDLE);
                        this.numberOfRecordsInput.setValue(String.valueOf(this.PageSize));

                    } else {

                        this.grid.setPageSize(newPageSize);
                        this.numberOfRecordsInput.getElement().getStyle().set("border", "");
                    }

                } catch (NumberFormatException ex) {
                    Notification.show("Invalid input format. Please enter only numbers.", 3000, Notification.Position.MIDDLE);
                }
            }

            this.grid.getDataProvider().refreshAll();
        });


        this.numberOfRecordsInput.setPattern("^(\\d+)(?:\\.(\\d{1,2}))?$");
        this.numberOfRecordsInput.setPlaceholder("No. of Records");
        UIUtils.setFontWeight(FontWeight._200, this.numberOfRecordsInput);
        UIUtils.setMaxWidth("135px", this.numberOfRecordsInput);

        return this.numberOfRecordsInput;
    }


    public Button makeDownloadExcelFileButton() {
        this.DownloadExcelFileButton = UIUtils.createTertiaryInlineButton(VaadinIcon.DOWNLOAD);
        this.DownloadExcelFileButton.setDisableOnClick(true);
        this.DownloadExcelFileButton.addClickListener(e -> {
            try {

                final StreamResource resource = new StreamResource(this.excelFileName + ".xlsx", Exporter.exportAsExcel(this.grid));
                final StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(resource);
                UI.getCurrent().getPage().setLocation(registration.getResourceUri());
            }catch(Exception e1){
                e1.printStackTrace();
            }
        });
        UIUtils.setTextColor("var(--default-primary-color)", this.DownloadExcelFileButton);
        this.DownloadExcelFileButton.setText(getTranslation("main.ExportGridasExcel"));
        return this.DownloadExcelFileButton;
    }


    public FlexBoxLayout makeTableHeader() {
        this.TableHeader = new FlexBoxLayout(this.numberOfRecordsInput, this.DownloadExcelFileButton);
        this.TableHeader.setAlignItems(FlexComponent.Alignment.BASELINE);
        this.TableHeader.setAlignSelf(FlexComponent.Alignment.END);
        this.TableHeader.setFlexDirection(FlexDirection.ROW);
        this.TableHeader.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);
        this.TableHeader.setPadding(Horizontal.L, Vertical.S);
        this.TableHeader.setBorderRadius(BorderRadius.M);
        this.TableHeader.setBackgroundColor("white");
        return this.TableHeader;
    }

    public void makeGridProperties(){
//        "no-border", "no-row-borders","row-stripes"

        //I have hardcoded page size in Angular JS File
//        this.grid.setPaginatorSize(this.PageSize);
        this.grid.setPageSize(this.PageSize);
        this.grid.addThemeNames("no-border","row-stripes");
        this.grid.setMultiSort(true);
        this.grid.setRowsDraggable(true);
        this.grid.setColumnReorderingAllowed(true);
        this.grid.setHeightByRows(true);
//        this.grid.addSortListener(e -> {
//            this.grid.getDataProvider().refreshAll();
//        });
    }

    public FlexBoxLayout makeMZGridWithHeader(){
        this.MZGridWithHeader = new FlexBoxLayout(this.TableHeader, this.grid);
        this.MZGridWithHeader.setMaxWidth(this.grid.getMaxWidth());
        this.MZGridWithHeader.setFlexDirection(FlexDirection.COLUMN);
        this.MZGridWithHeader.setBorderRadius(BorderRadius.M);
        return this.MZGridWithHeader;
    }

    /*
    Background: White
    Text Color: Application Primary Color
     */
    public FlexBoxLayout makeNoRecords(){
        Button noRecordsButton = UIUtils.createTertiaryInlineButton(getTranslation("main.NoRecordFound"), VaadinIcon.CLOSE_CIRCLE);
        UIUtils.setTextColor("var(--default-primary-color)", noRecordsButton);
        this.NoRecordsBox = new FlexBoxLayout(noRecordsButton);
        this.NoRecordsBox.setAlignItems(FlexComponent.Alignment.BASELINE);
        this.NoRecordsBox.setAlignSelf(FlexComponent.Alignment.END);
        this.NoRecordsBox.setFlexDirection(FlexDirection.ROW);
        this.NoRecordsBox.setJustifyContentMode(JustifyContentMode.CENTER);
        this.NoRecordsBox.setPadding(Horizontal.L, Vertical.S);
        this.NoRecordsBox.setBorderRadius(BorderRadius.M);
        UIUtils.setBorderRadius(BorderRadius.S, this.NoRecordsBox);
        UIUtils.setBackgroundColor("white", this.NoRecordsBox);
        this.NoRecordsBox.setVisible(false);
        return this.NoRecordsBox;
    }


    /*
    Background: Application Primary Color
    Text Color: Black/White
     */
//    public FlexBoxLayout makeNoRecords(){
//        Button noRecordsButton = UIUtils.createTertiaryInlineButton(getTranslation("main.NoRecordFound"), VaadinIcon.CLOSE_CIRCLE);
////        UIUtils.setTextColor("var(--default-font-primary-color)", noRecordsButton);
//        UIUtils.setTextColor("white", noRecordsButton);
//        this.NoRecordsBox = new FlexBoxLayout(noRecordsButton);
//        this.NoRecordsBox.setAlignItems(FlexComponent.Alignment.BASELINE);
//        this.NoRecordsBox.setAlignSelf(FlexComponent.Alignment.END);
//        this.NoRecordsBox.setFlexDirection(FlexDirection.ROW);
//        this.NoRecordsBox.setJustifyContentMode(JustifyContentMode.CENTER);
//        this.NoRecordsBox.setPadding(Horizontal.L, Vertical.S);
//        this.NoRecordsBox.setBorderRadius(BorderRadius.M);
//        UIUtils.setBorderRadius(BorderRadius.S, this.NoRecordsBox);
//        UIUtils.setBackgroundColor("var(--default-primary-color)", this.NoRecordsBox);
//        this.NoRecordsBox.setVisible(false);
//        return this.NoRecordsBox;
//    }

    /*
    Note: Make This Method should be available on every VIEW that has a DataProvider to update the grid
     */
    public void updateGrid(List list){
        if(list.size()>0) {
            this.MZGridWithHeader.setVisible(true);
            this.NoRecordsBox.setVisible(false);
        }

        if(!(list.size() > 0) && MZGridWithHeader != null){
            this.MZGridWithHeader.setVisible(false);
            this.NoRecordsBox.setVisible(true);
        }
    }

    public void updateGrid(Integer listSize){
        if(listSize>0) {
            this.MZGridWithHeader.setVisible(true);
            this.NoRecordsBox.setVisible(false);
        }

        if(!(listSize > 0) && MZGridWithHeader != null){
            this.MZGridWithHeader.setVisible(false);
            this.NoRecordsBox.setVisible(true);
        }
    }


    public void resetNumberOfRecordsInput() {
        if (this.numberOfRecordsInput != null) {
            this.numberOfRecordsInput.setValue("");
            this.numberOfRecordsInput.getElement().getStyle().set("border", "");
            // Optional: Agar default page size wapis set karna ho toh
            // this.grid.setPageSize(this.PageSize);
        }
    }
    public PaginatedGrid getGrid() {
        return grid;
    }

    public void setGrid(PaginatedGrid grid) {
        this.grid = grid;
    }

    public Integer getPageSize() {
        return PageSize;
    }

    public void setPageSize(Integer pageSize) {
        PageSize = pageSize;
    }

    public TextField getNumberOfRecordsInput() {
        return numberOfRecordsInput;
    }

    public void setNumberOfRecordsInput(TextField numberOfRecordsInput) {
        this.numberOfRecordsInput = numberOfRecordsInput;
    }

    public Button getDownloadExcelFileButton() {
        return DownloadExcelFileButton;
    }

    public void setDownloadExcelFileButton(Button downloadExcelFileButton) {
        DownloadExcelFileButton = downloadExcelFileButton;
    }

    public FlexBoxLayout getTableHeader() {
        return TableHeader;
    }

    public void setTableHeader(FlexBoxLayout tableHeader) {
        TableHeader = tableHeader;
    }

    public FlexBoxLayout getMZGridWithHeader() {
        return MZGridWithHeader;
    }

    public void setMZGridWithHeader(FlexBoxLayout MZGridWithHeader) {
        this.MZGridWithHeader = MZGridWithHeader;
    }

    public FlexBoxLayout getNoRecordsBox() {
        return NoRecordsBox;
    }

    public void setNoRecordsBox(FlexBoxLayout noRecordsBox) {
        NoRecordsBox = noRecordsBox;
    }

    public ConfigurableFilterDataProvider getDataProvider() {
        return dataProvider;
    }

    public void setDataProviderAndUpdateGrid(ConfigurableFilterDataProvider dataProvider) {
        this.dataProvider = dataProvider;
        if(this.grid != null) {
            this.grid.setDataProvider(this.dataProvider);
        }
    }

    public void setExcelFileName(String excelFileName) {
        this.excelFileName = excelFileName;
    }

    public String getExcelFileName() {
        return excelFileName;
    }


    /// /Added By Samreen koondhar 04/11/2025//////////start
    public void downloadAllAsExcel(
            String excelFileName,
            Supplier<InputStream> excelGeneratorSupplier
    ) {
        try {

            StreamResource streamResource = new StreamResource(excelFileName + "_All_Records.xlsx", () -> {
                try {
                    return excelGeneratorSupplier.get();
                } catch (Exception e) {
                    e.printStackTrace();
                    return new ByteArrayInputStream(new byte[0]);
                }
            });

            final StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(streamResource);
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        } catch (Exception e) {
            e.printStackTrace();
            Notification.show(getTranslation("main.DownloadErrorOccurred"), 3000, Notification.Position.BOTTOM_END);
        }
    }

    /// //end //

}