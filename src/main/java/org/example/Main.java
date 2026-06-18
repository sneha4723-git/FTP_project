package org.example;

public class Main {
    public static void main(String[] args) {
        UploadFilesToFTP uploader = new UploadFilesToFTP();
        DownloadFilesFromFTP downloader = new DownloadFilesFromFTP();
        System.out.println("Starting file upload...");
        uploader.uploadFiles();
        System.out.println("File upload completed.");
        System.out.println("Starting file download...");
        downloader.downloadFiles();
        System.out.println("File download completed.");
    }
}