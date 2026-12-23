package com.baidubce.kms.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.BceServiceException;
import com.baidubce.Protocol;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.kms.KmsClient;

import java.util.function.Consumer;

/** Shared configuration for the examples. Use an isolated test account for write operations. */
final class KmsSample {
    private KmsSample() {
    }

    static String required(String name) {
        String value = System.getenv(name);
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Missing environment variable " + name);
        }
        return value;
    }

    static void run(Consumer<KmsClient> operation) {
        BceClientConfiguration config = new BceClientConfiguration();
        config.setProtocol(Protocol.HTTPS);
        config.setEndpoint(required("KMS_ENDPOINT"));
        config.setCredentials(new DefaultBceCredentials(
                required("BCE_ACCESS_KEY_ID"), required("BCE_SECRET_ACCESS_KEY")));
        KmsClient client = new KmsClient(config);
        try {
            operation.accept(client);
        } catch (BceServiceException e) {
            throw new IllegalStateException("KMS error " + e.getErrorCode() + ", request ID " + e.getRequestId());
        } catch (BceClientException e) {
            // A raw exception may contain data from the request or response.
            throw new IllegalStateException("KMS request failed");
        } finally {
            client.shutdown();
        }
    }
}
