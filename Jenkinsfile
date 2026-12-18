pipeline {

    agent any

    tools {
        jdk 'JDK25'
        maven 'Maven'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling Spring Boot Application'
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Running JUnit Test Cases'
                bat 'mvn test'
            }
        }

        stage('Package') {
            steps {
                echo 'Packaging Spring Boot Application'
                bat 'mvn package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                echo 'Building Docker Image'
                bat 'docker build -t student-management:v1 .'
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deploying Application'
                bat 'docker compose up -d --build'
            }
        }
    }

    post {
        success {
            echo 'CI/CD Pipeline Completed Successfully!'
        }

        failure {
            echo 'CI/CD Pipeline Failed!'
        }

        always {
            echo 'Pipeline Execution Finished'
        }
    }
}