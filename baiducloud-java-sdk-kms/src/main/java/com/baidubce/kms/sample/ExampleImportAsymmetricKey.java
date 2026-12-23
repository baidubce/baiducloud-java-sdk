package com.baidubce.kms.sample;

import com.baidubce.kms.models.EncryptedRsaKey;
import com.baidubce.kms.models.ImportAsymmetricKeyRequest;
import com.baidubce.util.JsonUtils;

public class ExampleImportAsymmetricKey {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            ImportAsymmetricKeyRequest request = new ImportAsymmetricKeyRequest()
                    .setKeyId(KmsSample.required("KMS_KEY_ID"))
                    .setImportToken(KmsSample.required("KMS_IMPORT_TOKEN"))
                    .setEncryptedKeyEncryptionKey(KmsSample.required("KMS_ENCRYPTED_KEK"))
                    .setEncryptedRsaKey(JsonUtils.fromJsonString(
                            KmsSample.required("KMS_ENCRYPTED_RSA_KEY"), EncryptedRsaKey.class))
                    .setAsymmetricKeySpec("RSA_2048")
                    .setAsymmetricKeyUsage("ENCRYPT_DECRYPT");
            client.importAsymmetricKey(request);
            System.out.println("ImportAsymmetricKey completed");
        });
    }
}
