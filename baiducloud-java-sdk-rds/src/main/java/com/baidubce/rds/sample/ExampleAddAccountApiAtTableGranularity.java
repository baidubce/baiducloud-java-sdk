package com.baidubce.rds.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.rds.RdsClient;
import com.baidubce.rds.models.AddAccountApiAtTableGranularityRequest;
import com.baidubce.rds.models.TableLevelPrivilegeRequest;
import java.util.ArrayList;

public class ExampleAddAccountApiAtTableGranularity {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        RdsClient client = new RdsClient(bceClientConfig);
        TableLevelPrivilegeRequest privilege = new TableLevelPrivilegeRequest();
        privilege.setType("");
        privilege.setGlobals(new ArrayList<>());
        privilege.setDatabases(new ArrayList<>());
        privilege.setTables(new ArrayList<>());
        privilege.setProxys(new ArrayList<>());

        AddAccountApiAtTableGranularityRequest addAccountApiAtTableGranularityRequest = new AddAccountApiAtTableGranularityRequest();
        addAccountApiAtTableGranularityRequest.setInstanceId("");
        addAccountApiAtTableGranularityRequest.setUser("");
        addAccountApiAtTableGranularityRequest.setHost("");
        addAccountApiAtTableGranularityRequest.setPassword("");
        addAccountApiAtTableGranularityRequest.setType("");
        addAccountApiAtTableGranularityRequest.setSuperUserFlag("");
        addAccountApiAtTableGranularityRequest.setRemark("");
        addAccountApiAtTableGranularityRequest.setPrivilege(privilege);
        try {
            client.addAccountApiAtTableGranularity(addAccountApiAtTableGranularityRequest);
        } catch (BceClientException e) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            System.out.println(e.getMessage());
        }
    }
}
