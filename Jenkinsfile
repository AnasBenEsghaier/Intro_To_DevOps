pipeline {
    agent any

    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }

    environment {
        BACKEND_IMAGE = 'anasbensgh10/studentmang-backend'
	SONAR_URL = 'http://192.168.33.10:9000'    
}

    stages {
        stage('Checkout Code') {
            steps {
                git branch: 'Anas_sgh',
                    credentialsId: 'Github_Token',
                    url: 'https://github.com/AnasBenEsghaier/Intro_To_DevOps.git'
            }
        }

        stage('Build & Package Backend') {
            steps {
                dir('backend') {
                    sh 'mvn clean package -DskipTests'
                }
            }
        }

	stage('SonarQube Analysis') {
        	steps {
            		withCredentials([string(credentialsId: 'sonarqube-token', variable: 'SONAR_TOKEN')]) {
                		dir('backend') {
                    			sh '''
                        		mvn sonar:sonar \
                          		-Dsonar.projectKey=studentmang-backend \
                          		-Dsonar.host.url=$SONAR_URL \
                          		-Dsonar.token=$SONAR_TOKEN
                    			'''
                		}
            		}
        	}
    }	

        stage('Docker Build Image') {
            steps {
                dir('backend') {
                    sh 'docker build -t $BACKEND_IMAGE:latest .'
                }
            }
        }

        stage('Docker Push Image') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-creds',
                    usernameVariable: 'DH_USER',
                    passwordVariable: 'DH_PASS'
                )]) {
                    sh '''
                        printf '%s' "$DH_PASS" | docker login -u "$DH_USER" --password-stdin
                        docker push "$BACKEND_IMAGE:latest"
                    '''
		}
            }
        }

        stage('Deploy Backend & MySQL') {
            steps {
                sh 'docker compose up -d --remove-orphans'
            }
        }
    }

    post {
        always {
            sh 'docker logout || true'
        }
    }
}
