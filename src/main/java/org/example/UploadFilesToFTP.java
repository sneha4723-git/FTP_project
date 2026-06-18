package org.example;

import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class UploadFilesToFTP {
    public void uploadFiles() {
        String server = PropertiesCache.getProperty("server");
        int port = Integer.parseInt(PropertiesCache.getProperty("port"));
        String user = PropertiesCache.getProperty("user");
        String pass = PropertiesCache.getProperty("pass");
        String uploadLocalFolderPath = PropertiesCache.getProperty("uploadLocalFolderPath");
        String uploadRemoteFolderPath = PropertiesCache.getProperty("uploadRemoteFolderPath");
        FTPClient ftpClient = new FTPClient();
        try {
            ftpClient.connect(server, port);
            if (!ftpClient.login(user, pass)) {
                System.out.println("Failed to login to the FTP server.");
                return;
            }
            ftpClient.enterLocalPassiveMode();
//            ftpClient.setFileType(2);
            ftpClient.setFileType(FTP.BINARY_FILE_TYPE);
            File localFolder = new File(uploadLocalFolderPath);
            if (!localFolder.exists() || !localFolder.isDirectory()) {
                System.out.println("Upload local folder does not exist: " + uploadLocalFolderPath);
                return;
            }
            File[] files = localFolder.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isFile())
                        try {
                            FileInputStream inputStream = new FileInputStream(file);
                            try {
                                boolean uploaded = ftpClient.storeFile(
                                            uploadRemoteFolderPath + "/" + file.getName(),
                                                    inputStream);
                                if (uploaded) {
                                    System.out.println("File uploaded successfully: " + file.getName());
                                    if (file.delete()) {
                                        System.out.println("Local file deleted successfully: " + file.getName());
                                    } else {
                                        System.out.println("Failed to delete local file: " + file.getName());
                                    }
                                } else {
                                    System.out.println("Failed to upload file: " + file.getName());
                                }
                                inputStream.close();
                            } catch (Throwable throwable) {
                                try {
                                    inputStream.close();
                                } catch (Throwable throwable1) {
                                    throwable.addSuppressed(throwable1);
                                }
                                throw throwable;
                            }
                        } catch (IOException e) {
                            System.out.println("Error uploading file: " + file.getName() + " - " + e.getMessage());
                        }
                }
            } else {
                System.out.println("No files found in the upload local folder.");
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (ftpClient.isConnected()) {
                    ftpClient.logout();
                    ftpClient.disconnect();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
