package com.baidubce.kms.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.kms.KmsClient;
import com.baidubce.kms.models.ImportAsymmetricKeyRequest;

public class ExampleImportAsymmetricKey {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        KmsClient client = new KmsClient(bceClientConfig);
        ImportAsymmetricKeyRequest importAsymmetricKeyRequest = new ImportAsymmetricKeyRequest();
        importAsymmetricKeyRequest.setKeyId("");
        importAsymmetricKeyRequest.setImportToken("");
        importAsymmetricKeyRequest.setEncryptedKeyEncryptionKey("");
        importAsymmetricKeyRequest.setAsymmetricKeySpec("");
        importAsymmetricKeyRequest.setAsymmetricKeyUsage("");
        importAsymmetricKeyRequest.setEncryptedRsaKey(null);
        importAsymmetricKeyRequest.setEncryptedRsaKeyPublicKeyDer("");
        importAsymmetricKeyRequest.setEncryptedRsaKeyEncryptedD("");
        importAsymmetricKeyRequest.setEncryptedRsaKeyEncryptedP("");
        importAsymmetricKeyRequest.setEncryptedRsaKeyEncryptedQ("");
        importAsymmetricKeyRequest.setEncryptedRsaKeyEncryptedDp("");
        importAsymmetricKeyRequest.setEncryptedRsaKeyEncryptedDq("");
        importAsymmetricKeyRequest.setEncryptedRsaKeyEncryptedQinv("");
        importAsymmetricKeyRequest.setEncryptedSm2Key(null);
        importAsymmetricKeyRequest.setEncryptedSm2KeyPublicKeyDer("");
        importAsymmetricKeyRequest.setEncryptedSm2KeyEncryptedPrivateKey("");
        try {
            client.importAsymmetricKey(importAsymmetricKeyRequest);
        } catch (BceClientException e) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            System.out.println(e.getMessage());
        }
    }
}
