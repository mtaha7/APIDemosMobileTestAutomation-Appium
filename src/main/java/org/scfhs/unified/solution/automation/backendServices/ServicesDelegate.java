package org.scfhs.unified.solution.automation.backendServices;

import org.scfhs.unified.solution.automation.utils.Log;
import org.scfhs.unified.solution.automation.backendServices.database.services.AdminsService;


public class ServicesDelegate {


    public ServicesDelegate() {
        Log.info(" *******   Create an instance of ServiceDelegate to start backend verification     ******** ");
    }

    /*public AdminDM getAddedAdmin(AdminDM adminDM)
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
    }*/
}
