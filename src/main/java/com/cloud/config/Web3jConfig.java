package com.cloud.config;

import okhttp3.OkHttpClient;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.http.HttpService;
import java.util.concurrent.TimeUnit;

public class Web3jConfig {

    private final Web3j web3j;
    private final Credentials credentials;
    private final String walletAddress;

    private static final String RPC_URL = "http://YOUR_AWS_EC2_PUBLIC_IP:7545";
    
    private static final String PRIVATE_KEY = "YOUR_GANACHE_PRIVATE_KEY_HERE";

    public Web3jConfig() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.connectTimeout(30, TimeUnit.SECONDS);
        builder.readTimeout(30, TimeUnit.SECONDS);
        builder.writeTimeout(30, TimeUnit.SECONDS);
        OkHttpClient client = builder.build();

        this.web3j = Web3j.build(new HttpService(RPC_URL, client, false));
        if (PRIVATE_KEY.startsWith("YOUR_")) {
            this.credentials = null;
            this.walletAddress = "0x0000000000000000000000000000000000000000";
        } else {
            this.credentials = Credentials.create(PRIVATE_KEY);
            this.walletAddress = credentials.getAddress();
        }
    }

    public Web3j getWeb3j() { return web3j; }
    public Credentials getCredentials() { return credentials; }
    public String getWalletAddress() { return walletAddress; }
}