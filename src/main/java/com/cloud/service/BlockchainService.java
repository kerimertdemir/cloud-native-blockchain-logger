package com.cloud.service;

import com.cloud.config.Web3jConfig;
import org.web3j.protocol.core.methods.response.EthSendTransaction;
import org.web3j.protocol.core.methods.response.TransactionReceipt;
import java.util.Optional;

public class BlockchainService {

    private final Web3jConfig config;

    private static final String CONTRACT_BYTECODE = 
            "608060405234801561001057600080fd5b5061013a806100206000396000f3fe60806040523480156" +
            "1001057600080fd5b50600436106100365760003560e01c80634e7d17ee1461003b5780636d4ce10" +
            "71461005b575b600080fd5b60405180604001604052806000815250610059610077565b005b34801" +
            "561006757600080fd5b506100716100cd565b60405161006e91906100f9565b60405180910390f35" +
            "b600080546040518060200160405280600081525090600019169081146100c557805160ff1680610" +
            "0b557602002602001907f290e7353ac5e52c75f2a29218d748728c6104247931346af193b5653540" +
            "30c4f90810190565b5090565b9050565b90506000805460405180602001604052806000815250906" +
            "00019169081146100f557805160ff16806100e557602002602001907f290e7353ac5e52c75f2a292" +
            "18d748728c6104247931346af193b565354030c4f90810190565b5090565b905090565b929150505" +
            "6fea2646970667358221220a2cb70560f78997a008cda289be135688f9189ef7bd66085ba1f531c36" +
            "7daec364736f6c63430008120033";

    public BlockchainService(Web3jConfig config) {
        this.config = config;
    }

    public String deploySmartContract() throws Exception {
        System.out.println("[INFO] Akilli sozlesme blockchain agina gonderiliyor...");

        org.web3j.protocol.core.methods.request.Transaction transaction = 
                org.web3j.protocol.core.methods.request.Transaction.createContractTransaction(
                        config.getWalletAddress(),
                        null, 
                        org.web3j.tx.gas.DefaultGasProvider.GAS_PRICE,
                        org.web3j.tx.gas.DefaultGasProvider.GAS_LIMIT,
                        null, 
                        CONTRACT_BYTECODE
                );

        EthSendTransaction response = config.getWeb3j().ethSendTransaction(transaction).send();
        
        if (response.hasError()) {
            throw new RuntimeException("Blockchain Ag Hatasi: " + response.getError().getMessage());
        }

        String txHash = response.getTransactionHash();
        System.out.println("[INFO] Islem blockchain'e iletildi. Hash: " + txHash);
        System.out.println("[INFO] Islem makbuzu bekleniyor...");

 
        Optional<TransactionReceipt> receipt = Optional.empty();
        for (int i = 0; i < 10; i++) {
            receipt = config.getWeb3j().ethGetTransactionReceipt(txHash).send().getTransactionReceipt();
            if (receipt.isPresent()) {
                break;
            }
            Thread.sleep(1000);
        }

        TransactionReceipt txReceipt = receipt.orElseThrow(() -> 
                new RuntimeException("Islem ag tarafindan zamaninda onaylanmadi (Timeout)."));

        return txReceipt.getContractAddress();
    }
}