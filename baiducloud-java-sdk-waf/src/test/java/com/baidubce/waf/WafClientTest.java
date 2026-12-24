package com.baidubce.waf;

import com.baidubce.waf.models.CustomRuleListRequest;
import com.baidubce.waf.models.CustomRuleListResponse;
import com.baidubce.waf.models.DomainListRequest;
import com.baidubce.waf.models.DomainListResponse;
import com.baidubce.waf.models.InstanceListRequest;
import com.baidubce.waf.models.InstanceListResponse;
import com.baidubce.waf.models.WhiteRuleListRequest;
import com.baidubce.waf.models.WhiteRuleListResponse;
import org.junit.Test;
import org.junit.Before;
import com.baidubce.BceClientConfiguration;
import com.baidubce.auth.DefaultBceCredentials;
import java.util.ArrayList;

/**
 * API tests for WafClient
 */
public class WafClientTest {

    private static final String AK = "";
    private static final String SK = "";
    private WafClient wafClient;

    @Before
    public void setUp() {
        BceClientConfiguration config = new BceClientConfiguration();

        // ==== AK/SK 鉴权 ====
        config.setCredentials(new DefaultBceCredentials(AK, SK));

        wafClient = new WafClient(config);
    }

    /**
     * customRuleList
     *
     */
    @Test
    public void customRuleListTest() {
        CustomRuleListRequest customRuleListRequest = new CustomRuleListRequest();
        customRuleListRequest.setPageNo(0);
        customRuleListRequest.setPageSize(0);
        customRuleListRequest.setAction("");
        customRuleListRequest.setWafSwitch(0);
        customRuleListRequest.setSubdomain(new ArrayList<>());
        customRuleListRequest.setRuleID("");
        customRuleListRequest.setRuleName("");
        CustomRuleListResponse response = wafClient.customRuleList(customRuleListRequest);
        System.out.println(response);
    }
    /**
     * domainList
     *
     */
    @Test
    public void domainListTest() {
        DomainListRequest domainListRequest = new DomainListRequest();
        domainListRequest.setPageNo(0);
        domainListRequest.setPageSize(0);
        domainListRequest.setWafType("");
        domainListRequest.setInstanceName("");
        domainListRequest.setInstanceID("");
        domainListRequest.setSubdomain("");
        domainListRequest.setDefenseSwitch(0);
        domainListRequest.setHcStatus(0);
        DomainListResponse response = wafClient.domainList(domainListRequest);
        System.out.println(response);
    }
    /**
     * instanceList
     *
     */
    @Test
    public void instanceListTest() {
        InstanceListRequest instanceListRequest = new InstanceListRequest();
        instanceListRequest.setDomain("");
        instanceListRequest.setPageNo("");
        instanceListRequest.setPageSize("");
        instanceListRequest.setStatus(0);
        instanceListRequest.setInstanceName("");
        instanceListRequest.setInstanceId("");
        instanceListRequest.setWafType("");
        InstanceListResponse response = wafClient.instanceList(instanceListRequest);
        System.out.println(response);
    }
    /**
     * whiteRuleList
     *
     */
    @Test
    public void whiteRuleListTest() {
        WhiteRuleListRequest whiteRuleListRequest = new WhiteRuleListRequest();
        whiteRuleListRequest.setPageNo(0);
        whiteRuleListRequest.setPageSize(0);
        whiteRuleListRequest.setWafSwitch(0);
        whiteRuleListRequest.setSubdomain(new ArrayList<>());
        whiteRuleListRequest.setRuleID("");
        whiteRuleListRequest.setRuleName("");
        WhiteRuleListResponse response = wafClient.whiteRuleList(whiteRuleListRequest);
        System.out.println(response);
    }
}
