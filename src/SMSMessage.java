import java.util.Date;

public class SMSMessage extends Message implements IDigital {
	
	private String recipientNumber;
	private boolean isFlash;
	
	
	public void setRecipientNumber(String recipientNumber) {
		if(recipientNumber == null || recipientNumber.trim().isEmpty()){
			throw new IllegalArgumentException("Recipient number cannot be null.");
		}
		this.recipientNumber=recipientNumber;
	}
	
	public void setIsflash(boolean isFlash) {
		this.isFlash=isFlash;
	}
	
	public String getRecipientNumber() {
        return recipientNumber;
    }
	
	public boolean getIsFlash() {
        return isFlash;
    }

	public SMSMessage(String sender, String content,boolean isFlash,String recipientNumber) {
		super(sender, content);

		setRecipientNumber(recipientNumber);
	    setIsflash(isFlash);
	}

	@Override
	public String printCommunicationMethod() {
		
		return "Digital SMS Communication";
	}

	@Override
	public String generatePreview() {
		
		return "[SMS] To: " + this.recipientNumber + 
		           " | Flash: " + this.isFlash;
	}
	
	@Override
	public String toString() {
		return super.toString() + "\nRecipient Number: " + this.recipientNumber +
		           "\nFlash Status: " + this.isFlash;
	}

}
