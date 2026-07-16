// Jenkinsfile — Demo QA pipeline (Calculator unit tests + Selenium smoke test)
// Designed to run on a fresh local Jenkins install with only these plugins:
//   Git, Pipeline, Maven Integration, JUnit (JUnit ships with Jenkins core)
// No Slack / SonarQube / Allure required — this is the "day one" version.
// Chrome must be installed on whichever machine runs the agent (WebDriverManager
// handles the matching chromedriver binary automatically).

pipeline {

    agent any

    tools {
        maven 'Maven-3.9'   // Manage Jenkins > Tools > Maven installations — name must match
        jdk   'JDK-21'      // Manage Jenkins > Tools > JDK installations — name must match
    }

    options {
        timestamps()
        timeout(time: 20, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Pulling source code...'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling project...'
                bat 'mvn -B clean compile'
            }
        }

        stage('Unit Tests') {
            steps {
                echo 'Running Calculator unit tests...'
                bat 'mvn -B test -Dtest=CalculatorTest'
            }
            post {
                always {
                    junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true
                }
            }
        }

        stage('Selenium Smoke Suite') {
            steps {
                echo 'Running headless Selenium smoke tests...'
                bat 'mvn -B test -DsuiteXmlFile=testng.xml -Dtest=GoogleSearchTest'
            }
            post {
                always {
                    junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true
                }
            }
        }

        stage('Archive Artifacts') {
            steps {
                archiveArtifacts artifacts: 'target/surefire-reports/**', fingerprint: true, allowEmptyArchive: true
            }
        }
    }

    post {
        success {
            echo "✅ Build #${env.BUILD_NUMBER} passed. All stages green."
        }
        failure {
            echo "❌ Build #${env.BUILD_NUMBER} failed — check the stage logs above for which step broke."
        }
        always {
            echo 'Pipeline finished.'
        }
    }
}
