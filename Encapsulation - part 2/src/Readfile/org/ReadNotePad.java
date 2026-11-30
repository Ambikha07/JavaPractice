package Readfile.org;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

public class ReadNotePad {
public void readFile() throws IOException {
	File f = new File ("D:\\JAVA\\Encapsulation - part 2\\Database\\Userdata.txt");
	System.out.println(FileUtils.readLines(f)); 
	//If Fileutils import didnot show means, open buildpath of addlib and go to configure buldpath, 
	//then go to libraries, click the classpath and click add jar files,then add the common io 2.4.jar file which is under the addlib file, 
	//then add that to classpath and click Ok.
}
public static void main(String[] args) throws IOException {
	ReadNotePad Read = new ReadNotePad();
	Read.readFile();
}
}
