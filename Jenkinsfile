pipeline {
    agent any

    stages {

        stage('Build') {
            steps {
                echo 'Skipping Maven build (already built locally)'
            }
        }

        stage('Docker') {
            steps {
                echo 'Docker handled locally'
            }
        }

        stage('Deploy') {
            steps {
                echo 'Kubernetes already deployed'
            }
        }
    }
}