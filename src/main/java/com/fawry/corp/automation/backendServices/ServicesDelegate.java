package com.fawry.corp.automation.backendServices;

import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.dataModels.*;
import com.fawry.corp.automation.utils.Log;
import com.fawry.corp.automation.backendServices.database.services.*;


public class ServicesDelegate {


    public ServicesDelegate() {
        Log.info(" *******   Create an instance of ServiceDelegate to start backend verification     ******** ");
    }

    public CorporateDM getAddedCorporate(CorporateDM corporateDM)
    {
        CorporateDM corporateInDBDM = null;
        try {
            CorporatesService corpService = new CorporatesService();
            corporateInDBDM = corpService.getAddedCorporate(corporateDM);
        }
        catch (Exception e)
        {
            Log.error("ERROR occured in " + new Object() {}
                    .getClass().getName() + "." + new Object() {}
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
        }
        return corporateInDBDM;
    }

    public BranchDM getAddedBranch(BranchDM branchDM)
    {
        BranchDM branchInDBDM = null;
        try {
            BranchesService branchesService = new BranchesService();
            branchInDBDM = branchesService.getAddedBranch(branchDM);
        }
        catch (Exception e)
        {
            Log.error("ERROR occured in " + new Object() {}
                    .getClass().getName() + "." + new Object() {}
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
        }
        return branchInDBDM;
    }

    public AdminDM getAddedAdmin(AdminDM adminDM)
    {
        AdminDM adminInDBDM = null;
        try {
            AdminsService adminsService = new AdminsService();
            adminInDBDM = adminsService.getAddedAdmin(adminDM);
        }
        catch (Exception e)
        {
            Log.error("ERROR occured in " + new Object() {}
                    .getClass().getName() + "." + new Object() {}
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
        }
        return adminInDBDM;
    }

    public String setOnTheFlySettings(CorporateDM corporateDM) {
        try {
            CorporatesService service = new CorporatesService();
            service.setOnTheFlySettings(corporateDM);
        } catch (Exception e) {
            Log.error("ERROR occurred in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String cleanUpEmployeeCardData(LinkCardDM linkCardDM) {
        try {
            LinkCardBatchesService service = new LinkCardBatchesService();
            service.cleanUpEmployeeCardData(linkCardDM);
        } catch (Exception e) {
            Log.error("ERROR occurred in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }
}
