import java.util.Date;
import java.util.ArrayList;
public abstract class Message {

	protected String sender;
	protected String content;
	final protected Date sendDate;
	protected boolean isRead;
	
	public void setSender(String sender) {
		if(sender == null || sender.trim().isEmpty()) {
			throw new IllegalArgumentException("sender cannot be null or empty.");
		}
		this.sender=sender;
		
	}
	public void markAsRead() {
	    this.isRead = true;
	    System.out.println("Message from " + this.sender + " marked as read.");
	}
	
	public void setContent(String content) {
		if(content == null || content.trim().isEmpty()) {
			throw new IllegalArgumentException("content cannot be null or empty.");
		}
		this.content=content;
	}
	
	public Message(String sender,String content,Date sendDate) {
		setSender(sender);
		setContent(content);
		this.sendDate = sendDate;
	}
	
	public Message(String sender,String content) {
		setSender(sender);
		setContent(content);
		this.sendDate = new Date();
	}
	
	@Override 
	public String toString() {
		return "Sender:"+sender+"content:"+content+"Date:"+sendDate;
	}
	
	public boolean find(ArrayList<String> searchWords) {
		
		for(String word :searchWords) {
			if(word == null || word.trim().isEmpty()) {
				continue;
			}
			if(this.content.contains(word)) {
				return true;
			}
		}
		return false;
	}
	
	public abstract String generatePreview();
	
	public String getContent() {
		return this.content;
	}
	
	public String getSender() {
		return this.sender;
		
	}
	public Date getSendDate() {
        return this.sendDate;
    }
	
	
	
	
}
			
				
		
		
		
		
	
	

	
	
	
	
	
	


