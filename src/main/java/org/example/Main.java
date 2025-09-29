package org.example;

import java.io.*;

class Satellite {

    static int[][] oldImage, newImage;
    static int noOfRows, noOfCols;

    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader("input.txt"))) {
            noOfRows = Integer.parseInt(reader.readLine().trim());
            noOfCols = Integer.parseInt(reader.readLine().trim());
            oldImage = getImage(reader);
            newImage = getImage(reader);

            int x1 = findBoundary(true, true);   // upper row
            int y1 = findBoundary(false, true);  // upper col
            int x2 = findBoundary(true, false);  // lower row
            int y2 = findBoundary(false, false); // lower col

            if (x1 > x2 || y1 > y2) System.out.println("The two images are the same");
            else System.out.println((x1+1)+" "+(y1+1)+" "+(x2+1)+" "+(y2+1));
        } catch (IOException e) {
            System.err.println("Error reading input file: " + e.getMessage());
        }
    }

    static int[][] getImage(BufferedReader reader) throws IOException {
        int[][] image = new int[noOfRows][noOfCols];
        for (int r=0;r<noOfRows;r++) {
            String[] parts = reader.readLine().trim().split("\\s+");
            for (int c=0;c<noOfCols;c++) image[r][c]=Integer.parseInt(parts[c]);
        }
        return image;
    }

    static int findBoundary(boolean isRow, boolean upper) {
        int start = upper ? 0 : (isRow ? noOfRows-1 : noOfCols-1);
        int end   = upper ? (isRow ? noOfRows : noOfCols) : -1;
        int step  = upper ? 1 : -1;
        for (int i=start; i!=end; i+=step) {
            if (!(isRow? equalRow(i) : equalCol(i))) return i;
        }
        return upper ? end : -1;
    }

    static boolean equalRow(int r) {
        for (int c=0;c<noOfCols;c++) if (oldImage[r][c]!=newImage[r][c]) return false;
        return true;
    }
    static boolean equalCol(int c) {
        for (int r=0;r<noOfRows;r++) if (oldImage[r][c]!=newImage[r][c]) return false;
        return true;
    }
}
