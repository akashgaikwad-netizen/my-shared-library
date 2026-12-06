def call() {
    withSonarQubeEnv('SonarQube') {
        sh '''
            mvn org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
                -Dsonar.projectKey=employee-api \
                -Dsonar.projectName=employee-api
        '''
    }
}
