package in.co.practice.ms.readall.exception;

public class NoEmployeeDataExisted extends Exception {

	private static final long serialVersionUID = 715623657069745883L;
	
	private String message;

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public NoEmployeeDataExisted(String message) {
		super();
		this.message = message;
	}
	
	

}
