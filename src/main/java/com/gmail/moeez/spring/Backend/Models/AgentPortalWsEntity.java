package com.gmail.moeez.spring.Backend.Models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.gmail.moeez.spring.Backend.Models.Agents.AgentInformation;
import com.gmail.moeez.spring.Backend.Models.Agents.SubAgentInformation;
import com.gmail.moeez.spring.Backend.Models.Agents.SuperAgentInformation;
import com.gmail.moeez.spring.Backend.Models.graphModels.CombinedDashboardGraph;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.List;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown=true)
public class AgentPortalWsEntity {
    //Fields for sms and notification
    private String title;
    private String body;
    private String frtitle;
    private String frbody;
    private String fwdchannelid;
    private String servicename;
    private String originalapi;
    private String respcodedesc;



    //Moeez Added classes
    //Bulk Payment
    private BulkPaymentSummary bulkpaymentsummary;
    private List<BulkPaymentSummary> bulkpaymentsummarylist;
    private List<BulkPaymentTransaction> bulkpaymenttransactionlist;
    private List<AgentListObj> agentlist;        //Raza bhai implementing 3 layers , portal implementing 2 layers
    private String paymentmethod;
    private String ratingfilter;
    private String respfilter;
    private String agentfilter;
    private String destagentfilter;
    private String reason;

    private String pagecount;
    private String pagesize;
    private String origdataelement;
    private String filename;
    private String availablebalance;
    private String searchtext;


    public String getSearchtext() {
        return searchtext;
    }

    public void setSearchtext(String searchtext) {
        this.searchtext = searchtext;
    }

    public List<AgentListObj> getAgentlist() {
        return agentlist;
    }

    public void setAgentlist(List<AgentListObj> agentlist) {
        this.agentlist = agentlist;
    }

    public String getRespfilter() {
        return respfilter;
    }

    public void setRespfilter(String respfilter) {
        this.respfilter = respfilter;
    }

    public String getPaymentmethod() {
        return paymentmethod;
    }

    public void setPaymentmethod(String paymentmethod) {
        this.paymentmethod = paymentmethod;
    }

    public String getRatingfilter() {
        return ratingfilter;
    }

    public void setRatingfilter(String ratingfilter) {
        this.ratingfilter = ratingfilter;
    }

    //////////////////////////////////////////////////////////////////////////////////

    private String parentid;

    private String businessname;

    private String firstname;

    private String lastname;

    private String fathername;

    private String mothername;

    private String phonenumber;

    private String mobilenumber;

    private String emailaddress;

    private String address;

    private String alternatenumber;

    private String alternateemail;

    private String country;

    private String province;

    private String city;

    private String comments;

    private String lastupdateuser;

    private String lastupdatedate;

    private String cnic;

    private String identificationtype;

    private String createdby;

    private String creatoruser;

    private String creationdate;

    private String bankcode;

    private String accountnumber;

    private String accountcurrency;

    private String tranrefnumber;

    private String cnicpicturefront;

    private String cnicpictureback;

    private String customerpicture; //selfie

    private String transdatetime;

    private String pindata;

    private String oldpindata;

    private String newpindata;

    private String amounttransaction;

    private String trancurrency;

    private String agenttype; //SuperAgent:1 ; Agent:2 ; SubAgent:3 ; DirectAgent:4

    private String enableflag;

    private String stan;

    private String rrn;

    private String userid;

    private String acctid;

    private String accountbalance;

    private String destuserid;

    private String inoutfilter;

    private String typefilter;

    private String closeflag;

    private String cdfaccountnumber;

    private String usdaccountnumber;

    private String cdfacctid;

    private String usdacctid;

    private String respcode;

    private String username;

    private String password;

    private String token;

    private String newusername;

    private String newpassword;

    private String wallettype;

    private String commusdacctid;

    private String commcdfacctid;

    private String destagentid;

    private String agentid;

    private String startdate;

    private String enddate;

    private String documentname;

    private String documentpic;

    private String uploaddatetime;

