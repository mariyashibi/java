package File2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CodeSeparator {

    public static void main(String[] args) {
        String inputFile = "OriginalFile.java"; 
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
                String trimmedLine = line.trim();

                if (!importsFinished) {
                    if (trimmedLine.startsWith("import ")) {
                        bwImports.write(line);
                        bwImports.newLine();
                    } else if (!trimmedLine.isEmpty() && !trimmedLine.startsWith("package ")) {
                     
                        importsFinished = true;
                        bwCode.write(line);
                        bwCode.newLine();
                    }
                } else {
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
