// 가상 MES 서비스 파이프라인 예시. SpecRoute 관련 단계는 'SpecRoute 코드 분석' 하나다.
// - 분석은 이 저장소 안에서 돌고, SpecRoute 에는 결과(operation 별 호출 경로·코드 조각·해시)만 보낸다.
//   → SpecRoute 서버는 저장소 권한이 필요 없다 (ARCHITECTURE §8.5).
// - 배포가 끝난 뒤에 보낸다. SpecRoute 는 받는 즉시 명세(/v3/api-docs)를 다시 읽으므로 배포 알림을 겸한다.
// - SpecRoute 가 내려가 있어도 배포는 실패시키지 않는다(--strict 를 빼 둠).
pipeline {
  agent any
  environment {
    SPECROUTE_URL      = 'http://specroute.example.internal:8080'
    SPECROUTE_ANALYZER = '/opt/specroute/specroute-analyzer.jar'   // 사내 Nexus 에서 받아 에이전트에 배포
    SPECROUTE_INGEST_TOKEN = credentials('specroute-ingest-token')  // SpecRoute 백엔드의 같은 이름 환경변수와 일치
  }
  stages {
    stage('빌드') {
      steps { sh 'mvn -B -DskipTests package' }
    }
    stage('배포') {
      when { branch 'main' }
      steps { sh './deploy.sh'   /* 사내 배포 절차. SPECROUTE_COMMIT=${GIT_COMMIT} 를 넘기면 명세에 배포 커밋이 실린다 */ }
    }
    stage('SpecRoute 코드 분석') {
      when { branch 'main' }
      steps {
        sh 'java -jar $SPECROUTE_ANALYZER --service mes-service --push $SPECROUTE_URL'
        archiveArtifacts artifacts: 'specroute-analysis.json', allowEmptyArchive: true
      }
    }
  }
}
