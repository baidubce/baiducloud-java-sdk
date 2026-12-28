package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.UpdateServiceConfigRequest;
import com.baidubce.apm.models.UpdateServiceConfigResponse;
import com.baidubce.apm.models.SampleConfig;
import com.baidubce.apm.models.MllmResourceDumpConfig;
import com.baidubce.apm.models.LoggingConfig;
import com.baidubce.apm.models.ServiceTopoConfig;
import com.baidubce.apm.models.ServiceRequestConfig;
import java.util.ArrayList;

public class ExampleUpdateServiceConfig {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        SampleConfig sampleConfig = new SampleConfig();
        sampleConfig.setEnabled(false);
        sampleConfig.setProcessors(new ArrayList<>());

        LoggingConfig loggingConfig = new LoggingConfig();
        loggingConfig.setEnabled(false);
        loggingConfig.setRegion("");
        loggingConfig.setProject("");
        loggingConfig.setLogStoreName("");
        loggingConfig.setTraceIdIndex("");
        loggingConfig.setTraceIdKey("");
        loggingConfig.setSpanIdIndex("");
        loggingConfig.setSpanIdKey("");

        ServiceRequestConfig requestConfig = new ServiceRequestConfig();
        requestConfig.setGlobal(false);
        requestConfig.setServerSlowRequestThresholdSeconds(0.0);
        requestConfig.setDbSlowRequestThresholdSeconds(0.0);
        requestConfig.setOkHttpStatus(new ArrayList<>());

        ServiceTopoConfig topoConfig = new ServiceTopoConfig();
        topoConfig.setGlobal(false);
        topoConfig.setRequestSecondsThreshold(0.0);
        topoConfig.setErrorRateThreshold(0.0);

        MllmResourceDumpConfig mllmResourceDumpConfig = new MllmResourceDumpConfig();
        mllmResourceDumpConfig.setRetentionDays(0);
        mllmResourceDumpConfig.setBucket("");

        UpdateServiceConfigRequest updateServiceConfigRequest = new UpdateServiceConfigRequest();
        updateServiceConfigRequest.setServiceNames(new ArrayList<>());
        updateServiceConfigRequest.setSampleConfig(sampleConfig);
        updateServiceConfigRequest.setLoggingConfig(loggingConfig);
        updateServiceConfigRequest.setRequestConfig(requestConfig);
        updateServiceConfigRequest.setTopoConfig(topoConfig);
        updateServiceConfigRequest.setMllmResourceDumpConfig(mllmResourceDumpConfig);
        try {
            UpdateServiceConfigResponse response = client.updateServiceConfig(updateServiceConfigRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
