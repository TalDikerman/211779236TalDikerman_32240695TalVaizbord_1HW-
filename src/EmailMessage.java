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
		this.attachments.add(file);
		
	}
	
	public void removeAttachment(MyFile file) {
	    if (file == null) {
	        throw new AttachmentException("Cannot Remove a null file");
	    }
	   
	    boolean isRemoved = this.attachments.remove(file);
	    if (!isRemoved) {
	        throw new AttachmentException("File not found in attachments list.");
	    }
	}

	

	public EmailMessage(String sender, String content) {
		super(sender, content);
		this.subject = "No Subject";
		this.attachments=new ArrayList<>();
	}

	@Override
	public String printCommunicationMethod() {
		
		return "Sent via Email Server";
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
