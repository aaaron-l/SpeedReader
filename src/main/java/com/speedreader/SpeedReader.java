package com.speedreader;

import java.util.Scanner;
import java.io.*;
import java.util.ArrayList;

public class SpeedReader {
    private ArrayList<String> words;

    public SpeedReader(File file) throws FileNotFoundException {
        Scanner sc = new Scanner(file);
        words = new ArrayList<String>();

        while (sc.hasNext()) {
            words.add(sc.next());
        }

        sc.close();
    }

    public ArrayList<String> getWords() {return words;}
}