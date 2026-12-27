Java + MyBatis TypeHandler 암복호화 샘플

1. 이 폴더의 src/main/java, src/main/resources 내용을 기존 프로젝트에 복사합니다.
2. com.project 패키지명은 실제 프로젝트 패키지명으로 변경합니다.
3. KsignCryptoService.java의 encryptWithKsign(), decryptWithKsign()을
   실제 Ksign SDK 또는 Agent 연동 코드로 구현합니다.
4. MyBatis 설정에서 mybatis-config.xml이 실제로 로딩되는지 확인합니다.
   Spring Boot에서는 mybatis.config-location 설정 또는 SqlSessionFactory 설정이 필요합니다.
5. UserMapper.xml의 TB_USER 및 컬럼명은 실제 DB 스키마에 맞게 변경합니다.
6. INSERT/UPDATE 파라미터와 SELECT resultMap에 지정된 컬럼만 암복호화됩니다.

필수 의존성(프로젝트 버전에 맞춰 추가):
- MyBatis
- Spring Context / Spring TX
- javax.annotation-api (Java 8 및 Spring 5 계열 예시)
  Spring 6 / Spring Boot 3에서는 MyBatisConfig의 javax.annotation.PostConstruct를
  jakarta.annotation.PostConstruct로 변경합니다.

주의:
- 이 샘플은 Ksign 실제 API를 알 수 없어 Ksign 호출부를 미구현 예외로 남겼습니다.
- 암호화 구현 전 운영 DB에 적용하지 마세요.
- CryptoProvider 초기화가 TypeHandler 생성보다 먼저 수행되는지 확인하세요.
- MyBatis가 TypeHandler를 Spring 초기화 이전에 생성하는 구성이라면,
  SqlSessionFactory 생성 전에 CryptoProvider를 초기화하도록 설정 순서를 조정해야 합니다.
- DB 컬럼 길이, 기존 평문 데이터, 암호문 버전/키 식별 및 복호화 실패 정책을 검토하세요.
