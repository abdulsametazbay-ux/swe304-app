pipeline {
    agent any

    environment {
        JAVA_HOME = 'C:\\Program Files\\Microsoft\\jdk-21.0.13.103-hotspot'
        DOCKER_IMAGE = 'abdulsamet12/swe304-app:latest'
        KUBECONFIG = 'C:\\Users\\azbay\\.kube\\config'
    }

    stages {
        stage('Build Application') {
            steps {
                bat 'mvnw.cmd clean package -DskipTests'
            }
        }

        stage('Build Docker Image') {
            steps {
                bat 'docker build -t %DOCKER_IMAGE% .'
            }
        }

        stage('Push to Docker Hub') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds', usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
                    bat 'docker login -u "%DOCKER_USER%" -p "%DOCKER_PASS%"'
                    bat 'docker push %DOCKER_IMAGE%'
                }
            }
        }

        stage('Deploy to Minikube') {
            steps {
                bat 'kubectl apply -f deployment.yaml'
                bat 'kubectl rollout restart deployment/swe304-app'
            }
        }
    }
}