    private String encryptkey;

    private String permissions;

    private String memo;

    private String epstrantype;

    private String channelid;

//    private List<AgentListObj> agentlist;

    private WalletsAndLinkedAccounts walletsAndLinkedAccounts;

    private SuperAgentInformation superAgentInformation;

    private com.gmail.moeez.spring.Backend.Models.Agents.AgentInformation AgentInformation;

    private SubAgentInformation subAgentInformation;

//    private TransactionPortal transactionPortal;
    private List<TransactionPortal> transactionportallist;

    private CombinedDashboardGraph combineddashboardgraph;

    public String getParentid() {
        return parentid;
    }

    public void setParentid(String parentid) {
        this.parentid = parentid;
    }

    public String getBusinessname() {
        return businessname;
    }


    public void setBusinessname(String businessname) {
        this.businessname = businessname;
    }


    public String getFirstname() {
        return firstname;
    }


    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }


    public String getLastname() {
        return lastname;
    }


    public void setLastname(String lastname) {
        this.lastname = lastname;
    }


    public String getFathername() {
        return fathername;
    }


    public void setFathername(String fathername) {
        this.fathername = fathername;
    }


    public String getMothername() {
        return mothername;
    }


    public void setMothername(String mothername) {
        this.mothername = mothername;
    }


    public String getPhonenumber() {
        return phonenumber;
    }


    public void setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }


    public String getMobilenumber() {
        return mobilenumber;
    }


    public void setMobilenumber(String mobilenumber) {
        this.mobilenumber = mobilenumber;
    }


    public String getEmailaddress() {
        return emailaddress;
    }


    public void setEmailaddress(String emailaddress) {
        this.emailaddress = emailaddress;
    }


    public String getAlternatenumber() {
        return alternatenumber;
    }


    public void setAlternatenumber(String alternatenumber) {
        this.alternatenumber = alternatenumber;
    }


    public String getAlternateemail() {
        return alternateemail;
    }


    public void setAlternateemail(String alternateemail) {
        this.alternateemail = alternateemail;
    }


    public String getCountry() {
        return country;
    }


    public void setCountry(String country) {
        this.country = country;
    }


    public String getProvince() {
        return province;
    }


    public void setProvince(String state) {
        this.province = state;
    }


    public String getCity() {
        return city;
    }


    public void setCity(String city) {
        this.city = city;
    }


    public String getComments() {
        return comments;
    }


    public void setComments(String comments) {
        this.comments = comments;
    }


    public String getLastupdateuser() {
        return lastupdateuser;
    }


    public void setLastupdateuser(String lastupdateuser) {
        this.lastupdateuser = lastupdateuser;
    }


    public String getLastupdatedate() {
        return lastupdatedate;
    }


    public void setLastupdatedate(String lastupdatedate) {
        this.lastupdatedate = lastupdatedate;
    }




    public String getIdentificationtype() {
        return identificationtype;
    }


    public void setIdentificationtype(String identificationtype) {
        this.identificationtype = identificationtype;
    }


    public String getCreatedby() {
        return createdby;
    }


    public void setCreatedby(String createdby) {
        this.createdby = createdby;
    }


    public String getCreatoruser() {
        return creatoruser;
    }


    public void setCreatoruser(String creatoruser) {
        this.creatoruser = creatoruser;
    }


    public String getCreationdate() {
        return creationdate;
    }


    public void setCreationdate(String creationdate) {
        this.creationdate = creationdate;
    }


    public String getBankcode() {
        return bankcode;
    }


    public void setBankcode(String bankcode) {
        this.bankcode = bankcode;
    }


    public String getAccountnumber() {
        return accountnumber;
    }


    public void setAccountnumber(String accountnumber) {
        this.accountnumber = accountnumber;
    }


    public String getAccountcurrency() {
        return accountcurrency;
    }


    public void setAccountcurrency(String accountcurrency) {
        this.accountcurrency = accountcurrency;
    }


    public String getAgenttype() {
        return agenttype;
    }


    public void setAgenttype(String agenttype) {
        this.agenttype = agenttype;
    }


    public String getEnableflag() {
        return enableflag;
    }


    public void setEnableflag(String enableflag) {
        this.enableflag = enableflag;
    }


    public String getCloseflag() {
        return closeflag;
    }


    public void setCloseflag(String closeflag) {
        this.closeflag = closeflag;
    }


    public String getRespcode() {
        return respcode;
    }


    public void setRespcode(String respcode) {
        this.respcode = respcode;
    }

    public AgentPortalWsEntity() //Raza adding for null fields removal
    {}


    public String getEncryptkey() {
        return encryptkey;
    }


    public void setEncryptkey(String encryptkey) {
        this.encryptkey = encryptkey;
    }


    public String getPermissions() {
        return permissions;
    }


    public void setPermissions(String permissions) {
        this.permissions = permissions;
    }


    public String getTranrefnumber() {
        return tranrefnumber;
    }


    public void setTranrefnumber(String tranrefnumber) {
        this.tranrefnumber = tranrefnumber;
    }

    public String getCnicpicturefront() {
        return cnicpicturefront;
    }

    public void setCnicpicturefront(String cnicpicturefront) {
        this.cnicpicturefront = cnicpicturefront;
    }

    public String getCnicpictureback() {
        return cnicpictureback;
    }

    public void setCnicpictureback(String cnicpictureback) {
        this.cnicpictureback = cnicpictureback;
    }


    public String getCustomerpicture() {
        return customerpicture;
    }


    public void setCustomerpicture(String customerpicture) {
        this.customerpicture = customerpicture;
    }


    public String getTransdatetime() {
        return transdatetime;
    }


    public void setTransdatetime(String transdatetime) {
        this.transdatetime = transdatetime;
    }


    public String getCnic() {
        return cnic;
    }


    public void setCnic(String cnic) {
        this.cnic = cnic;
    }


    public String getUsername() {
        return username;
    }


    public void setUsername(String username) {
        this.username = username;
    }


    public String getPassword() {
        return password;
    }


    public void setPassword(String password) {
        this.password = password;
    }


    public String getAddress() {
        return address;
    }


    public void setAddress(String address) {
        this.address = address;
    }


    public String getCdfaccountnumber() {
        return cdfaccountnumber;
    }


    public void setCdfaccountnumber(String cdfaccountnumber) {
        this.cdfaccountnumber = cdfaccountnumber;
    }


    public String getUsdaccountnumber() {
        return usdaccountnumber;
    }


    public void setUsdaccountnumber(String usdaccountnumber) {
        this.usdaccountnumber = usdaccountnumber;
    }


