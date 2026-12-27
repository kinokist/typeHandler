package com.project.config;

import javax.annotation.PostConstruct;

import org.springframework.context.annotation.Configuration;

import com.project.crypto.CryptoProvider;
import com.project.crypto.CryptoService;
import com.project.crypto.KsignCryptoService;

@Configuration
public class MyBatisConfig {

    @PostConstruct
    public void initializeCryptoProvider() {
        CryptoService cryptoService = new KsignCryptoService();
        CryptoProvider.initialize(cryptoService);
    }
}
