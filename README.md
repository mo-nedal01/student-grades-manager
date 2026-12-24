# Student grades manager

Use a JavaFX desktop interface to manage student records, inspect grades and display summary statistics. The FXML view loads from the application classpath.

## Run locally

Use JDK 25 and PowerShell from the repository root. Set `$env:PATH_TO_FX` to the JavaFX 25 SDK lib directory first.

```powershell
javac -encoding UTF-8 --module-path "$env:PATH_TO_FX" --add-modules javafx.controls,javafx.fxml -d out src/Assignment_01/*.java
Copy-Item src/Assignment_01/Main_View.fxml out/Assignment_01/
java --module-path "$env:PATH_TO_FX" --add-modules javafx.controls,javafx.fxml -cp out Assignment_01.Main
```

## Try it

Add two fictional students with different grades. Search for one by ID, then remove the record and check the summary and chart.
