package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.CreateTaskRequest;
import com.baidubce.bls.models.ProcessConfig;
import com.baidubce.bls.models.DestConfig;
import com.baidubce.bls.models.SrcConfig;
import com.baidubce.bls.models.TaskConfig;
import com.baidubce.bls.models.CreateTaskResponse;
import java.util.ArrayList;

public class ExampleCreateTask {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        TaskConfig config = new TaskConfig();
        SrcConfig srcConfig = new SrcConfig();
        srcConfig.setSrcType("");
        srcConfig.setLogType("");
        srcConfig.setSrcDir("");
        srcConfig.setMatchedPattern("");
        srcConfig.setIgnorePattern("");
        srcConfig.setTimeFormat("");
        srcConfig.setTtl(0);
        srcConfig.setUseMultiline(false);
        srcConfig.setMultilineRegex("");
        srcConfig.setRecursiveDir(false);
        srcConfig.setProcessType("");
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

        srcConfig.setProcessConfig(processConfig);
        srcConfig.setLogTime("");
        srcConfig.setTimestampKey("");
        srcConfig.setDateFormat("");
        srcConfig.setFilterExpr("");
        srcConfig.setMetaEnv(new ArrayList<>());
        srcConfig.setMetaLabel(new ArrayList<>());
        srcConfig.setMetaContainer(new ArrayList<>());
        srcConfig.setMetaToFields(false);
        srcConfig.setHarvesterLimit(0);

        config.setSrcConfig(srcConfig);
        DestConfig destConfig = new DestConfig();
        destConfig.setBoSPath("");
        destConfig.setPartitionFormatTS("");
        destConfig.setPartitionFormatLogStream(false);
        destConfig.setMaxObjectSize(0);
        destConfig.setCompressType("");
        destConfig.setDeliverInterval(0);
        destConfig.setStorageFormat("");
        destConfig.setCsvHeadline(false);
        destConfig.setCsvDelimiter("");
        destConfig.setCsvQuote("");
        destConfig.setNullIdentifier("");
        destConfig.setSelectedColumnName("");
        destConfig.setSelectedColumnType("");
        destConfig.setFieldsName(new ArrayList<>());
        destConfig.setFieldsType(new ArrayList<>());
        destConfig.setShipperType("");
        destConfig.setKafkaConfig("");
        destConfig.setDestType("");
        destConfig.setLogStore("");
        destConfig.setRateLimit(0);
        destConfig.setClientCount(0);

        config.setDestConfig(destConfig);

        CreateTaskRequest createTaskRequest = new CreateTaskRequest();
        createTaskRequest.setName("");
        createTaskRequest.setConfig(config);
        createTaskRequest.setHosts(new ArrayList<>());
        createTaskRequest.setTags(new ArrayList<>());
        try {
            CreateTaskResponse response = client.createTask(createTaskRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
