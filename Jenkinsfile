// Declarative pipeline. Tool names ('Maven3', 'JDK17') must match your Jenkins Global Tool Configuration.
pipeline {
    agent any

    tools {
        maven 'Maven3'
        jdk 'JDK17'
    }

    parameters {
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Browser to run')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run headless')
        string(name: 'GRID_URL', defaultValue: '', description: 'Selenium Grid URL; leave empty to run locally')
    }

    stages {
        stage('Test') {
            steps {
                sh "mvn -B -ntp clean test -Dbrowser=${params.BROWSER} -Dheadless=${params.HEADLESS} -DgridUrl=${params.GRID_URL}"
            }
        }
    }

    post {
        always {
            junit 'target/surefire-reports/*.xml'
            archiveArtifacts artifacts: 'target/screenshots/**', allowEmptyArchive: true
        }
    }
}
