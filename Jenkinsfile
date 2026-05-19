pipeline {
    agent any

    environment {
        JAVA_HOME = '/usr/lib/jvm/java-11'
        MAVEN_HOME = '/usr/share/maven'
        PATH = "${MAVEN_HOME}/bin:${JAVA_HOME}/bin:${PATH}"
        BRANCH_NAME = "${GIT_BRANCH.split('/')[-1]}"
    }

    options {
        timestamps()
        timeout(time: 1, unit: 'HOURS')
        disableConcurrentBuilds()
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    parameters {
        choice(name: 'ENVIRONMENT', choices: ['dev', 'qa', 'prod'], description: 'Select environment')
        choice(name: 'BROWSER', choices: ['chrome', 'firefox'], description: 'Select browser')
        booleanParam(name: 'SKIP_TESTS', defaultValue: false, description: 'Skip test execution')
    }

    stages {
        stage('Preparation') {
            steps {
                script {
                    echo "========== PIPELINE STARTED =========="
                    echo "Branch: ${BRANCH_NAME}"
                    echo "Environment: ${ENVIRONMENT}"
                    echo "Timestamp: ${BUILD_TIMESTAMP}"
                }

                // Clean workspace
                deleteDir()

                // Checkout code
                checkout scm
            }
        }

        stage('Maven Build') {
            steps {
                script {
                    echo "========== MAVEN BUILD STARTED =========="
                    sh 'mvn --version'
                    sh 'java -version'

                    sh 'mvn clean install -DskipTests'
                }
            }
        }

        stage('Code Quality') {
            when {
                expression { env.BRANCH_NAME == 'main' || env.BRANCH_NAME == 'develop' }
            }
            steps {
                script {
                    echo "========== CODE QUALITY CHECK =========="
                    // Add SonarQube analysis
                    // sh 'mvn sonar:sonar'
                }
            }
        }

        stage('Unit Tests') {
            steps {
                script {
                    echo "========== UNIT TESTS STARTED =========="
                    sh 'mvn test -Denv=${ENVIRONMENT} -DskipITs'
                }
            }
        }

        stage('API Tests') {
            when {
                expression { !params.SKIP_TESTS }
            }
            steps {
                script {
                    echo "========== API TESTS STARTED =========="
                    sh 'mvn test -Denv=${ENVIRONMENT}'
                }
            }
        }

        stage('Generate Reports') {
            steps {
                script {
                    echo "========== GENERATING REPORTS =========="

                    // Publish HTML reports
                    publishHTML([
                        reportDir: 'target/reports',
                        reportFiles: 'extent-reports.html',
                        reportName: 'Extent Report'
                    ])

                    // Generate Allure report
                    sh 'mvn allure:report'
                }
            }
        }

        stage('Archive Artifacts') {
            steps {
                script {
                    echo "========== ARCHIVING ARTIFACTS =========="

                    archiveArtifacts artifacts: 'target/reports/**/*.html',
                                     allowEmptyArchive: true

                    archiveArtifacts artifacts: 'target/logs/**/*.log',
                                     allowEmptyArchive: true

                    archiveArtifacts artifacts: 'target/surefire-reports/**/*.xml',
                                     allowEmptyArchive: true
                }
            }
        }

        stage('Notifications') {
            steps {
                script {
                    echo "========== SENDING NOTIFICATIONS =========="

                    // Send email notification
                    emailext(
                        subject: "Build ${BUILD_NUMBER} - API Framework Tests",
                        body: """
                            Build Status: ${BUILD_STATUS}
                            Build Number: ${BUILD_NUMBER}
                            Branch: ${BRANCH_NAME}
                            Environment: ${ENVIRONMENT}

                            Check console output at ${BUILD_URL} to view the results.
                        """,
                        to: 'team@example.com',
                        mimeType: 'text/html'
                    )
                }
            }
        }
    }

    post {
        always {
            script {
                echo "========== POST BUILD ACTIONS =========="

                // Publish test results
                junit 'target/surefire-reports/*.xml', allowEmptyResults: true

                // Cleanup
                sh 'mvn clean'
            }
        }

        success {
            script {
                echo "========== BUILD SUCCESSFUL =========="
                // Send success notification
            }
        }

        failure {
            script {
                echo "========== BUILD FAILED =========="
                // Send failure notification
                emailext(
                    subject: "Build ${BUILD_NUMBER} FAILED - API Framework Tests",
                    body: "Build failed. Check console output at ${BUILD_URL}",
                    to: 'team@example.com',
                    mimeType: 'text/html'
                )
            }
        }

        unstable {
            script {
                echo "========== BUILD UNSTABLE =========="
            }
        }
    }
}

