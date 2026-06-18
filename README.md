# FTP Utility Project

## Overview

The FTP Utility is a Java-based application designed to automate file transfer operations between local systems and an FTP server. The application uploads files from a local input directory to the FTP server and downloads files from a remote FTP directory to a local output directory. FTP connection details and file paths are maintained in an external configuration file for easy maintenance and deployment.

---

## Features

* Upload files from local Input folder to FTP server.
* Download files from FTP server to local Output folder.
* Configurable FTP server details using properties file.
* Automatic file processing and transfer.
* Error handling and connection management.
* Binary file transfer support.
* Maven-based project structure.

---

## Project Flow

1. Load FTP configuration from `config.properties`.
2. Establish connection with the FTP server.
3. Upload files from the local Input folder.
4. Verify successful file upload.
5. Download available files from the FTP server.
6. Store downloaded files in the local Output folder.
7. Close the FTP connection.
8. Display transfer status and errors in the console.

---

## Technologies Used

* Java 8
* Apache Commons Net 3.11.1
* Maven
* FTP Protocol
* IntelliJ IDEA

---

## Folder Structure

```text
FTP_project
│
├── Files
│   ├── Input
│   └── Output
│
├── src
│   └── main
│       ├── java
│       │   └── org.example
│       │       ├── Main.java
│       │       ├── UploadFilesToFTP.java
│       │       ├── DownloadFilesFromFTP.java
│       │       └── PropertiesCache.java
│       │
│       └── resources
│           └── config.properties
│
├── target
├── pom.xml
└── README.md
```

---

## Configuration

```properties
# FTP Server Details
server=eu-central-1.sftpcloud.io
port=21
user=b18612ba1ad3437199bc32f4e2c2af1b
pass=yHkcO5hRb0I48B2l6vnAtbmKNvBj2UNB

# Upload Paths
uploadLocalFolderPath=C:/Users/reena/Desktop/FTP_project/Files/Input
uploadRemoteFolderPath=/FTP/Output

# Download Paths
downloadLocalFolderPath=C:/Users/reena/Desktop/FTP_project/Files/Output
downloadRemoteFolderPath=/FTP/Input
```

---

## How To Run

1. Configure FTP server details in `config.properties`.
2. Place files in the `Files/Input` folder.
3. Build the project using Maven.
4. Run `Main.java`.
5. Verify uploaded files on the FTP server.
6. Check downloaded files in the `Files/Output` folder.

---

## Future Enhancements

* SFTP support using SSH.
* Automated scheduling using Quartz Scheduler.
* Log4j2 integration for detailed logging.
* Email notifications for transfer status.
* File encryption and decryption support.
* Retry mechanism for failed transfers.
* Transfer monitoring dashboard.
