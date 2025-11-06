package in.co.practice.ms.update.exception;

public class NoDataExisted extends Exception {

	private static final long serialVersionUID = 1L;

	
	private String message;


	public String getMessage() {
		return message;
	}


	public void setMessage(String message) {
		this.message = message;
	}


	public NoDataExisted(String message) {
		super();
		this.message = message;
	}
	
}
