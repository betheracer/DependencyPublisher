plugins {
    id("maven-publish")
}

publishing {
    publications {

//        create<MavenPublication>("aarLibrary") {
//            groupId = "net.butterflytv.utils"
//            artifactId = "rtmp-client"
//            version = "3.1.0"
//            artifact(file("libs/rtmp-client-3.1.0.aar"))
//        }

//        create<MavenPublication>("aarLibrary") {
//            groupId = "no.nordicsemi.android"
//            artifactId = "dfu"
//            version = "1.5.2"
//            artifact(file("libs/dfu-1.5.2.aar"))
//        }

//        create<MavenPublication>("aarLibrary") {
//            groupId = "no.nordicsemi.android"
//            artifactId = "log"
//            version = "2.1.1"
//            artifact(file("libs/log-2.1.1.aar"))
//        }

//        create<MavenPublication>("aarLibrary") {
//            groupId = "no.nordicsemi.android.support.v18"
//            artifactId = "scanner"
//            version = "1.0.0"
//            artifact(file("libs/scanner-1.0.0.aar"))
//        }

//        create<MavenPublication>("jarLibrary") {
//            groupId = "org.simpleframework"
//            artifactId = "simple-xml"
//            version = "2.7.1"
//            artifact(file("libs/simple-xml-2.7.1.jar"))
//        }

//        create<MavenPublication>("aarLibrary") {
//            groupId = "com.google.android.exoplayer"
//            artifactId = "exoplayer"
//            version = "r2.3.1"
//            artifact(file("libs/exoplayer-r2.3.1.aar")) // .aar 파일 경로
//        }

//        create<MavenPublication>("jarLibrary") {
//            groupId = "com.novoda"
//            artifactId = "bintray-release"
//            version = "0.9.1"
//            artifact(file("libs/bintray-release-0.9.1.jar")) // .aar 파일 경로
//        }

        create<MavenPublication>("aarLibrary") {
            groupId = "com.android.volley"
            artifactId = "volley"
            version = "1.2.1"
            artifact(file("libs/volley-1.2.1.aar")) // .aar 파일 경로
    }

    }


    repositories {
        mavenLocal()
    }
}