package File2;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class OriginalFile {

    public static void main(String[] args) {
        String inputFile = "OriginalFile.java"; // Replace with your input file name
        String importsFile = "Imports.txt";
        String remainingCodeFile = "CodeOnly.txt";

        separateCode(inputFile, importsFile, remainingCodeFile);
    }

    public static void separateCode(String inputPath, String importsPath, String codePath) {
        boolean importsFinished = false;

        try (BufferedReader br = new BufferedReader(new FileReader(inputPath));
             BufferedWriter bwImports = new BufferedWriter(new FileWriter(importsPath));
             BufferedWriter bwCode = new BufferedWriter(new FileWriter(codePath))) {

            String line;
            while ((line = br.readLine()) != null) {
                // Trim the line to handle leading/trailing whitespace
                String trimmedLine = line.trim();

                // If imports have not finished, check if the current line is an import
                if (!importsFinished) {
                    if (trimmedLine.startsWith("import ")) {
                        bwImports.write(line);
                        bwImports.newLine();
                    } else if (!trimmedLine.isEmpty() && !trimmedLine.startsWith("package ")) {
                        // Once the first non-empty, non-import, non-package line is found,
                        // imports are considered finished. This handles package statements
                        // that typically appear before imports.
                        importsFinished = true;
                        bwCode.write(line);
                        bwCode.newLine();
                    }
                } else {
                    // All subsequent lines go to the code file
                    bwCode.write(line);
                    bwCode.newLine();
                }
            }
            System.out.println("File separation complete.");
        } catch (IOException e) {
            System.err.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
