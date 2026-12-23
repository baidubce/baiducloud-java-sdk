package com.baidubce.kms.sample;

import com.baidubce.kms.models.ScheduleKeyDeletionRequest;
import com.baidubce.kms.models.ScheduleKeyDeletionResponse;

public class ExampleScheduleKeyDeletion {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            ScheduleKeyDeletionRequest request = new ScheduleKeyDeletionRequest()
                    .setKeyId(KmsSample.required("KMS_KEY_ID"))
                    .setPendingWindowInDays(7);
            ScheduleKeyDeletionResponse response = client.scheduleKeyDeletion(request);
            System.out.println(response.getDeletionDate());
        });
    }
}
