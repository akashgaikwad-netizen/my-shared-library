def call() {

    withSonarQubeEnv('SonarQube') {

        sh """
            mvn clean verify sonar:sonar \
            -Dsonar.projectKey=employee-api \
            -Dsonar.projectName=employee-api
        """
    }
}
