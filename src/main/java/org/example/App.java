package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/*
 [
 { "name": "1.txt", "size": 1234, "type": "txt" },
  { "name": "2.png", "size": 456, "type": "png" }
 ]
*/
class FileInfo {
    String name;
    int size;
    String type;

    @Override
    public String toString() {
        return "FileInfo{" +
                "name='" + name + '\'' +
                ", size=" + size +
                ", type='" + type + '\'' +
                '}';
    }
}

class FilesResponse {
    int count;
    FileInfo[] files;
}

/*
class AppTask1 {
    static final String JSON = """
            [
         { "name": "1.txt", "size": 1234, "type": "txt" },
        { "name": "2.png", "size": 456, "type": "png" }
            ]
           """;
 */
class AppTask2 {

    static final String JSON = """
            {
              "count": 2,
              "files": [
                { "name": "1.txt", "size": 1234, "type": "txt" },
                { "name": "2.png", "size": 456, "type": "png" }
              ]
            }
            """;

    public static void main(String[] args) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        FilesResponse files = gson.fromJson(JSON, FilesResponse.class);
        int actualCount = files.files.length;
        System.out.println("Count with Json" + " :" + files.count);
        System.out.println("Facts count files" + " :" + actualCount);

        if (files.count == actualCount) {
            System.out.println(" Count Identical");
        } else {
            System.out.println("Count is not identical");
        }

        System.out.println(gson.toJson(files));

    }
}


