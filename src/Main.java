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
            System.out.println("1. הצגת כל ההודעות (toString) [7.b.iii]");
            System.out.println("2. הדפסת הודעות דיגיטליות בלבד [7.b.v]");
            System.out.println("3. הצגת כמות מילים בכל הודעה [7.b.iv]");
            System.out.println("4. הוספת הודעה חדשה (קלט משתמש) [7.b.i]");
            System.out.println("5. חיפוש מילה בתוכן ההודעות [7.b.vi]");
            System.out.println("6. מחיקת הודעה (דוגמה למחיקה) [7.b.ii]");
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
                        System.out.println("--- פונקציה 4 דורשת מימוש של קליטת נתונים ---");
                        // addMessageToLog(messageLog, scanner); 
                        break;
                    case 5:
                        searchMessages(messageLog, scanner);
                        break;
                    case 6:
                        System.out.println("--- פונקציה 6 דורשת מימוש של מחיקה ---");
                        // deleteMessage(messageLog, scanner);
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
        boolean found = false;
        
        for (Message msg : log) {
            if (msg.find(searchWords)) {
                System.out.println("✅ נמצאה התאמה: " + msg.generatePreview());
                found = true;
            }
        }
        if (!found) {
            System.out.println("לא נמצאו הודעות תואמות.");
        }
    }
		
		
} 

	


