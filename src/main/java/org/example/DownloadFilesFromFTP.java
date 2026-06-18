package org.example;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;

public class DownloadFilesFromFTP {
    public void downloadFiles() {
        String server = PropertiesCache.getProperty("server");
        int port = Integer.parseInt(PropertiesCache.getProperty("port"));
        String user = PropertiesCache.getProperty("user");
        String pass = PropertiesCache.getProperty("pass");
        String downloadLocalFolderPath = PropertiesCache.getProperty("downloadLocalFolderPath");
        String downloadRemoteFolderPath = PropertiesCache.getProperty("downloadRemoteFolderPath");
        FTPClient ftpClient = new FTPClient();
        try {
            ftpClient.connect(server, port);
            if (!ftpClient.login(user, pass)) {
                System.out.println("Failed to login to the FTP server.");
                return;
            }
            ftpClient.enterLocalPassiveMode();
            ftpClient.setFileType(2);
            File localDir = new File(downloadLocalFolderPath);
            if (!localDir.exists())
                localDir.mkdirs();
            ftpClient.changeWorkingDirectory(downloadRemoteFolderPath);
            FTPFile[] ftpFiles = ftpClient.listFiles();
            for (FTPFile ftpFile : ftpFiles) {
                if (ftpFile.isFile()) {
                    File localFile = new File(localDir, ftpFile.getName());
                    try {
                        FileOutputStream fos = new FileOutputStream(localFile);
                        try {
                            if (ftpClient.retrieveFile(ftpFile.getName(), fos)) {
                                System.out.println("Downloaded: " + ftpFile.getName());
                                if (ftpClient.deleteFile(ftpFile.getName())) {
                                    System.out.println("Deleted from server: " + ftpFile.getName());
                                } else {
                                    System.out.println("Failed to delete from server: " + ftpFile.getName());
                                }
                            } else {
                                System.out.println("Failed to download: " + ftpFile.getName());
                            }
                            fos.close();
                        } catch (Throwable throwable) {
                            try {
                                fos.close();
                            } catch (Throwable throwable1) {
                                throwable.addSuppressed(throwable1);
                            }
                            throw throwable;
                        }
                    } catch (IOException ex) {
                        System.out.println("Error downloading file: " + ftpFile.getName());
                        ex.printStackTrace();
                    }
                }
            }
        } catch (IOException ex) {
            System.out.println("Error: " + ex.getMessage());
            ex.printStackTrace();
        } finally {
            try {
                if (ftpClient.isConnected()) {
                    ftpClient.logout();
                    ftpClient.disconnect();
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
}
