pipeline {

    agent any

    stages {

        stage('Git Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Maven Build') {
            steps {
                sh 'mvn clean package -f application/pom.xml'
            }
        }

        stage('Unit Testing') {
            steps {
                sh 'mvn test -f application/pom.xml'
            }
        }

        stage('Docker Build') {
            steps {
                sh '/Docker/host/bin/docker.exe build -t multi-cloud-devsecops:v4 -f docker/Dockerfile .'
            }
        }

        stage('Trivy Security Scan') {
            steps {
                sh 'trivy image multi-cloud-devsecops:v4'
            }
        }

    }

    post {
        success {
            echo 'DevSecOps CI/CD Pipeline completed successfully!'
        }

        failure {
            echo 'Pipeline failed. Check the logs.'
        }
    }
}
