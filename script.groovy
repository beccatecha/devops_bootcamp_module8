def buildJar() {
    echo 'building the application...'
    sh 'mvn package'
}

def buildImage() {
    echo "building the docker image..."
    withCredentials([usernamePassword(credentialsId: 'dockerhub-credentials', passwordVariable: 'PASSWORD', usernameVariable: 'USER')]) {
        sh 'docker build -t beccatecha/demo-app:jma-2.0 .'
        sh 'echo $PASSWORD | docker login -u $USER --password-stdin'
        sh 'docker push beccatecha/demo-app:jma-2.0'
    }
}

def deployApp() {
    echo 'deploying the application...'
}

return this
