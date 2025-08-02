package smsprj.sms;

public class Student {
	private int stdId;
	private String StdName;
	private String stdUsn;
	private int stdSem;
	private String stdEmail;
	private long stdContact;
	private Dept stdDept;
	public Student(int stdId, String stdName, String stdUsn, int stdSem, String stdEmail, long stdContact,
			Dept stdDept) {
		super();
		this.stdId = stdId;
		StdName = stdName;
		this.stdUsn = stdUsn;
		this.stdSem = stdSem;
		this.stdEmail = stdEmail;
		this.stdContact = stdContact;
		this.stdDept = stdDept;
	}
	@Override
	public String toString() {
		return "Student [stdId=" + stdId + ", StdName=" + StdName + ", stdUsn=" + stdUsn + ", stdSem=" + stdSem
				+ ", stdEmail=" + stdEmail + ", stdContact=" + stdContact + ", stdDept=" + stdDept + "]";
	}
	public int getStdId() {
		return stdId;
	}
	public String getStdName() {
		return StdName;
	}
	public String getStdUsn() {
		return stdUsn;
	}
	public int getStdSem() {
		return stdSem;
	}
	public String getStdEmail() {
		return stdEmail;
	}
	public long getStdContact() {
		return stdContact;
	}
	public Dept getStdDept() {
		return stdDept;
	}

}