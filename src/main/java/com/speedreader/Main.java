package com.speedreader;

import com.google.gson.Gson;

import static spark.Spark.*;
import spark.Request;
import spark.Response;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.FileOutputStream;


public class Main {
    static SpeedReader current;
    public static void main(String[] args) {
        port(4567); 
        staticFiles.location("/public");

        post("/upload", (req, res) -> {
            req.attribute("org.eclipse.jetty.multipartConfig", new javax.servlet.MultipartConfigElement("/tmp"));

            // Get uploaded file InputStream
            InputStream inputStream = req.raw().getPart("file").getInputStream();

            // Save the uploaded file temporarily
            File tempFile = File.createTempFile("upload", ".txt");
            FileOutputStream out = new FileOutputStream(tempFile);
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
            out.close();
            inputStream.close();

            // Create SpeedReader object from the file
            try {
                current = new SpeedReader(tempFile);
            } catch (Exception e) {
                e.printStackTrace();
                res.status(500);
                return "Error creating SpeedReader object!";
            }

            res.type("text/plain");
            return "File uploaded and SpeedReader object created successfully!";
        });

        get("/words", (req, res) -> {
            res.type("application/json");

            if (current == null) {
                res.status(404);
                return "{\"error\": \"No file uploaded\"}";
            }

            ArrayList<String> words = current.getWords();

            return new Gson().toJson(words);
        });
    }
}
