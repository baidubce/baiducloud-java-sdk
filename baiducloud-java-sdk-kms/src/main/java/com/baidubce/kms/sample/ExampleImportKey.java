package com.baidubce.kms.sample;

import com.baidubce.kms.models.ImportKeyRequest;

public class ExampleImportKey {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            ImportKeyRequest request = new ImportKeyRequest()
                    .setKeyId(KmsSample.required("KMS_KEY_ID"))
                    .setImportToken(KmsSample.required("KMS_IMPORT_TOKEN"))
                    .setEncryptedKey(KmsSample.required("KMS_ENCRYPTED_KEY"))
                    .setKeySpec("AES_256")
                    .setKeyUsage("ENCRYPT_DECRYPT");
            client.importKey(request);
            System.out.println("ImportKey completed");
        });
    }
}
