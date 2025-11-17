import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Main { 

	public static void main(String[] args) {
		ArrayList<Message> messageLog = new ArrayList<>();
		
		MyFile attachment1 = new MyFile("Project_Report","pdf");
		MyFile attachment2 = new MyFile("First_Project","png");
		EmailMessage emailMessage1 = new EmailMessage("taldikerman@gmail.com","Work",new Date(),"Relocation to japan");
		EmailMessage emailMessage2 = new EmailMessage("talvaizbord@gmail.com","Holiday",new Date(),"Flight to japan");	
	    BoardMessage boardMsg1 = new BoardMessage("HR Manager", "Holiday schedule updated.");
		BoardMessage boardMsg2 = new BoardMessage("IT Manager","Work schedule updated");
		SMSMessage smsMessage1 = new SMSMessage("0521112222","Your appointment is confirmed for tomorrow at 10AM.",false,"0509876543");
		SMSMessage smsMessage2 = new SMSMessage("0540003333","URGENT: Server reboot in 5 minutes.",true,"0529997777");
		emailMessage1.addAttachment(attachment1);
		emailMessage1.addAttachment(attachment2);
		messageLog.add(emailMessage1);
		messageLog.add(emailMessage2);
		messageLog.add(boardMsg1);
		messageLog.add(boardMsg2);
		messageLog.add(smsMessage1);
		messageLog.add(smsMessage2);
        
				Scanner scanner = new Scanner(System.in);
        System.out.println("\n--- מערכת ניהול הודעות ---");
        int choice = -1;
        
        while (choice != 0) {
            
            System.out.println("\nבחר פעולה:");
            System.out.println("1. הצגת כל ההודעות ");
            System.out.println("2. הדפסת הודעות דיגיטליות בלבד ");
            System.out.println("3. הצגת כמות מילים בכל הודעה ");
            System.out.println("4. הוספת הודעה חדשה (קלט משתמש) ");
            System.out.println("5. חיפוש מילה בתוכן ההודעות ");
            System.out.println("6. מחיקת הודעה (דוגמה למחיקה) ");
            System.out.println("0. יציאה");

            try {
                choice = scanner.nextInt();
                scanner.nextLine();
                
                switch (choice) {
                case 1: 
                    printAllMessages(messageLog); 
                    break;
                case 2:
                    printDigitalOnly(messageLog); 
                    break;
                case 3:
                    printWordCount(messageLog); 
                    break;
                case 4: 
                    addMessageToLog(messageLog, scanner);
                    break;
                case 5:
                    searchMessages(messageLog, scanner);
                    break;
                case 6: 
                    deleteMessage(messageLog, scanner);
                    break;
                case 0:
                    System.out.println("התוכנית הסתיימה.");
                    break;
                default:
                    System.out.println("בחירה לא חוקית. נסה שוב.");
            }
            } catch (java.util.InputMismatchException e) {
                System.out.println("קלט לא חוקי. הזן מספר.");
                scanner.nextLine();
            } catch (Exception e) {
                 System.out.println("אירעה שגיאה: " + e.getMessage());
            }
        }
        scanner.close();
    } 
    
    
   
    
   
    public static void printAllMessages(ArrayList<Message> log) {
        System.out.println("\n--- 7.b.iii: הדפסת כל ההודעות ---");
        if (log.isEmpty()) {
            System.out.println("יומן ההודעות ריק.");
            return;
        }
        for (Message msg : log) {
            System.out.println("=====================================");
            System.out.println("סוג הודעה: " + msg.getClass().getSimpleName());
            System.out.println(msg.toString()); 
        }
        System.out.println("=====================================");
    }
    
   
    public static void printDigitalOnly(ArrayList<Message> log) {
        System.out.println("\n--- 7.b.v: הודעות דיגיטליות (מממשות IDigital) ---");
        boolean found = false;
        for (Message msg : log) {
            if (msg instanceof IDigital) {
                IDigital digitalMsg = (IDigital) msg;
                
                System.out.println("סוג: " + msg.getClass().getSimpleName() + 
                                   " | אמצעי: " + digitalMsg.printCommunicationMethod() + 
                                   " | שולח: " + msg.getSender());
                found = true;
            }
        }
        if (!found) {
             System.out.println("לא נמצאו הודעות דיגיטליות.");
        }
    }

    
    public static void printWordCount(ArrayList<Message> log) {
        System.out.println("\n--- 7.b.iv: ספירת מילים לפי תוכן ---");
        for (Message msg : log) {
            String content = msg.getContent();
            
            String trimmedContent = content.trim();
            int wordCount = (trimmedContent.isEmpty()) ? 0 : trimmedContent.split("\\s+").length;
            
            System.out.println("הודעה מ: " + msg.getSender() + 
                               " | סוג: " + msg.getClass().getSimpleName() +
                               " | כמות מילים: " + wordCount);
        }
    }
    
    
    public static void searchMessages(ArrayList<Message> log, Scanner scanner) {
        System.out.print("הזן מילים לחיפוש (מופרדות בפסיק): ");
        String input = scanner.nextLine();
        String[] wordArray = input.split(",");
        
        ArrayList<String> searchWords = new ArrayList<>();
        for (String word : wordArray) {
            searchWords.add(word.trim());
        }

        System.out.println("--- תוצאות חיפוש עבור: " + searchWords + " ---");
        int count = 0; 
        
        for (Message msg : log) {
            if (msg.find(searchWords)) {
                System.out.println("✅ נמצאה התאמה: " + msg.generatePreview());
                count++; 
            }
        }
        
        if (count > 0) {
            System.out.println("סה\"כ נמצאו " + count + " הודעות."); 
            } 
        else {
            System.out.println("לא נמצאו הודעות תואמות.");
        }
    }
    public static void addMessageToLog(ArrayList<Message> log, Scanner scanner) {
        System.out.println("בחר סוג הודעה להוספה:");
        System.out.println("1. Email");
        System.out.println("2. Board Message");
        System.out.println("3. SMS");
        
        int type = scanner.nextInt();
        scanner.nextLine();  

        System.out.print("הכנס שם שולח: ");
        String sender = scanner.nextLine();
        System.out.print("הכנס תוכן הודעה: ");
        String content = scanner.nextLine();

        try {
            switch (type) {
                case 1: // Email
                    System.out.print("הכנס נושא: ");
                    String subject = scanner.nextLine();
                    log.add(new EmailMessage(sender, content, new Date(), subject));
                    break;
                case 2: // Board
                    System.out.print("הכנס דחיפות (REGULAR/URGENT): ");
                    String priorityStr = scanner.nextLine().toUpperCase();
                    PriorityType priority = PriorityType.valueOf(priorityStr);
                    log.add(new BoardMessage(sender, content, new Date(), priority));
                    break;
                case 3: // SMS
                    System.out.print("הכנס מספר נמען: ");
                    String phone = scanner.nextLine();
                    System.out.print("האם זו הודעת Flash? (true/false): ");
                    boolean isFlash = scanner.nextBoolean();
                    log.add(new SMSMessage(sender, content, isFlash, phone));
                    break;
                default:
                    System.out.println("סוג לא חוקי.");
            }
            System.out.println("ההודעה נוספה בהצלחה!");
        } catch (Exception e) {
            System.out.println("שגיאה ביצירת הודעה: " + e.getMessage());
        }
    }

    
    public static void deleteMessage(ArrayList<Message> log, Scanner scanner) {
        if (log.isEmpty()) {
            System.out.println("אין הודעות למחיקה.");
            return;
        }

        System.out.println("בחר מספר הודעה למחיקה (0 עד " + (log.size() - 1) + "):");
        
        for (int i = 0; i < log.size(); i++) {
            System.out.println(i + ". " + log.get(i).generatePreview());
        }

        int index = scanner.nextInt();
        scanner.nextLine(); 

        if (index >= 0 && index < log.size()) {
            log.remove(index);
            System.out.println("ההודעה נמחקה בהצלחה.");
        } else {
            System.out.println("אינדקס לא חוקי.");
        }
    }
		
		
} 

	


