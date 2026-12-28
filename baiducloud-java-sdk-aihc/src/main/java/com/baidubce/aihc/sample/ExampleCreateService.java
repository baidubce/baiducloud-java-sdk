package com.baidubce.aihc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.aihc.AihcClient;
import com.baidubce.aihc.models.CreateServiceRequest;
import com.baidubce.aihc.models.HPAConf;
import com.baidubce.aihc.models.KVCache;
import com.baidubce.aihc.models.LogConf;
import com.baidubce.aihc.models.Misc;
import com.baidubce.aihc.models.SchedResSpec;
import com.baidubce.aihc.models.AccessConf;
import com.baidubce.aihc.models.AiGatewayConf;
import com.baidubce.aihc.models.PDMode;
import com.baidubce.aihc.models.StorageConf;
import com.baidubce.aihc.models.MetricBasedScaleConf;
import com.baidubce.aihc.models.LlmSchedulerConf;
import com.baidubce.aihc.models.DeployConf;
import com.baidubce.aihc.models.ScheduleConf;
import com.baidubce.aihc.models.InsPendingAlertConf;
import com.baidubce.aihc.models.TimeBasedScaleConf;
import com.baidubce.aihc.models.MigConf;
import com.baidubce.aihc.models.CreateServiceResponse;
import com.baidubce.aihc.models.ResourcePoolConf;
import com.baidubce.aihc.models.ScaleIndicators;
import com.baidubce.aihc.models.CanaryStrategyConf;
import com.baidubce.aihc.models.PdSchedPolicy;
import com.baidubce.aihc.models.AlertConf;
import java.util.HashMap;
import java.util.ArrayList;

public class ExampleCreateService {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        AihcClient client = new AihcClient(bceClientConfig);
        LogConf log = new LogConf();
        log.setPersistent(false);

        Misc misc = new Misc();
        misc.setPodLabels(java.util.Collections.singletonMap("key", ""));
        misc.setPodAnnotations(java.util.Collections.singletonMap("key", ""));
        misc.setGracePeriodSec(0);
        misc.setFedPodsPerIns(0);
        misc.setEnableRDMA(false);
        PDMode pdMode = new PDMode();
        pdMode.setEnable(false);
        pdMode.setArch("");
        pdMode.setRole("");

        misc.setPdMode(pdMode);
        KVCache kvCache = new KVCache();
        kvCache.setEnable(false);

        misc.setKvCache(kvCache);
        MigConf mig = new MigConf();
        mig.setEnable(false);
        mig.setCardLabel("");
        mig.setGpuProduct("");

        misc.setMig(mig);

        ResourcePoolConf resourcePool = new ResourcePoolConf();
        resourcePool.setResourcePoolId("");
        resourcePool.setQueueName("");
        resourcePool.setResourcePoolType("");
        resourcePool.setResourcePoolName("");

        DeployConf deploy = new DeployConf();
        CanaryStrategyConf canaryStrategy = new CanaryStrategyConf();
        canaryStrategy.setMaxSurge(0);
        canaryStrategy.setMaxUnavailable(0);

        deploy.setCanaryStrategy(canaryStrategy);
        ScheduleConf schedule = new ScheduleConf();
        schedule.setPriority("");

        deploy.setSchedule(schedule);

        StorageConf storage = new StorageConf();
        storage.setShmSize(0);
        storage.setVolumns(new ArrayList<>());

        AccessConf access = new AccessConf();
        access.setPublicAccess(false);
        access.setEip("");
        AiGatewayConf aiGateway = new AiGatewayConf();
        aiGateway.setEnableAuth(false);
        aiGateway.setAigwId("");
        aiGateway.setAigwName("");
        aiGateway.setStrategy("");
        aiGateway.setVersion("");
        aiGateway.setProtocol("");

        access.setAiGateway(aiGateway);
        access.setNetworkType("");
        access.setBlbId("");
        access.setServiceLabels(java.util.Collections.singletonMap("key", ""));
        access.setServiceAnnotations(java.util.Collections.singletonMap("key", ""));

        HPAConf hpa = new HPAConf();
        TimeBasedScaleConf timeBased = new TimeBasedScaleConf();
        timeBased.setEnable(false);
        timeBased.setItems(new ArrayList<>());

        hpa.setTimeBased(timeBased);
        MetricBasedScaleConf metricBased = new MetricBasedScaleConf();
        metricBased.setEnable(false);
        metricBased.setMinInstances(0);
        metricBased.setMaxInstances(0);
        ScaleIndicators scaleIndicators = new ScaleIndicators();
        scaleIndicators.setDefaultIndicators(java.util.Collections.singletonMap("key", 0));
        scaleIndicators.setCustomIndicators(java.util.Collections.singletonMap("key", 0.0f));

        metricBased.setScaleIndicators(scaleIndicators);
        metricBased.setScaleOutDuration(0);
        metricBased.setScaleInDuration(0);

        hpa.setMetricBased(metricBased);

        LlmSchedulerConf llmScheduler = new LlmSchedulerConf();
        llmScheduler.setEnable(false);
        llmScheduler.setReplicas(0);
        SchedResSpec resourceSpec = new SchedResSpec();
        resourceSpec.setCpus(0);
        resourceSpec.setMemory(0);

        llmScheduler.setResourceSpec(resourceSpec);
        llmScheduler.setPolicy("");
        PdSchedPolicy pdPolicy = new PdSchedPolicy();
        pdPolicy.setPrefillPolicy("");
        pdPolicy.setDecodePolicy("");

        llmScheduler.setPdPolicy(pdPolicy);
        llmScheduler.setInferEngine("");

        AlertConf alertConf = new AlertConf();
        alertConf.setNotifyRuleId("");
        InsPendingAlertConf insPendingAlert = new InsPendingAlertConf();
        insPendingAlert.setEnable(false);
        insPendingAlert.setDurationMin(0);

        alertConf.setInsPendingAlert(insPendingAlert);

        CreateServiceRequest createServiceRequest = new CreateServiceRequest();
        createServiceRequest.setClientToken("");
        createServiceRequest.setLog(log);
        createServiceRequest.setInstanceCount(0);
        createServiceRequest.setMisc(misc);
        createServiceRequest.setResourcePool(resourcePool);
        createServiceRequest.setDeploy(deploy);
        createServiceRequest.setName("");
        createServiceRequest.setAcceleratorType("");
        createServiceRequest.setWorkloadType("");
        createServiceRequest.setContainers(new ArrayList<>());
        createServiceRequest.setStorage(storage);
        createServiceRequest.setAccess(access);
        createServiceRequest.setHpa(hpa);
        createServiceRequest.setLlmScheduler(llmScheduler);
        createServiceRequest.setAlertConf(alertConf);
        createServiceRequest.setGroupName("");
        createServiceRequest.setRoleName("");
        createServiceRequest.setDescription("");
        try {
            CreateServiceResponse response = client.createService(createServiceRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
