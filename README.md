Run: mvn clean package

Expected result:

Maven downloads dependencies.

The source code compiles.

Tests execute.

The application is packaged.

The build completes successfully.

You should see:

BUILD SUCCESS

The packaged application should be located at:

app/target/shoplite.jar



Run the application manually
Run:



java -jar target/shoplite.jar
The application should start on port 8080.

Open another Ubuntu terminal.

Test the homepage:



curl http://localhost:8080/
Test the products endpoint:



curl http://localhost:8080/products
Test health:



curl http://localhost:8080/health
Test version:



curl http://localhost:8080/version
Test the Actuator health endpoint:



curl http://localhost:8080/actuator/health
Test the metrics endpoint:



curl http://localhost:8080/actuator/prometheus
If the application is running in the terminal, use another terminal to execute the curl commands.

6.11 Stop the application
Press:



CTRL + C