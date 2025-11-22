package hw1;

public class File {
    private String fileName;
    private String fileType;
    public void setFileName(String fileName) {
        if (fileName==null){
            throw new IllegalArgumentException("file name can't be empty!");
        }
        this.fileName = fileName;
    }
    public String getFileName() {
        return fileName;
    }

    public void setFileType(String fileType) {
        if (fileType==null){
            throw new IllegalArgumentException("Type can't be empty!");
        }
        this.fileType = fileType;
    }
    public String getFileType() {
        return fileType;
    }
    public File(String fileName, String fileType) {
        this.fileName = fileName;
        this.fileType = fileType;
    }
    @Override
    public String toString() {
        return "File name: " + fileName + ", File type: " + fileType;
    }
}
