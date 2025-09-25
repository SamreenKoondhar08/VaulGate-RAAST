package com.gmail.moeez.spring.ui.views.AdvertisementConfig;

import com.gmail.moeez.spring.Backend.GeneralDataProviders.CMSProductDataProvider;
import com.gmail.moeez.spring.Backend.Models.AdvertisementConfiguration.AdvertisementConfig;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSProduct;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.AdvertisementConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSProductImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.ListItem;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.BoxShadowBorders;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BorderRadius;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.gmail.moeez.spring.ui.util.css.WhiteSpace;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.FileData;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;
import com.vaadin.flow.component.upload.receivers.MultiFileMemoryBuffer;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Created by Dawood on 4/3/2020.
 */
public class AdvertisementConfigAddEditForm extends FormLayout {

    private MyLogger Logger = MyLogger.getLogger(AdvertisementConfigAddEditForm.class);
    private ConfigurableFilterDataProvider<AdvertisementConfig, Void, AdvertisementConfigFilter> dp;
    private Notification notification;
    private AdvertisementConfigImplementation advertisementConfigImplementation;
    private CMSProductImplementation cmsProductImplementation;
    private AdvertisementConfig advertisementConfig;

    private Binder<AdvertisementConfig> binder = new Binder<>(AdvertisementConfig.class);
    private DetailsDrawer detailsDrawer;
    private Boolean hasId;


    private Button save;
    private Button cancel;

    ComboBox<EnumCaptions.AdvertisementCategoryEnum> categoryComboBox = new ComboBox();
    ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox();
    ComboBox<EnumCaptions.AdvertisementTypeEnum> advertisementTypeEnumComboBox = new ComboBox();
    TextField age = new TextField();
//    ComboBox<CMSProduct> productComboBox = new ComboBox<>();
    MemoryBuffer buffer = new MemoryBuffer();
    Upload upload = new Upload(buffer);

    MemoryBuffer bufferSecond = new MemoryBuffer();
    Upload uploadSecond = new Upload(bufferSecond);

    MemoryBuffer bufferThird = new MemoryBuffer();
    Upload uploadthird = new Upload(bufferThird);