//    public List<AgentListObj> getAgentlist() {
//        return agentlist;
//    }
//
//
//    public void setAgentlist(List<AgentListObj> agentlist) {
//        this.agentlist = agentlist;
//    }


    public String getCdfacctid() {
        return cdfacctid;
    }


    public void setCdfacctid(String cdfacctid) {
        this.cdfacctid = cdfacctid;
    }


    public String getUsdacctid() {
        return usdacctid;
    }


    public void setUsdacctid(String usdacctid) {
        this.usdacctid = usdacctid;
    }

    public WalletsAndLinkedAccounts getWalletsAndLinkedAccounts() {
        return walletsAndLinkedAccounts;
    }

    public void setWalletsAndLinkedAccounts(WalletsAndLinkedAccounts walletsAndLinkedAccounts) {
        this.walletsAndLinkedAccounts = walletsAndLinkedAccounts;
    }


    public String getToken() {
        return token;
    }


    public void setToken(String token) {
        this.token = token;
    }


    public String getNewusername() {
        return newusername;
    }


    public void setNewusername(String newusername) {
        this.newusername = newusername;
    }


    public String getNewpassword() {
        return newpassword;
    }


    public void setNewpassword(String newpassword) {
        this.newpassword = newpassword;
    }


    public SuperAgentInformation getSuperAgentInformation() {
        return superAgentInformation;
    }


    public void setSuperAgentInformation(SuperAgentInformation superAgentInformation) {
        this.superAgentInformation = superAgentInformation;
    }


