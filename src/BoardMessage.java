import java.util.Date;
import java.util.ArrayList;
public class BoardMessage extends Message {
	 
	 
	 
	 private PriorityType priority;
	 
	 public void setPriority(PriorityType priority) {
		  
		    if (priority == null) {
		        throw new IllegalArgumentException("Priority type cannot be null.");
		    }
		    this.priority = priority;
		}
	 public PriorityType getPriority() {
		 return this.priority;
	 }
	 
	 
	public BoardMessage(String sender, String content, Date sendDate,PriorityType priority) {
		super(sender, content, sendDate);
		setPriority(priority);
	}

	public BoardMessage(String sender, String content) {
		super(sender, content);
		setPriority(PriorityType.REGULAR);
		
	}

	@Override
	public String generatePreview() {
		
		String fullContent = this.content;
	    
	 
	    final int MAX_PREVIEW_LENGTH = 15;
	    
	    String previewContent;
	    
	    
	    if (fullContent.length() > MAX_PREVIEW_LENGTH) {
	        
	        previewContent = fullContent.substring(0, MAX_PREVIEW_LENGTH) + "...";
	    } else {
	        
	        previewContent = fullContent;
	    }
	    
	   
	    return "[Board] " + this.sender + ": " + previewContent;
	}
	
	
	
	@Override
	public String toString() {
		
		    return super.toString() + "\nPriority: " + this.priority;
		}
}


