package um.cmd;

import static org.junit.Assert.*;

import java.io.File;

import org.junit.Test;

public class Test_RunOquare {
	private static final String[] ARGS1 = "--ontology https://raw.githubusercontent.com/BFO-ontology/BFO/v2019-08-26/bfo_classes_only.owl --outputFile /tmp/oquare1.xml --reasoner elk".split(" ");
	private static final String[] ARGS2 = "--ontology https://raw.githubusercontent.com/BFO-ontology/BFO/v2019-08-26/bfo_classes_only.owl --outputFile /tmp/oquare2.xml --reasoner hermit".split(" ");
	private static final String[] ARGS3 = "--ontology /home/fabad/Descargas/bfo.owl --outputFile /tmp/oquare3.xml --reasoner elk".split(" ");
	private static final String[] ARGS4 = "--ontology /home/fabad/Descargas/bfo.owl --outputFile /tmp/oquare4.xml --reasoner hermit".split(" ");

	@Test
	public void test1() throws Exception {
		remove("/tmp/oquare1.xml");
		RunOquare.main(ARGS1);
	}
	
	@Test
	public void test2() throws Exception {
		remove("/tmp/oquare2.xml");
		RunOquare.main(ARGS2);
	}
	
	@Test
	public void test3() throws Exception {
		remove("/tmp/oquare3.xml");
		RunOquare.main(ARGS3);
	}
	
	@Test
	public void test4() throws Exception {
		remove("/tmp/oquare4.xml");
		RunOquare.main(ARGS4);
	}
	
	private void remove(String filePath) {
		File file = new File(filePath);
		file.delete();
	}

}
