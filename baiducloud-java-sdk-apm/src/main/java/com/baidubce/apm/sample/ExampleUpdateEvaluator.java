package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.UpdateEvaluatorRequest;
import com.baidubce.apm.models.EvalCode;
import com.baidubce.apm.models.EvalScoreField;
import com.baidubce.apm.models.UpdateEvaluatorResponse;
import com.baidubce.apm.models.EvalJudgementRequest;
import java.util.ArrayList;

public class ExampleUpdateEvaluator {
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

        UpdateEvaluatorRequest updateEvaluatorRequest = new UpdateEvaluatorRequest();
        updateEvaluatorRequest.setId("");
        updateEvaluatorRequest.setName("");
        updateEvaluatorRequest.setDescription("");
        updateEvaluatorRequest.setTags(new ArrayList<>());
        updateEvaluatorRequest.setMethod("");
        updateEvaluatorRequest.setGranules(new ArrayList<>());
        updateEvaluatorRequest.setJudgement(judgement);
        try {
            UpdateEvaluatorResponse response = client.updateEvaluator(updateEvaluatorRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
