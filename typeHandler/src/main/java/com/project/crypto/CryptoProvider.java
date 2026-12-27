package com.project.crypto;

/**
 * MyBatis TypeHandler에서 공통 CryptoService를 조회하기 위한 Provider.
 */
public final class CryptoProvider {

    private static volatile CryptoService cryptoService;

    private CryptoProvider() {
    }

    public static void initialize(CryptoService service) {
        if (service == null) {
            throw new IllegalArgumentException("CryptoService must not be null");
        }
        cryptoService = service;
    }

    public static CryptoService getInstance() {
        CryptoService service = cryptoService;
        if (service == null) {
            throw new IllegalStateException(
                "CryptoService is not initialized. Check MyBatisConfig."
            );
        }
        return service;
    }
}
