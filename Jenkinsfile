pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                sh 'mvn clean package'
            }
        }

        stage('Docker') {
            steps {
                sh 'docker build -t event-app .'
            }
        }

        stage('Run') {
            steps {
                sh 'docker run -d -p 8082:8080 event-app'
            }
        }
    }
}