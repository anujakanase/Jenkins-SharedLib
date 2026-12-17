
def call(String Project, String ImageTag, String DockerHubUser) {
    withCredentials([usernamePassword(
        credentialsId: 'docker',
        passwordVariable: 'dockerhubpass',
        usernameVariable: 'credentialUser'
    )]) {
        sh '''
            echo "$dockerhubpass" | docker login -u "$credentialUser" --password-stdin
        '''
    }
    sh "docker push ${DockerHubUser}/${Project}:${ImageTag}"
}
