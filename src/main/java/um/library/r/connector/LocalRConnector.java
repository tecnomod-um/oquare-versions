package um.library.r.connector;

import java.io.File;
import java.util.Enumeration;

import javax.management.RuntimeErrorException;

import org.rosuda.JRI.REXP;
import org.rosuda.JRI.RList;
import org.rosuda.JRI.RVector;
import org.rosuda.JRI.Rengine;

//import com.sun.org.apache.xml.internal.security.keys.keyresolver.implementations.RSAKeyValueResolver;

/*
 * Configurar JRI para ejecutar R en Java:
 * 
 * 1. Instalar R
 * 2. Instalar rJava, para ello hay que ejecutar en R: install.packages("rJava") y library("rJava")
 * 3. Crear una variable de entorno R_HOME, con valor: C:\Program Files\R\R-3.1.2 (cambiar� seg�n la versi�n)
 * 4. A�adir al PATH las siguientes direcciones:
 * 		# Direccion de R_HOME a los ejecutables de 32 o 64 bits, en este caso uso 64
 * 		- C:\Program Files\R\R-3.1.2\bin\x64
 * 		# Direcci�n de la librer�a JRI, para encontrarla hay que ejecutar en R: system.file("jri",package="rJava")
 * 		- C:\Users\USERNAME\Documents\R\win-library\3.1\rJava\jri\x64
 * 5. Bajar el JRI.jar de "https://www.rforge.net/JRI/files/"
 * 6. A�adir al "Build path" de nuestro proyecto el JRI.jar descargado
 * 7. En el proyecto Eclipse, hay que ir a "Run �> Run Configuration �> Select Arguments tab �> VM arguments"
 * 8. Y a�adir otra vez la direcci�n a la librer�a JRI:
 * 9. -Djava.library.path=C:\Users\USERNAME\Documents\R\win-library\3.4\rJava\jri\x64
 * 
 * Para Linux:
 * � https://binfalse.de/2011/02/20/talking-r-through-java/ 
 * � http://blog.pingoured.fr/index.php?post/2009/03/23/Getting-rJava/JRI-to-work%3A
 * Comprobar que las librer�as de R y jri (.so) est�n en el path donde busca java:
 * System.out.println(System.getProperty("java.library.path")); 
 * 
 * ## Webs de ayuda
 * - https://github.com/deborahvm/ECommerceApp/wiki/Installing-and-Configuring-JRI
 * - https://stackoverflow.com/questions/28974392/setting-up-java-r-interface-jri-on-windows
 */

public class LocalRConnector {
	private static LocalRConnector instance = null;
	private static Rengine re = null;

	protected LocalRConnector() {
		
	}
	
	public static void start() {
		re = Rengine.getMainEngine();
		if (re == null) {
			String[] Rargs = {"--vanilla"};
		    re = new Rengine(Rargs, false, null);
			System.out.print("RConnector - Rengine created, waiting for R...");
			if (!re.waitForR()) {
				System.err.println("error");
				throw new RuntimeException("RConnector - Failed: Cannot load R, is JRI configured properly?");
			}
			System.out.println("ok");
		}
	}
	
	public REXP eval(String query) throws RuntimeException {
		if (re == null) {
			throw new RuntimeException("REngine is not running, call start() first");
		}
		return re.eval(query);
	}

	public static synchronized LocalRConnector getInstance() {
		if (instance == null)
			instance = new LocalRConnector();
		if (re == null) {
			start();
		}
		return instance;
	}

//	public Rengine getEngine() {
//		return re;
//	}
	
	public static void end() {
		if (re != null) {
			re.end();
			re = null;
		}
	}

	public static void destroy() {
		end();
		if (instance != null) {
			instance = null;
		}
	}

	public static void main(String[] args) {
		// The path "text/resources" only works if we are calling functions
		// from Eclipse, however when running R throw JRI, R commander is in
		// other directory,
		// resulting in a wrong path for creating the PDF. (Use full or relative
		// path not this)
		// String outputDir = "test/resources/r";
		String outputDir = "C:/Users/Neo/workspace-jee/oquare-versions/eclipse-project/oquare-versions/test/resources/r/";
		Rengine re = new Rengine(new String[] { "--vanilla" }, false, null);

		System.out.println("Rengine created, waiting for R");

		// the engine creates R is a new thread, so we should wait until it's
		// ready
		if (!re.waitForR()) {
			System.out.println("Cannot load R");
			return;
		}

		re.eval("data(iris)", false);
		REXP x = re.eval("iris");
		// generic vectors are RVector to accomodate names

		RVector v = x.asVector();
		System.out.println("has names:");

		for (Enumeration e = v.getNames().elements(); e.hasMoreElements();) {
			System.out.println(e.nextElement());
		}

		// for compatibility with Rserve we allow casting of vectors to lists
		RList vl = x.asList();
		String[] k = vl.keys();
		System.out.println("and once again from the list:");

		int i = 0;
		while (i < k.length)
			System.out.println(k[i++]);

		// get boolean array
		System.out.println(x = re.eval("iris[[1]]>mean(iris[[1]])"));

		// R knows about TRUE/FALSE/NA, so we cannot use boolean[] this way
		// instead, we use int[] which is more convenient (and what R uses
		// internally anyway)

		int[] bi = x.asIntArray();
		for (int j : bi) {
			System.out.print(j == 0 ? "F " : (j == 1 ? "T " : "NA "));
		}
		System.out.println("");
		// push a boolean array
		boolean by[] = { true, false, false };
		re.assign("bool", by);
		System.out.println(x = re.eval("bool"));
		// asBool returns the first element of the array as RBool
		// (mostly useful for boolean arrays of the length 1). is should
		// return true
		System.out.println("isTRUE? " + x.asBool().isTRUE());
		// now for a real dotted-pair list:
		System.out.println(x = re.eval("pairlist(a=1,b='foo',c=1:5)"));

		RList l = x.asList();
		int idx = 0;
		String[] a = l.keys();
		System.out.println("Keys:");

		while (idx < a.length)
			System.out.println(a[idx++]);

		System.out.println("Contents:");
		idx = 0;

		while (idx < a.length)
			System.out.println(l.at(idx++));

		System.out.println(re.eval("sqrt(36)"));

		REXP y = re.eval("DITOnto <- c(3.0,5.0,3.0,16.0,6.0,2.0,2.0,14.0,11.0,7.0,9.0,6.0)");
		// y = re.eval("DITOnto"); //Ya guarda con el eval de arriba el valor de
		// DITOnto
		double[] values = y.asDoubleArray();

		i = 0;
		while (i < values.length)
			System.out.println(values[i++]);

		// Creando un plot
		File f = new File(outputDir);
		if (f.exists() && f.isDirectory()) {
			System.out.print("Creating graph...");
			re.eval(String.format("pdf(file='%s')", outputDir + "plot.pdf"));
			re.eval("qqnorm(DITOnto)");
			re.eval("qqline(DITOnto)");
			re.eval("dev.off()");
			System.out.println("Ok");
		} else {
			System.out.println("Invalid dir: " + outputDir);
		}

		System.exit(0);
	}

}
