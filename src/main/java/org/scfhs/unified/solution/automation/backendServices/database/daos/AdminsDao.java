package org.scfhs.unified.solution.automation.backendServices.database.daos;


import org.scfhs.unified.solution.automation.backendServices.database.DBConnection;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.constants.database.AdminsDBTable;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;


public class AdminsDao {

    /*public AdminDM getAddedAdmin(AdminDM adminDM) throws SQLException, ClassNotFoundException {

        //open database connection to CORP DB
        DBConnection conn = new DBConnection();
        Connection mfcConnection = conn.openConnection(GeneralConstants.CORP_DB_NAME);

        //Create DB Query to selected added/updated program
        StringBuilder queryCond = new StringBuilder();
        queryCond.append("select u.name,u.email,u.phone_number mobile_number,r.role_name role,br.code branch_code ,corp.code corporate_code,corp.host_id\n" +
                "from users u inner join sme corp\n" +
                "on u.sme_id = corp.sme_id\n" +
                "inner join sme_branch br\n" +
                "on u.branch_id = br.branch_id\n" +
                "inner join role r\n" +
                "on u.role_id = r.role_id where ");
        queryCond.append("u.name like '");
        queryCond.append(adminDM.getAdminName());
        queryCond.append("%'");


        // Execute query
        ResultSet result = conn.executeQueryAndGetRS(mfcConnection, queryCond.toString());

        // fill data returned from DB into data model
        AdminDM adminInDBDM = new AdminDM();
        result.next();

        adminInDBDM.setAdminName(result.getString(AdminsDBTable.ADMIN_NAME));
        adminInDBDM.setAdminEmail(result.getString(AdminsDBTable.ADMIN_EMAIL));
        adminInDBDM.setAdminMobileNum(result.getString(AdminsDBTable.MOBILE_NUMBER));
        adminInDBDM.setAdminRole(result.getString(AdminsDBTable.ROLE));
        adminInDBDM.setAdminBranch(result.getString(AdminsDBTable.BRANCH_CODE));
        adminInDBDM.setCorpCode(result.getString(AdminsDBTable.CORP_CODE));
        adminInDBDM.setCorpHostId(result.getString(AdminsDBTable.HOST_ID));

        //close db connection
        conn.closeDBConnection(mfcConnection);

        return adminInDBDM;
    }*/
}
