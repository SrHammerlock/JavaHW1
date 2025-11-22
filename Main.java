package hw1;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws AudioException {
        ArrayList<Message> messages = new ArrayList<>();
        Date now1 = new Date();
        Date customDate = new Date(125, 10, 5);
        Date customDate2 = new Date(125, 8, 3);
        Date customDate3 = new Date(125, 5, 12);
        Date customDate4 = new Date(125, 1, 21);
        BoardMessage bm1 = new BoardMessage(
                "Ofek",
                "First message",
                now1,
                133,
                PriorityType.COMMON
        );
        VoiceMessage vm1 = new VoiceMessage(
                "Lior",
                "Hello first audio",
                customDate,
                172,
                15,
                "MP3"

        );
        EmailMessage em1 = new EmailMessage(
                "David",
                "Hello first email!",
                127,
                "New washing machine"

        );
        BoardMessage bm2 = new BoardMessage(
                "Sarah",
                "Reminder: team meeting tomorrow",
                customDate3,
                204,
                PriorityType.URGENT
        );

        VoiceMessage vm2 = new VoiceMessage(
                "Yossi",
                "Second audio message",
                customDate4,
                183,
                28,
                "WAV"
        );

        EmailMessage em2 = new EmailMessage(
                "Maya",
                "Don't forget the groceries!",
                210,
                "Reminder"
        );
        messages.add(bm1);
        messages.add(vm1);
        messages.add(em1);
        messages.add(bm2);
        messages.add(em2);
        messages.add(vm2);


        Scanner sc = new Scanner(System.in);
        int choice = -1;
        while (choice != 0) {
            System.out.println("1.Add Message");
            System.out.println("2.Remove Message");
            System.out.println("3.Print all Messages");
            System.out.println("4.Show every message with words");
            System.out.println("5.Print Digital Messages");
            System.out.println("6.Show all names");
            System.out.println("7.Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("Choose message type:");
                    System.out.println("1. BoardMessage");
                    System.out.println("2. VoiceMessage");
                    System.out.println("3. EmailMessage");
                    System.out.print("Enter your choice: ");
                    int type = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter senders name: ");
                    String sender = sc.nextLine();
                    System.out.print("Enter content: ");
                    String content = sc.nextLine();
                    System.out.print("Enter ID: ");
                    int newId;
                    while (true) {
                        System.out.print("Enter ID: ");
                        newId = sc.nextInt();
                        sc.nextLine();
                        boolean exists = false;
                        for (Message m : messages) {
                            if (m.id == newId) {
                                exists = true;
                                break;
                            }
                        }

                        if (exists) {
                            System.out.println("ID already exists! Please enter a different ID.\n");
                        } else {
                            break;
                        }
                    }
                    Message newmsg = null;
                    if(type == 1) {
                        System.out.println("Choose priority: 1.REGULAR 2.URGENT 3.COMMON");
                        int p = sc.nextInt();
                        sc.nextLine();
                        PriorityType pr;
                        if(p==1) pr = PriorityType.REGULAR;
                        else if (p==2) pr  = PriorityType.URGENT;
                        else pr = PriorityType.COMMON;

                        newmsg = new BoardMessage(sender, content, newId, pr);
                        System.out.println("Board message created! Hurray and so and so..");

                    }
                    else if(type == 2) {
                        System.out.print("Enter duration in seconds: ");
                        int duration = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter audio format (MP3/WAV/OGG/FLAC): ");
                        String format = sc.nextLine();
                        try {
                            newmsg = new VoiceMessage(sender,content,new Date(),newId,duration,format);
                            System.out.println("Voice message created!");
                        } catch (AudioException e) {
                            System.out.println(e.getMessage());
                        }
                    } else if(type == 3) {
                        System.out.print("Enter subject: ");
                        String subject = sc.nextLine();
                        newmsg = new EmailMessage(sender,content,newId,subject);
                        System.out.println("Email message created!");

                    }
                    if (newmsg != null) {
                        messages.add(newmsg);
                        System.out.println("Message added to list!");
                    } else {
                        System.out.println("Message not added to list!");
                    }
                    break;

                case 2:
                    if(messages.isEmpty()) {
                        System.out.println("There are no messages to remove!");
                        break;
                    }
                    System.out.print("Choose message ID to remove: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    boolean found = false;
                    for(int i =0; i <  messages.size(); i++) {
                        if(messages.get(i).id == id){
                            messages.remove(i);
                            found = true;
                            System.out.println("Message removed!");
                            break;
                        }
                    }
                    if(!found) {
                        System.out.println("Message doesnt exist!");

                    }
                    break;

                case 3:
                    if(messages.isEmpty()) {
                        System.out.println("There are no messages to show!");
                    } else {
                        for(Message m : messages) {
                            System.out.println(m);
                        }

                    }
                    System.out.println("\nPress ENTER to continue...");
                    sc.nextLine();
                    break;

                case 4:
                    int count = 0;
                    for(Message m : messages) {
                        String c = m.getContent();
                        if(c.matches("[a-zA-Z]+.*")) {
                            count++;
                        }
                    }
                    System.out.println("Messages with words in content: "+count);
                    System.out.println("\nPress ENTER to continue...");
                    sc.nextLine();
                    break;

                case 5:
                    for(Message m : messages) {
                        if(m instanceof IDigital) {
                            System.out.println(m);
                        }
                    }
                    System.out.println("\nPress ENTER to continue...");
                    sc.nextLine();

                    break;

                case 6:
                    for(Message m : messages) {
                        System.out.println(m.sender);
                    }
                    System.out.println("\nPress ENTER to continue...");
                    sc.nextLine();
                    break;

                case 7:
                    choice = 0;

            }
        }
    }
}
