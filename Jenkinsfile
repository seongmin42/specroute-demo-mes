// 가상 MES 서비스 파이프라인. SpecRoute 관련 단계는 'SpecRoute 코드 분석' 하나다.
// - 분석은 이 저장소 안에서 돌고, SpecRoute 에는 결과(operation 별 호출 경로·코드 조각·해시)만 보낸다 → SpecRoute 는 저장소 권한이 필요 없다.
// - 배포 뒤에 보낸다. SpecRoute 는 받는 즉시 명세(/v3/api-docs)를 다시 읽으므로 배포 알림을 겸한다.
// - SpecRoute 가 내려가 있어도 배포는 실패시키지 않는다(분석기 기본 동작, --strict 를 빼 둠).
//
// Jenkins 전역 환경변수(관리자가 설정):
//   SPECROUTE_URL            SpecRoute 주소
//   SPECROUTE_ANALYZER       specroute-analyzer.jar 위치 (사내 Nexus 에서 받아 에이전트에 배치)
//   DEPLOY_SCRIPT            배포 스크립트 (로컬 시연: SpecRoute 저장소의 scripts/demo-deploy.sh)
//   SPECROUTE_INGEST_TOKEN   (선택) SpecRoute 수신 토큰 — 운영에서는 Credentials 로 주입
pipeline {
  agent any
  options { disableConcurrentBuilds() }
  stages {
    stage('빌드') {
      steps { sh 'mvn -B -q -DskipTests package' }
    }
    stage('배포') {
      steps { sh '"$DEPLOY_SCRIPT" target/mes-service-0.1.0.jar "$GIT_COMMIT"' }
    }
    stage('SpecRoute 코드 분석') {
      steps {
        sh 'java -jar "$SPECROUTE_ANALYZER" --service mes-service --push "$SPECROUTE_URL"'
        archiveArtifacts artifacts: 'specroute-analysis.json', allowEmptyArchive: true
      }
    }
  }
}
