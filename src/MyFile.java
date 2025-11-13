
public class MyFile {
	
	private String fileName;
	private String fileType;
	
	public void setFileName(String fileName) {
		if(fileName == null || fileName.trim().isEmpty()) {
			throw new IllegalArgumentException("File name cannot be null or empty.");
		}
		this.fileName=fileName;
	}
	
	
	
	public void setFileType(String fileType) { 
	    
	    if(fileType == null || fileType.trim().isEmpty()) {
	        throw new IllegalArgumentException("File type cannot be null or empty.");
	    }
	    this.fileType = fileType; 
	    
	}
	
	public String getName() {
		return this.fileName;
	}
	
	public String getType() {
		return this.fileType;
	}
	
	
	public MyFile(String fileName, String fileType) {
	   
	    setFileType(fileType); 
	    setFileName(fileName);
	    
	}
	
	@Override 
	public String toString() {
		return"fileName:"+fileName+"fileType:"+fileType;
	}
}

	
	