//    public ir.fanap.nanoswitch.agent.model.AgentInformation getAgentInformation() {
//        return AgentInformation;
//    }


//    public void setAgentInformation(ir.fanap.nanoswitch.agent.model.AgentInformation agentInformation) {
//        AgentInformation = agentInformation;
//    }


    public SubAgentInformation getSubAgentInformation() {
        return subAgentInformation;
    }


    public void setSubAgentInformation(SubAgentInformation subAgentInformation) {
        this.subAgentInformation = subAgentInformation;
    }


    public String getPindata() {
        return pindata;
    }


    public void setPindata(String pindata) {
        this.pindata = pindata;
    }


    public String getOldpindata() {
        return oldpindata;
    }


    public void setOldpindata(String oldpindata) {
        this.oldpindata = oldpindata;
    }


    public String getNewpindata() {
        return newpindata;
    }


    public void setNewpindata(String newpindata) {
        this.newpindata = newpindata;
    }


    public String getAmounttransaction() {
        return amounttransaction;
    }


    public void setAmounttransaction(String amounttransaction) {
        this.amounttransaction = amounttransaction;
    }


    public String getTrancurrency() {
        return trancurrency;
    }


    public void setTrancurrency(String trancurrency) {
        this.trancurrency = trancurrency;
    }


    public String getStan() {
        return stan;
    }


    public void setStan(String stan) {
        this.stan = stan;
    }


    public String getRrn() {
        return rrn;
    }


    public void setRrn(String rrn) {
        this.rrn = rrn;
    }


    public String getUserid() {
        return userid;
    }


    public void setUserid(String userid) {
        this.userid = userid;
    }


    public String getAcctid() {
        return acctid;
    }


    public void setAcctid(String acctid) {
        this.acctid = acctid;
    }


    public String getAccountbalance() {
        return accountbalance;
    }


    public void setAccountbalance(String accountbalance) {
        this.accountbalance = accountbalance;
    }


    public String getDestuserid() {
        return destuserid;
    }


    public void setDestuserid(String destuserid) {
        this.destuserid = destuserid;
    }


    public String getInoutfilter() {
        return inoutfilter;
    }


    public void setInoutfilter(String inoutfilter) {
        this.inoutfilter = inoutfilter;
    }


    public String getTypefilter() {
        return typefilter;
    }


    public void setTypefilter(String typefilter) {
        this.typefilter = typefilter;
    }


    public String getWallettype() {
        return wallettype;
    }


    public void setWallettype(String wallettype) {
        this.wallettype = wallettype;
    }


    public String getCommusdacctid() {
        return commusdacctid;
    }


    public void setCommusdacctid(String commusdacctid) {
        this.commusdacctid = commusdacctid;
    }


    public String getCommcdfacctid() {
        return commcdfacctid;
    }


    public void setCommcdfacctid(String commcdfacctid) {
        this.commcdfacctid = commcdfacctid;
    }

    public String getDestagentid() {
        return destagentid;
    }

    public void setDestagentid(String destagentid) {
        this.destagentid = destagentid;
    }


    public String getAgentid() {
        return agentid;
    }


    public void setAgentid(String agentid) {
        this.agentid = agentid;
    }


    public String getStartdate() {
        return startdate;
    }


    public void setStartdate(String startdate) {
        this.startdate = startdate;
    }


    public String getEnddate() {
        return enddate;
    }


    public void setEnddate(String enddate) {
        this.enddate = enddate;
    }


