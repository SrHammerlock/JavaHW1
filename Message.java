package hw1;

import java.util.ArrayList;
import java.util.Date;

public abstract class Message {
    protected String sender;
    protected String content;
    protected Date sendDate;
    protected int id;

    public Message(String sender, String content, Date sendDate, int id) {
        this.setSender(sender);
        this.setContent(content);
        this.sendDate = sendDate;
        this.id = id;
    }

    public Message(String sender, String content, int id) {
        this.setSender(sender);
        this.setContent(content);
        this.sendDate = new Date();
        this.id = id;
    }

    public void setSender(String sender) {
        if (sender.equals(null)) {
            throw new IllegalArgumentException("Sender is empty!");
        } else {
            this.sender = sender;
        }
    }

    public void setContent(String content) {
        if (content.equals(null)) {
            throw new IllegalArgumentException("content is empty!");
        } else {
            this.content = content;
        }
    }

    public String getContent() {
        return this.content;
    }

    public void setDate(Date sendDate) {
        this.sendDate = sendDate;
    }

    public Date getDate() {
        return this.sendDate;
    }

    public int getID(int id) {
        return id;
    }

    public void setID(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive!");
        } else {
            this.id = id;
        }
    }

    public String toString() {
        String var10000 = this.sender;
        return "Sender: " + var10000 + "\nContent: " + this.content + "\nSend date: " + String.valueOf(this.sendDate) + "\nID: " + this.id;
    }

    public boolean find(ArrayList<String> words) {
        if (words.equals(null)) {
            return false;
        } else {
            for(String word : words) {
                if (word != null && !word.isEmpty() && this.content.contains(word)) {
                    return true;
                }
            }

            return false;
        }
    }

    public abstract String generatePreview();
}