    public AdvertisementConfigAddEditForm(AdvertisementConfig advertisementConfig, AdvertisementConfigImplementation advertisementConfigImplementation,
            CMSProductImplementation cmsProductImplementation) {
        this.advertisementConfig = advertisementConfig;
        this.advertisementConfigImplementation = advertisementConfigImplementation;
        this.cmsProductImplementation = cmsProductImplementation;
        this.hasId = this.advertisementConfig.getId() != null ? true : false;
        this.detailsDrawer = detailsDrawer;
        this.notification = new Notification();

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields(){
        customerTypeEnumComboBox.setItems(EnumCaptions.CustomerTypeEnum.listOfValues());
        customerTypeEnumComboBox.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
        customerTypeEnumComboBox.setClearButtonVisible(true);
        customerTypeEnumComboBox.setPlaceholder(getTranslation("AdvertisementConfig.CustomerType"));

        categoryComboBox.setItems(EnumCaptions.AdvertisementCategoryEnum.listOfValues());
        categoryComboBox.setItemLabelGenerator(advertisementCategoryEnum -> getTranslation(advertisementCategoryEnum.getName()));
        categoryComboBox.setClearButtonVisible(true);
        categoryComboBox.setPlaceholder(getTranslation("AdvertisementConfig.Category"));

        advertisementTypeEnumComboBox.setItems(EnumCaptions.AdvertisementTypeEnum.listOfValues());
        advertisementTypeEnumComboBox.setItemLabelGenerator(advertisementTypeEnum -> getTranslation(advertisementTypeEnum.getName()));
        advertisementTypeEnumComboBox.setClearButtonVisible(true);
        advertisementTypeEnumComboBox.setPlaceholder(getTranslation("AdvertisementConfig.AdvertisementType"));

//        productComboBox.setDataProvider(getCMSProducts());
//        productComboBox.setItemLabelGenerator(cmsProduct -> cmsProduct.getPRODUCT_NAME().toString());
//        productComboBox.setClearButtonVisible(true);
//        productComboBox.setPlaceholder(getTranslation("AdvertisementConfig.Product"));


        upload.setAutoUpload(true);
        upload.setMaxFileSize(512000);
        upload.setMaxFiles(1);

        uploadSecond.setAutoUpload(true);
        uploadSecond.setMaxFileSize(512000);
        uploadSecond.setMaxFiles(1);

        uploadthird.setAutoUpload(true);
        uploadthird.setMaxFileSize(512000);
        uploadthird.setMaxFiles(1);


        upload.addSucceededListener(event -> {
            try {
                if(	!(buffer.getFileName().substring(
                        buffer.getFileName().lastIndexOf("."),
                        buffer.getFileName().length())
                        .equals(".jpg") ? true : false)

                        && !(buffer.getFileName().substring(
                        buffer.getFileName().lastIndexOf("."),
                        buffer.getFileName().length())
                        .equals(".jpeg") ? true : false)
                        ){
                    Notification.show(getTranslation("MyProfile.NotJpgJpegFile") , 10000, Notification.Position.BOTTOM_END);
                }
            } catch (Exception ex) {
                Logger.error("Upload Profile Picture Error", ex);
                ex.printStackTrace();
            }
        });
        upload.addClassName("custom-upload-button");

        uploadSecond.addSucceededListener(event -> {
            try {
                if(	!(bufferSecond.getFileName().substring(
                        bufferSecond.getFileName().lastIndexOf("."),
                        bufferSecond.getFileName().length())
                        .equals(".jpg") ? true : false)

                        && !(bufferSecond.getFileName().substring(
                        bufferSecond.getFileName().lastIndexOf("."),
                        bufferSecond.getFileName().length())
                        .equals(".jpeg") ? true : false)
                        ){
                    Notification.show(getTranslation("MyProfile.NotJpgJpegFile") , 10000, Notification.Position.BOTTOM_END);
                }
            } catch (Exception ex) {
                Logger.error("Upload Profile Picture Error", ex);
                ex.printStackTrace();
            }
        });
        uploadSecond.addClassName("custom-upload-button");

        uploadthird.addSucceededListener(event -> {
            try {
                if(	!(bufferThird.getFileName().substring(
                        bufferThird.getFileName().lastIndexOf("."),
                        bufferThird.getFileName().length())
                        .equals(".jpg") ? true : false)

                        && !(bufferThird.getFileName().substring(
                        bufferThird.getFileName().lastIndexOf("."),
                        bufferThird.getFileName().length())
                        .equals(".jpeg") ? true : false)
                        ){
                    Notification.show(getTranslation("MyProfile.NotJpgJpegFile") , 10000, Notification.Position.BOTTOM_END);
                }
            } catch (Exception ex) {
                Logger.error("Upload Profile Picture Error", ex);
                ex.printStackTrace();
            }
        });
        uploadthird.addClassName("custom-upload-button");

    }

    private void initiateBinder(){

        this.binder.forField(age)
                .withValidator(age -> age != null && !age.equals("") ,"Kindly provide age ")
                .bind(AdvertisementConfig::getAge, AdvertisementConfig::setAge);

        this.binder.forField(customerTypeEnumComboBox)
                .withValidator(customerTypeEnumComboBox -> customerTypeEnumComboBox != null && customerTypeEnumComboBox.getKey() != null && !customerTypeEnumComboBox.getKey().equals("")  ,"Kindly provide customer type ")
                .bind(customerEnum -> EnumCaptions.CustomerTypeEnum.valueOfKey(customerEnum.getCustomerType())
                        ,(customer,customerType) -> customer.setCustomerType(customerType != null ? customerType.getKey() : ""));

        this.binder.forField(categoryComboBox)
                .withValidator(categoryComboBox -> categoryComboBox != null && categoryComboBox.getKey() != null && !categoryComboBox.getKey().equals("")  ,"Kindly provide category ")
                .bind(categoryEnum -> EnumCaptions.AdvertisementCategoryEnum.valueOfKey(categoryEnum.getCategory())
                        ,(entity,categoryEnum) -> entity.setCategory(categoryEnum != null ? categoryEnum.getKey() : ""));

        this.binder.forField(advertisementTypeEnumComboBox)
                .withValidator(advertisementTypeComboBox -> advertisementTypeComboBox != null && advertisementTypeComboBox.getKey() != null && !advertisementTypeComboBox.getKey().equals("")  ,"Kindly provide advertisement type ")
                .bind(advertisementEnum -> EnumCaptions.AdvertisementTypeEnum.valueOfKey(advertisementEnum.getAdvertisementType())
                        ,(entity,advertisementTypeEnum) -> entity.setAdvertisementType(advertisementTypeEnum != null ? advertisementTypeEnum.getKey() : ""));

//        this.binder.forField(productComboBox)
//                .withValidator(cmsProduct -> cmsProduct != null ,"kindly provide product")
//                .bind(AdvertisementConfig::getProduct,AdvertisementConfig::setProduct);

        this.binder.readBean(this.advertisementConfig);
    }

    private void initiateForm(){
        this.addClassNames(LumoStyles.Padding.Bottom.XL,
                LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.M);
        this.setResponsiveSteps(
                new FormLayout.ResponsiveStep("0", 1,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("600px", 2,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("1024px", 4,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP));

        this.addFormItem(categoryComboBox, getTranslation("AdvertisementConfig.Category"));
        this.addFormItem(customerTypeEnumComboBox, getTranslation("AdvertisementConfig.CustomerType"));
        this.addFormItem(age, getTranslation("AdvertisementConfig.Age"));
        this.addFormItem(advertisementTypeEnumComboBox, getTranslation("AdvertisementConfig.AdvertisementType"));
//        this.addFormItem(productComboBox, getTranslation("AdvertisementConfig.Product"));
        this.addFormItem(upload, getTranslation("AdvertisementConfig.FirstAdvertisement"));
        this.addFormItem(uploadSecond, getTranslation("AdvertisementConfig.SecondAdvertisement"));
        this.addFormItem(uploadthird, getTranslation("AdvertisementConfig.ThirdAdvertisement"));

        save = UIUtils.createPrimaryButton(getTranslation("main.Save"));
        save.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        save.setDisableOnClick(true);
      
        save.addClickListener(e ->
        {
            try {

                Logger.info("The svae button is pressed \n");
                if (this.binder.isValid()) {
                    if(buffer.getFileData() != null) {
                        if (!(buffer.getFileName().substring(
                                buffer.getFileName().lastIndexOf("."),
                                buffer.getFileName().length())
                                .equals(".jpg") ? true : false)

                                && !(buffer.getFileName().substring(
                                buffer.getFileName().lastIndexOf("."),
                                buffer.getFileName().length())
                                .equals(".jpeg") ? true : false)) {
                            return;
                        } else {
                            if (this.advertisementConfig.getAdvertisementFirstImage() == null || buffer.getFileData() != null) {
                                this.advertisementConfig.setAdvertisementFirstImage(convertStreamToString(buffer.getInputStream()));
                            }
                        }
                    }
                    if(bufferSecond.getFileData() != null) {
                        if (!(bufferSecond.getFileName().substring(
                                bufferSecond.getFileName().lastIndexOf("."),
                                bufferSecond.getFileName().length())
                                .equals(".jpg") ? true : false)

                                && !(bufferSecond.getFileName().substring(
                                bufferSecond.getFileName().lastIndexOf("."),
                                bufferSecond.getFileName().length())
                                .equals(".jpeg") ? true : false)) {
                            return;
                        } else {
                            if (this.advertisementConfig.getAdvertisementSecondImage() == null || bufferSecond.getFileData() != null) {
                                this.advertisementConfig.setAdvertisementSecondImage(convertStreamToString(bufferSecond.getInputStream()));
                            }
                        }
                    }
                    if(bufferThird.getFileData() != null) {
                        if ((!(bufferThird.getFileName().substring(
                                bufferThird.getFileName().lastIndexOf("."),
                                bufferThird.getFileName().length())
                                .equals(".jpg") ? true : false)

                                && !(bufferThird.getFileName().substring(
                                bufferThird.getFileName().lastIndexOf("."),
                                bufferThird.getFileName().length())
                                .equals(".jpeg") ? true : false)) && bufferSecond.getFileData() != null) {
                            return;
                        } else {
                            if (this.advertisementConfig.getAdvertisementThirdImage() == null || bufferThird.getFileData() != null) {
                                this.advertisementConfig.setAdvertisementThirdImage(convertStreamToString(bufferThird.getInputStream()));
                            }
                        }
                    }
                    this.binder.writeBean(this.advertisementConfig);
                    if (hasId) {
                        updateObject(this.advertisementConfig);
                    } else {
                        insertObject(this.advertisementConfig);
                    }

                    Logger.info("Save/Update Successful with id: " + this.advertisementConfig.getId()+ "\n");
                    presentSuccessfulNotification("The Record has been saved successfully");
                    detailsDrawer.hide();
                    this.detailsDrawer.setVisible(false);
                    this.dp.refreshAll();
                } else {
                    BinderValidationStatus<AdvertisementConfig> validate = this.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));

                    Logger.info("Validation Error: " + errorText + "\n");
                }
            } catch (Exception ex) {

                this.binder.readBean(this.advertisementConfig);
                presentUnsucessfulNotification(ex);
                this.Logger.error("Error save/Update: \n" + ExceptionUtils.getStackTrace(ex));
//                ex.printStackTrace();
            }
             finally{
                save.setEnabled(true);
               
            }




        });
        cancel.addClickListener(e -> {
            Logger.info("The reset button is pressed \n");
            this.binder.readBean(this.advertisementConfig);
        });

//        // Button bar
//        HorizontalLayout actions = new HorizontalLayout();
//        actions.add(save, cancel);
//
//        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
//        this.add(actions,1);

        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        this.addFormItem(actions,"");
    }

    private void updateObject(AdvertisementConfig advertisementConfig){
        this.advertisementConfigImplementation.save(advertisementConfig);
        secLog(UserAction.EDIT,advertisementConfig);
    }

    private void insertObject(AdvertisementConfig advertisementConfig){
        this.advertisementConfigImplementation.save(advertisementConfig);
        secLog(UserAction.CREATE,advertisementConfig);
    }

    private void presentSuccessfulNotification(String message){
        this.notification.removeAll();
        this.notification.setPosition(Notification.Position.BOTTOM_START);
        this.notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
        this.notification.setDuration(10000);
        this.notification.setText(message);
        this.notification.setOpened(true);
    }

    private void presentUnsucessfulNotification(Exception message){
        this.notification.removeAll();
        this.notification.setPosition(Notification.Position.BOTTOM_END);
        this.notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
        this.notification.setDuration(10000);
        this.notification.setText("Error: " + message.getCause().getMessage());
        this.notification.setOpened(true);
    }


    private String convertStreamToString(InputStream is) throws IOException {
        byte[] targetArray = IOUtils.toByteArray(is);
        return Base64.getEncoder().encodeToString(targetArray);
    }

//    private DataProvider getCMSProducts() {
//        return (new CMSProductDataProvider(this.cmsProductImplementation)).getDataProvider();
//    }

    public ConfigurableFilterDataProvider<AdvertisementConfig, Void, AdvertisementConfigFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<AdvertisementConfig, Void, AdvertisementConfigFilter> dp) {
        this.dp = dp;
    }

    public DetailsDrawer getDetailsDrawer() {
        return detailsDrawer;
    }

    public void setDetailsDrawer(DetailsDrawer detailsDrawer) {
        this.detailsDrawer = detailsDrawer;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

}

