# mes-service (가상 생산관리 API)

SpecRoute 시연용 **가상** MES 서비스다. 실제 시스템·고객·업무 데이터와 무관하다.

- Spring Boot 3.5 · MyBatis · H2(메모리) · springdoc — SI 관례(Controller → Service → ServiceImpl → Mapper → XML)를 따른다.
- 작업지시 · 생산실적 · 품질 · 설비 · 자재, operation 21개. 일부러 헷갈리는 쌍을 넣었다(취소 ↔ 보류, 고장 신고 ↔ 정비 요청, 실적 정정 ↔ 작업지시 수정).
- `/v3/api-docs` 의 `info.x-specroute-build.commit` 에 배포 커밋이 실린다(`SPECROUTE_COMMIT` 환경변수).
- `Jenkinsfile` 의 'SpecRoute 코드 분석' 단계가 호출 경로 분석 결과를 SpecRoute 로 보낸다. 라우팅 힌트는 이 저장소에 두지 않는다.

```bash
mvn -DskipTests package && java -jar target/mes-service-0.1.0.jar   # http://localhost:8081/v3/api-docs
```

빌드에는 `io.specroute:specroute-springdoc:0.1.0` 이 필요하다(SpecRoute 저장소의 `libs/` 에서 `mvn install`).
