package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.ParseSampleLogV3Request;
import com.baidubce.bls.models.ProcessConfig;
import com.baidubce.bls.models.ParseSampleLogV3Response;
import java.util.ArrayList;

public class ExampleParseSampleLogV3 {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        ProcessConfig processConfig = new ProcessConfig();
        processConfig.setSampleLog("");
        processConfig.setRegex("");
        processConfig.setSeparator("");
        processConfig.setQuote("");
        processConfig.setKvKeyIndex(0);
        processConfig.setKvValueIndex(0);
        processConfig.setRenames(new ArrayList<>());
        processConfig.setCollect(new ArrayList<>());
        processConfig.setDrop(new ArrayList<>());
        processConfig.setField("");
        processConfig.setMode("");
        processConfig.setMatch("");
        processConfig.setReplacement("");
        processConfig.setResult("");
        processConfig.setKey("");
        processConfig.setIv("");
        processConfig.setPadStyle("");
        processConfig.setInputFormat("");
        processConfig.setOutputFormat("");
        processConfig.setCustomSeparator("");
        processConfig.setKeys("");
        processConfig.setDataType("");
        processConfig.setDiscardOnFailure(false);
        processConfig.setKeepOriginal(false);

        ParseSampleLogV3Request parseSampleLogV3Request = new ParseSampleLogV3Request();
        parseSampleLogV3Request.setParse("");
        parseSampleLogV3Request.setProcessType("");
        parseSampleLogV3Request.setProcessConfig(processConfig);
        try {
            ParseSampleLogV3Response response = client.parseSampleLogV3(parseSampleLogV3Request);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
