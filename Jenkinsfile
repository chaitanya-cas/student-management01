pipeline {

    agent any

    tools {
        jdk 'JDK25'
        maven 'Maven'
    }

    stages {

        // Stage 1: Checkout
        stage('Checkout') {
            steps {
                echo 'Checking out source code'
                checkout scm
            }
        }

        // Stage 2: Build
        stage('Build') {
            steps {
                echo 'Compiling Spring Boot Application'
                bat 'mvn clean compile'
            }
        }

        // Stage 3: Test
        stage('Test') {
            steps {
                echo 'Running JUnit Test Cases'
                bat 'mvn test'
            }
        }

        // Stage 4: Package
        stage('Package') {
            steps {
                echo 'Packaging Spring Boot Application'
                bat 'mvn package -DskipTests'
            }
        }

        // Stage 5: Docker Build
        stage('Docker Build') {
            steps {
                echo 'Building Versioned Docker Image'

                bat '''
                    docker build -t student-management:v%BUILD_NUMBER% .
                '''
            }
        }

        // Stage 6: Deploy
        stage('Deploy') {
            steps {
                echo 'Deploying Versioned Docker Image'

                bat '''
                    set "IMAGE_TAG=v%BUILD_NUMBER%"
                    docker compose up -d
                '''
            }
        }

        // Stage 7: Docker Cleanup
        stage('Docker Cleanup') {
            steps {
                echo 'Removing Unused Docker Images'

                bat '''
                    docker image prune -f
                '''
            }
        }
    }

    // Post-build actions
    post {

        success {
            echo 'CI/CD Pipeline Completed Successfully!'

            emailext(
                subject: "SUCCESS: ${env.JOB_NAME} - Build #${env.BUILD_NUMBER}",

                body: """
                    <h2>Build Successful!</h2>
                    <p>Project: ${env.JOB_NAME}</p>
                    <p>Build Number: ${env.BUILD_NUMBER}</p>
                    <p>Status: SUCCESS</p>
                    <p>Student Management CI/CD completed successfully.</p>
                """,

                from: 'chaitanyasakrate@gmail.com',
                to: 'chaitanyasakrate@gmail.com'
            )
        }

        failure {
            echo 'CI/CD Pipeline Failed!'

            emailext(
                subject: "FAILED: ${env.JOB_NAME} - Build #${env.BUILD_NUMBER}",

                body: """
                    <h2>Build Failed!</h2>
                    <p>Project: ${env.JOB_NAME}</p>
                    <p>Build Number: ${env.BUILD_NUMBER}</p>
                    <p>Status: FAILURE</p>
                    <p>Please check Jenkins Console Output.</p>
                """,

                from: 'chaitanyasakrate@gmail.com',
                to: 'chaitanyasakrate@gmail.com'
            )
        }

        always {
            echo 'Pipeline Execution Finished'
        }
    }
}
