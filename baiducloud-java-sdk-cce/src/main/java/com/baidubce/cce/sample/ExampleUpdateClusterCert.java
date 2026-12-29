package com.baidubce.cce.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cce.CceClient;
import com.baidubce.cce.models.UpdateClusterCertRequest;
import com.baidubce.cce.models.ConfigureAPIServerCertSAN;
import com.baidubce.cce.models.UpdateClusterCertResponse;
import java.util.ArrayList;

public class ExampleUpdateClusterCert {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CceClient client = new CceClient(bceClientConfig);
        ConfigureAPIServerCertSAN configureAPIServerCertSAN = new ConfigureAPIServerCertSAN();
        configureAPIServerCertSAN.setClusterID("");
        configureAPIServerCertSAN.setApiServerCertSAN(new ArrayList<>());

        UpdateClusterCertRequest updateClusterCertRequest = new UpdateClusterCertRequest();
        updateClusterCertRequest.setClusterID("");
        updateClusterCertRequest.setConfigureAPIServerCertSAN(configureAPIServerCertSAN);
        try {
            UpdateClusterCertResponse response = client.updateClusterCert(updateClusterCertRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
