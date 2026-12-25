package com.project.crypto;

/**
 * Ksign 연동 어댑터.
 *
 * 주의:
 * 아래 encryptWithKsign/decryptWithKsign 메서드는 실제 Ksign SDK 또는
 * Agent 호출 코드로 교체해야 합니다. 현재는 미구현 상태에서 평문을
 * 암호문으로 오인하거나 그대로 저장하지 않도록 예외를 발생시킵니다.
 */
public class KsignCryptoService implements CryptoService {

    @Override
    public String encrypt(String plainText) {
        if (plainText == null || plainText.isEmpty()) {
            return plainText;
        }
        return encryptWithKsign(plainText);
    }

    @Override
    public String decrypt(String cipherText) {
        if (cipherText == null || cipherText.isEmpty()) {
            return cipherText;
        }
        return decryptWithKsign(cipherText);
    }

    private String encryptWithKsign(String plainText) {
        throw new UnsupportedOperationException(
            "Replace encryptWithKsign() with the actual Ksign SDK/Agent call."
        );
    }

    private String decryptWithKsign(String cipherText) {
        throw new UnsupportedOperationException(
            "Replace decryptWithKsign() with the actual Ksign SDK/Agent call."
        );
    }
}
