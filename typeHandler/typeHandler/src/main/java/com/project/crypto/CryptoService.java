package com.project.crypto;

/**
 * 암복호화 서비스 인터페이스.
 * 실제 Ksign 연동 구현은 KsignCryptoService에서 수행합니다.
 */
public interface CryptoService {
    String encrypt(String plainText);
    String decrypt(String cipherText);
}
