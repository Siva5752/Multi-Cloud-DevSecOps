pipeline {

    agent any

    tools {
        jdk 'JDK21'
    }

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
                sh 'docker build -t multi-cloud-devsecops:v1 -f docker/Dockerfile .'
            }
        }
    }

    post {
        success {
            echo 'CI/CD Pipeline completed successfully!'
        }

        failure {
            echo 'CI/CD Pipeline failed. Check the logs.'
        }
    }
}
