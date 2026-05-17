## Authors
- Aidan hogg
- Jonathan Chapman

## Prerequisites
- JDK >= 21 [click here to get the latest stable OpenJDK release (as of writing this README)](https://jdk.java.net/21/)
- *(optional)* Gradle [Download](https://gradle.org/releases/) and [Install](https://gradle.org/install/)


## How To Run The Jar

1. Download the jar from the learn submission 
2. Open a terminal in the folder the jar is located in 
3. Run the jar with `java -jar ahq12_jch505_DimwittedDungeons.jar`

## Importing Project (Using IntelliJ)

1. Open IntelliJ and select clone repository / get from VCS (version control system)
2. Copy and paste the URL from the eng-git https://eng-git.canterbury.ac.nz/seng201-2026/team-77
3. Click clone (you may need to generate a token / enter credentials)
4. At this point in the bottom right notifications you may be prompted to 'load gradle scripts', If so, click load

**Note:** *If you run into dependency issues when running the app or the Gradle pop up doesn't appear then open the Gradle sidebar and click the Refresh icon.*

## Building The Application
1. Open a command line interface inside the project directory and run `./gradlew jar` to create a packaged Jar. The Jar file is located at build/libs/seng201_team0-1.0-SNAPSHOT.jar
2. Navigate to the build/libs/ directory (you can do this with `cd build/libs`)
3. Run the command `java -jar seng201_team0-1.0-SNAPSHOT.jar` to open the application.

