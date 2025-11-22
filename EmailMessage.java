package hw1;
import java.util.ArrayList;
import java.util.Date;
public class EmailMessage extends Message implements IDigital{
    private String subject;
    private ArrayList<File> attachments;

    public void  setSubject(String subject) {
        if(subject == null) {
            throw new IllegalArgumentException("subject cannot be null");
        }
        this.subject = subject;
    }
    public String getSubject() {
        return subject;
    }
    public EmailMessage(String sender, String content, Date sendDate, int id,ArrayList<File> attachments,String subject) {super(sender, content, sendDate,id);
        setSubject(subject);
        if(attachments==null) {
            this.attachments=new ArrayList<>();
        }else{
            this.attachments=attachments;
        }
    }
    public EmailMessage(String sender, String content, int id,String subject) {super(sender, content,id);
        this.subject = subject;
        this.attachments=new ArrayList<>();
    }
    private void addAttachment(File fl){
        if(attachments==null){
            attachments = new ArrayList<>();
        }
        attachments.add(fl);
    }
    private void removeAttachment (File fl) throws AttachmentException{
        if(attachments!=null){
            attachments.remove(fl);
        }

        throw new AttachmentException("File doesn't exist!");
    }
    @Override
    public String toString() {
        if(attachments==null || attachments.isEmpty()) {
            return super.toString() + "\nSubject: " + subject + "\nattachments: " + "None";
        }
        return super.toString() + "\nSubject: " + subject + "\nattachments: " + attachments;

    }
    @Override
    public void printCommunicationMethod(){
        System.out.println("Sent via Email Server");
    }
    public String generatePreview(){
        return "[Email] Subject: "+subject+"| "+"From: "+sender;
    }

}
