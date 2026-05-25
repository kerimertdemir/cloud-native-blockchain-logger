package com.cloud;

import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;
import software.amazon.awssdk.services.dynamodb.model.PutItemRequest;
import java.util.HashMap;
import java.util.Map;

public class DynamoDBManager {

    private static DynamoDbClient ddb;
    private static final String TABLE_NAME = "contract_logs";

    public static void initDatabase() {
        try {
            ddb = DynamoDbClient.builder()
                    .region(Region.EU_NORTH_1)
                    .build();
            System.out.println("[AWS INFO] DynamoDB bağlantısı başarıyla başlatıldı.");
        } catch (Exception e) {
            System.out.println("[AWS HATA] DynamoDB başlatılamadı: " + e.getMessage());
        }
    }

    public static void saveContractLog(String contractAddress, String deployerAddress) {
        try {
            if (ddb == null) initDatabase();

            Map<String, AttributeValue> itemValues = new HashMap<>();
            itemValues.put("contract_address", AttributeValue.builder().s(contractAddress).build());
            itemValues.put("deployer_address", AttributeValue.builder().s(deployerAddress).build());
            itemValues.put("deploy_time", AttributeValue.builder().s(String.valueOf(System.currentTimeMillis())).build());

            PutItemRequest request = PutItemRequest.builder()
                    .tableName(TABLE_NAME)
                    .item(itemValues)
                    .build();

            ddb.putItem(request);
            System.out.println("[AWS DYNAMODB SUCCESS] Kontrat verileri AWS DynamoDB tablosuna başarıyla kaydedildi!");
            
        } catch (Exception e) {
            System.out.println("[AWS DYNAMODB HATA] Veri buluta yazılamadı: " + e.getMessage());
            System.out.println("[İPUCU] Bilgisayarında AWS CLI kimlik doğrulaması (Credentials) eksik olabilir.");
        }
    }
}