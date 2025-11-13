import java.util.Date;
import java.util.ArrayList;

public class EmailMessage extends Message implements IDigital {
	
	private ArrayList<MyFile> attachments;
	private String subject;
	
	

	

	public EmailMessage(String sender, String content, Date sendDate,String subject) {
		super(sender, content, sendDate);
		
		this.subject = subject;
		this.attachments=new ArrayList<>();
	}
	
		
	
	
	public void addAttachment(MyFile file) {
		if(file == null) {
			throw new AttachmentException("Cannot add a null file as an attachment.");
		}
		this.attachments.add(MyFile);
		
	}
	
	public boolean removeAttachment(MyFile file) {
		if(file == null) {
			throw new AttachmentException("Cannot Remova a null file");
		}
		
		return this.attachments.remove(MyFile);
	}

	

	public EmailMessage(String sender, String content) {
		super(sender, content);
		this.subject = "Nם Subject";
		this.attachments=new ArrayList<>();
	}

	@Override
	public String printCommunicationMethod() {
		
		return "Digital Email Communication";
	}

	@Override
	public String generatePreview() {
		return "Email Subject: " + this.subject + " | From: " + this.getSender();
	}
	
	@Override
	public String toString() {
		String details = super.toString();
		details +="\nSubject" + this.subject;
		details += "\nAttachments: " + this.attachments.size() + " files";
		for (MyFile file : attachments) {
	        details += "\n  - " + file.toString(); 
	    }
	    
	    return details;
	}

}