//    public TransactionPortal getTransactionPortal() {
//        return transactionPortal;
//    }
//
//
//    public void setTransactionPortal(TransactionPortal transactionPortal) {
//        this.transactionPortal = transactionPortal;
//    }


    public String getDocumentname() {
        return documentname;
    }


    public void setDocumentname(String documentname) {
        this.documentname = documentname;
    }


    public String getDocumentpic() {
        return documentpic;
    }


    public void setDocumentpic(String documentpic) {
        this.documentpic = documentpic;
    }


    public String getUploaddatetime() {
        return uploaddatetime;
    }


    public void setUploaddatetime(String uploaddatetime) {
        this.uploaddatetime = uploaddatetime;
    }


    public CombinedDashboardGraph getCombineddashboardgraph() {
        return combineddashboardgraph;
    }


    public void setCombineddashboardgraph(CombinedDashboardGraph combineddashboardgraph) {
        this.combineddashboardgraph = combineddashboardgraph;
    }


    public String getMemo() {
        return memo;
    }


    public void setMemo(String memo) {
        this.memo = memo;
    }

    public List<TransactionPortal> getTransactionportallist() {
        return transactionportallist;
    }

    public void setTransactionportallist(List<TransactionPortal> transactionportallist) {
        this.transactionportallist = transactionportallist;
    }

    public List<BulkPaymentSummary> getBulkpaymentsummarylist() {
        return bulkpaymentsummarylist;
    }

    public void setBulkpaymentsummarylist(List<BulkPaymentSummary> bulkpaymentsummarylist) {
        this.bulkpaymentsummarylist = bulkpaymentsummarylist;
    }

    public List<BulkPaymentTransaction> getBulkpaymenttransactionlist() {
        return bulkpaymenttransactionlist;
    }

    public void setBulkpaymenttransactionlist(List<BulkPaymentTransaction> bulkpaymenttransactionlist) {
        this.bulkpaymenttransactionlist = bulkpaymenttransactionlist;
    }

    public BulkPaymentSummary getBulkpaymentsummary() {
        return bulkpaymentsummary;
    }

    public void setBulkpaymentsummary(BulkPaymentSummary bulkpaymentsummary) {
        this.bulkpaymentsummary = bulkpaymentsummary;
    }

    public String getAvailablebalance() {
        return availablebalance;
    }

    public void setAvailablebalance(String availablebalance) {
        this.availablebalance = availablebalance;
    }

    public String getPagecount() {
        return pagecount;
    }

    public void setPagecount(String pagecount) {
        this.pagecount = pagecount;
    }

    public String getPagesize() {
        return pagesize;
    }

    public void setPagesize(String pagesize) {
        this.pagesize = pagesize;
    }

    public String getOrigdataelement() {
        return origdataelement;
    }

    public void setOrigdataelement(String origdataelement) {
        this.origdataelement = origdataelement;
    }

    public String getAgentfilter() {
        return agentfilter;
    }

    public void setAgentfilter(String agentfilter) {
        this.agentfilter = agentfilter;
    }

    public String getDestagentfilter() {
        return destagentfilter;
    }

    public void setDestagentfilter(String destagentfilter) {
        this.destagentfilter = destagentfilter;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getFrtitle() {
        return frtitle;
    }

    public void setFrtitle(String frtitle) {
        this.frtitle = frtitle;
    }

    public String getFrbody() {
        return frbody;
    }

    public void setFrbody(String frbody) {
        this.frbody = frbody;
    }

    public String getFwdchannelid() {
        return fwdchannelid;
    }

    public void setFwdchannelid(String fwdchannelid) {
        this.fwdchannelid = fwdchannelid;
    }

    public String getServicename() {
        return servicename;
    }

    public void setServicename(String servicename) {
        this.servicename = servicename;
    }

    public String getOriginalapi() {
        return originalapi;
    }

    public void setOriginalapi(String originalapi) {
        this.originalapi = originalapi;
    }

    public String getRespcodedesc() {
        return respcodedesc;
    }

    public void setRespcodedesc(String respcodedesc) {
        this.respcodedesc = respcodedesc;
    }

    public String getEpstrantype() {
        return epstrantype;
    }

    public void setEpstrantype(String epstrantype) {
        this.epstrantype = epstrantype;
    }

    public String getChannelid() {
        return channelid;
    }

    public void setChannelid(String channelid) {
        this.channelid = channelid;
    }
}

