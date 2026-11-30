package Readfile.org;

public class ReadFileValidate {
	import java.io.File;
	import java.io.IOException;
	import java.util.LinkedHashMap;
	import java.util.List;
	import java.util.Map;

	import org.apache.commons.io.FileUtils;//delete module.java

		private String name;
		public String getName() {
			return name;
		}
		public void setName(String name) {
			if(name.equals("ram")) {
				this.name = "ram is a validated name";
			}
			else if(name.equals("prem")) {
				this.name = "prem is a validated name";
			}
			else if(name.equals("Santhosh")) {
				this.name = "Santhosh is a validated name";
			}else {
				this.name = "The entered name is not a validated name";
			}
		}
		public String getUserName() {
			return userName;
		}
		public void setUserName(String userName) {
			if(userName.equals("ramnew")) {
				this.userName = "ramnew is a validated username";
			}
			else if(userName.equals("premnew")) {
				this.userName = "premnew is a validated username";
			}
			else if(userName.equals("santhoshg")) {
				this.userName = "santhoshg is a validated username";
			}else {
				this.userName = "the given username is not a validated username";
			}
		}
		public String getPassWord() {
			return passWord;
		}
		public void setPassWord(String passWord) {
			if(this.userName.equals("ramnew is a validated username") && passWord.equals("ram@123") ) {
				this.passWord = "ram@123 is a validated password";
			}
			else if(this.userName.equals("premnew is a validated username") && passWord.equals("prem@567") ) {
				this.passWord = "prem@567 is a validated password";
			}
			else if(this.userName.equals("santhoshg is a validated username") && passWord.equals("san@675") ) {
				this.passWord = "san@675 is a validated password";
			}else {
				this.passWord = "the given password is not a validated password";
			}
		}
		public int getBalance() {
			return balance;
		}
		public void setBalance(int balance) {
			this.balance = balance;
		}
		private String userName;
		private String passWord;
		private int balance;


	private void readFile() throws IOException {
		File f = new File("C:\\Users\\Ancilla Mercy\\eclipse-workspace\\OffEncap\\Database\\userdatabase.txt");
		List<String> lines = FileUtils.readLines(f);//name and balance
		Map<String,Integer> m = new LinkedHashMap<>();
		for(int i=0; i<lines.size();i++) {
			String userDetails = lines.get(i);
			String[] split = userDetails.split(",");
			String name = split[0];
			String balance = split[3];
			Integer convBalance = Integer.parseInt(balance);
			m.put(name, convBalance);
			
		}
		System.out.println(m);
	}
	public static void main(String[] args) throws IOException {
		ReadFileValidate ed = new ReadFileValidate();
		ed.readFile();
	}
	
	
	
}
