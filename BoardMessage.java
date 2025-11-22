package hw1;
import java.util.Date;

public class BoardMessage extends Message {
    private PriorityType priority;

    public PriorityType getPriority() {
        return priority;
    }
    public void setPriority(PriorityType priority) {
        if (priority == null){
            throw new IllegalArgumentException("priority can't be null");
        }
        this.priority = priority;
    }
    public BoardMessage(String sender, String content, Date sendDate, int id,PriorityType priority) {super(sender,content,sendDate,id);

        setPriority(priority);
    }
    public BoardMessage(String sender, String content,int id,PriorityType priority) {super(sender,content,id);
        this.priority = PriorityType.REGULAR;
    }

    @Override
    public String toString() {
        return super.toString() + "\nPriority: " + priority;
    }
    public String HighlightUrgent(){
        if(priority == PriorityType.URGENT){
            return " ***" + content + " ***";
        }
        return content;
    }
    public String generatePreview(){
        String preview = content.length() <= 15 ? content : content.substring(0,15);
        return "[BOARD] "+sender+": "+ preview;
    }
}
