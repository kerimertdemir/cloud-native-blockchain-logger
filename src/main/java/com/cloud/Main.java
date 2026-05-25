package com.cloud;

import com.cloud.config.Web3jConfig;
import com.cloud.service.BlockchainService;

public class Main {

    public static void main(String[] args) {
        System.out.println("=============================================");
        System.out.println("  BLOCKCHAIN DISTRIBUTED APPLICATION STARTED  ");
        System.out.println("=============================================");

        try {
            DynamoDBManager.initDatabase();

            Web3jConfig web3jConfig = new Web3jConfig();
            System.out.println("[SUCCESS] Blockchain agina baglanildi.");
            System.out.println("[INFO] Aktif Node Adresi: " + web3jConfig.getWalletAddress());

            BlockchainService blockchainService = new BlockchainService(web3jConfig);
            System.out.println("[INFO] Akilli sozlesme blockchain agina gonderiliyor...");
            String contractAddress = blockchainService.deploySmartContract();

            System.out.println("[SUCCESS] Akilli sozlesme basariyla yuklendi.");
            System.out.println("[DATA] Kontrat Adresi: " + contractAddress);
            
            DynamoDBManager.saveContractLog(contractAddress, web3jConfig.getWalletAddress());

            System.out.println("=============================================");
            System.out.println("       PROCESS COMPLETED SUCCESSFULLY        ");
            System.out.println("=============================================");

        } catch (Exception e) {
            System.out.println("[CRITICAL HATA] Proje akışı başarısız oldu: " + e.getMessage());
            e.printStackTrace();
        }
    }
}