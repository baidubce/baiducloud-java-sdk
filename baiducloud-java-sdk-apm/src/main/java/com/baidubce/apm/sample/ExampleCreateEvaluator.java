package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.CreateEvaluatorRequest;
import com.baidubce.apm.models.CreateEvaluatorResponse;
import com.baidubce.apm.models.EvalCode;
import com.baidubce.apm.models.EvalScoreField;
import com.baidubce.apm.models.EvalJudgementRequest;
import java.util.ArrayList;

public class ExampleCreateEvaluator {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        EvalJudgementRequest judgement = new EvalJudgementRequest();
        judgement.setPrompt("");
        judgement.setSkillIds(new ArrayList<>());
        EvalCode code = new EvalCode();
        code.setLanguage("");
        code.setSource("");
        code.setTimeoutSeconds(0);

        judgement.setCode(code);
        EvalScoreField score = new EvalScoreField();
        score.setDataType("");
        score.setMin(0.0);
        score.setMax(0.0);
        score.setEnumValues(new ArrayList<>());
        score.setMultiSelect(false);
        score.setRule("");

        judgement.setScore(score);

        CreateEvaluatorRequest createEvaluatorRequest = new CreateEvaluatorRequest();
        createEvaluatorRequest.setName("");
        createEvaluatorRequest.setDescription("");
        createEvaluatorRequest.setTags(new ArrayList<>());
        createEvaluatorRequest.setMethod("");
        createEvaluatorRequest.setGranules(new ArrayList<>());
        createEvaluatorRequest.setJudgement(judgement);
        try {
            CreateEvaluatorResponse response = client.createEvaluator(createEvaluatorRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
