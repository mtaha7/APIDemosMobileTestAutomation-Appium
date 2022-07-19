package com.fawry.corp.automation.backendServices.database.daos;


import com.fawry.corp.automation.backendServices.database.DBConnection;
import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.constants.database.CorporatesDBTable;
import com.fawry.corp.automation.dataModels.CorporateDM;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;


public class CorporatesDao {

    public CorporateDM getAddedCorporate(CorporateDM corporateDM) throws SQLException, ClassNotFoundException {

        //open database connection to CORP DB
        DBConnection conn = new DBConnection();
        Connection mfcConnection = conn.openConnection(GeneralConstants.CORP_DB_NAME);

        //Create DB Query to selected added/updated program
        StringBuilder queryCond = new StringBuilder();
        queryCond.append("select corp.name corporate_name,corp.country,corp.description,corp.address,corp.code corporate_code,corp.corporate_gw_config_code,coi.value official_id_value,\n" +
                "scp.name contact_info_name,scp.email contact_info_email,scp.phone_number contact_info_mobile_number,case when spp.voucher_duration is null then -1 else voucher_duration end voucher_duration,case when spp.voucher_pool_acc_no is null then 'N/A' else voucher_pool_acc_no end voucher_pool_acc_no,acc.account_number,\n" +
                "corp.category_code,case when acc.acc_corpay_code is null then 'N/A' else acc_corpay_code end acc_corpay_code,case when acc.acc_bank_code is null then 'N/A' else acc_bank_code end acc_bank_code\n" +
                "from sme corp\n" +
                "inner join customer_official_id coi on corp.sme_id = coi.sme_id\n" +
                "inner join sme_contact_person scp on corp.contact_person_contact_id = scp.contact_id\n" +
                "inner join sme_payroll_prog spp on corp.payroll_prog_id = spp.payroll_prog_id\n" +
                "inner join account acc on corp.sme_id = acc.sme_id where ");
        queryCond.append("corp.code = '");
        queryCond.append(corporateDM.getCorpCode());
        queryCond.append("'");
        if (corporateDM.getFlag().equalsIgnoreCase(GeneralConstants.MFI_APP))
            queryCond.append(" and acc.account_type_id = '1001'");


        // Execute query
        ResultSet result = conn.executeQueryAndGetRS(mfcConnection, queryCond.toString());

        // fill data returned from DB into data model
        CorporateDM corporateInDBDM = new CorporateDM();
        result.next();

        corporateInDBDM.setCorpName(result.getString(CorporatesDBTable.CORPORATE_NAME));
        corporateInDBDM.setCorpCountry(result.getString(CorporatesDBTable.COUNTRY));
        corporateInDBDM.setCorpDescription(result.getString(CorporatesDBTable.DESCRIPTION));
        corporateInDBDM.setCorpAddress(result.getString(CorporatesDBTable.ADDRESS));
        corporateInDBDM.setCorpCode(result.getString(CorporatesDBTable.CORPORATE_CODE));
        corporateInDBDM.setCorpGwConfig(result.getString(CorporatesDBTable.CORPORATE_GW_CONFIG_CODE));
        corporateInDBDM.setCorpOfficialIdValue(result.getString(CorporatesDBTable.OFFICIAL_ID_VALUE));
        corporateInDBDM.setPersonName(result.getString(CorporatesDBTable.CONTACT_INFO_NAME));
        corporateInDBDM.setPersonEmail(result.getString(CorporatesDBTable.CONTACT_INFO_EMAIL));
        corporateInDBDM.setPersonMobile(result.getString(CorporatesDBTable.CONTACT_INFO_MOBILE_NUMBER));
        corporateInDBDM.setVoucherDuration(result.getString(CorporatesDBTable.VOUCHER_DURATION));
        corporateInDBDM.setVoucherPoolAccNum(result.getString(CorporatesDBTable.VOUCHER_POOL_ACC_NO));
        corporateInDBDM.setAccountNum(result.getString(CorporatesDBTable.ACCOUNT_NUMBER));
        corporateInDBDM.setPoolCategory(result.getString(CorporatesDBTable.CATEGORY_CODE));
        corporateInDBDM.setCorPayCode(result.getString(CorporatesDBTable.ACC_CORPAY_CODE));
        corporateInDBDM.setBankCode(result.getString(CorporatesDBTable.ACC_BANK_CODE));

        //close db connection
        conn.closeDBConnection(mfcConnection);

        return corporateInDBDM;
    }
}
