package com.baidubce.kms.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.kms.KmsClient;
import com.baidubce.kms.models.ImportAsymmetricKeyRequest;
import com.baidubce.kms.models.EncryptedSm2Key;
import com.baidubce.kms.models.EncryptedRsaKey;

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
        EncryptedRsaKey encryptedRsaKey = new EncryptedRsaKey();
        encryptedRsaKey.setPublicKeyDer("");
        encryptedRsaKey.setEncryptedD("");
        encryptedRsaKey.setEncryptedP("");
        encryptedRsaKey.setEncryptedQ("");
        encryptedRsaKey.setEncryptedDp("");
        encryptedRsaKey.setEncryptedDq("");
        encryptedRsaKey.setEncryptedQinv("");

        EncryptedSm2Key encryptedSm2Key = new EncryptedSm2Key();
        encryptedSm2Key.setPublicKeyDer("");
        encryptedSm2Key.setEncryptedPrivateKey("");

        ImportAsymmetricKeyRequest importAsymmetricKeyRequest = new ImportAsymmetricKeyRequest();
        importAsymmetricKeyRequest.setKeyId("");
        importAsymmetricKeyRequest.setImportToken("");
        importAsymmetricKeyRequest.setEncryptedKeyEncryptionKey("");
        importAsymmetricKeyRequest.setAsymmetricKeySpec("");
        importAsymmetricKeyRequest.setAsymmetricKeyUsage("");
        importAsymmetricKeyRequest.setEncryptedRsaKey(encryptedRsaKey);
        importAsymmetricKeyRequest.setEncryptedSm2Key(encryptedSm2Key);
        try {
            client.importAsymmetricKey(importAsymmetricKeyRequest);
        } catch (BceClientException e) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            System.out.println(e.getMessage());
        }
    }
}
