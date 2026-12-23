package com.baidubce.waf;

import com.baidubce.waf.models.InstanceListRequest;
import com.baidubce.waf.models.InstanceListResponse;
import org.junit.Test;
import org.junit.Before;
import com.baidubce.BceClientConfiguration;
import com.baidubce.auth.DefaultBceCredentials;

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
}
