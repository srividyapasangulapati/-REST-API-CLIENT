# RestAPI Client Java Project

## Steps to Run in VS Code
1. Download gson-2.10.1.jar from: https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar
2. Place gson-2.10.1.jar in this folder (next to RestApiClient.java).
3. Open this folder in VS Code.
4. `.vscode/settings.json` is already set to link Gson library.
5. Compile:
   ```
   javac -cp gson-2.10.1.jar RestApiClient.java
   ```
6. Run:
   ```
   java -cp .;gson-2.10.1.jar RestApiClient
   ```
   (On Mac/Linux, replace `;` with `:`)
