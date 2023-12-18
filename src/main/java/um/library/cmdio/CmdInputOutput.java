package um.library.cmdio;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.jdom.Document;
import org.jdom.JDOMException;
import org.jdom.input.SAXBuilder;
import org.jdom.output.Format;
import org.jdom.output.XMLOutputter;

public class CmdInputOutput {

    public static enum TypeOfOperativeSystem {
        WINDOWS, LINUX, MACOSX, SOLARIS
    }
    
    public static Integer selectIntegerOption() {
        try {
            System.out.print("@@ Introduce integer: ");
            Scanner scan = new Scanner(System.in);

            int userInput = scan.nextInt();
            return userInput;
        } catch (Exception ex) {
            System.out.println("Error, a number is required.");
            return selectIntegerOption();
        }
    }

    public static double selectDoubleOption() {
        try {
            System.out.print("@@ Introduce double: ");
            Scanner scan = new Scanner(System.in);

            double userInput = scan.nextDouble();
            return userInput;
        } catch (Exception ex) {
            System.out.println("Error, a double is required.");
            return selectDoubleOption();
        }
    }

    public static String selectStringOption() {
        try {
            System.out.print("@@ Introduce string: ");
            Scanner scan = new Scanner(System.in);

            String userInput = scan.nextLine();
            return userInput;
        } catch (Exception ex) {
            System.out.println("Error, a double is required.");
            return selectStringOption();
        }
    }
    
    public static Boolean selectYesNoOption() {
        
        String yesNoOption = CmdInputOutput.selectStringOption();
        while ((!(yesNoOption.compareTo("Yes") == 0) | !(yesNoOption.compareTo("No") == 0))) {
            if (yesNoOption.compareTo("Yes") == 0) {
                return true;
            } else if (yesNoOption.compareTo("No") == 0) {
                return false;
            } 
            
            System.out.println("#### Only permit 'Yes'/'No' values:");
            yesNoOption = CmdInputOutput.selectStringOption();
        }
        
        return false;
        
    }
    
    public static String selectStringOptionSafeMode (String str) {
        
        System.out.println("    Current string is:"+str);
        System.out.println("    Do you want to overwrite it? (Yes/No)");
        String yesNoOption = CmdInputOutput.selectStringOption();
        while ((!(yesNoOption.compareTo("Yes") == 0) | !(yesNoOption.compareTo("No") == 0))) {
            if (yesNoOption.compareTo("Yes") == 0) {
                str = CmdInputOutput.selectStringOption();
                selectStringOptionSafeMode(str);
            } else if (yesNoOption.compareTo("No") == 0) {
                break;
            } else {
                System.out.println("#### Only permit 'Yes'/'No' values:");
                yesNoOption = CmdInputOutput.selectStringOption();
            }
        }
            
        return str;
        
    }
    
    public static String selectFileURLPath () {
        System.out.println("#### Insert the file where the summary will be downloaded");
        String currentPath = CmdInputOutput.selectStringOption();
        
        // If this is a URL return directly...
        if ( ! currentPath.toUpperCase().startsWith("HTTP:")) {
            File outputFile = new File(currentPath);
            if (outputFile.exists()) {
                System.out.println("#### The file already exists. Do you want to overwrite it? (Yes/No)");
                String yesNoOption = CmdInputOutput.selectStringOption();
                while ((outputFile.exists()) && (!(yesNoOption.compareTo("Yes") == 0) | !(yesNoOption.compareTo("No") == 0))) {
                    if (yesNoOption.compareTo("Yes") == 0) {
                        break;
                    } else if (yesNoOption.compareTo("No") == 0) {
                        return selectFileURLPath();
                    } else {
                        System.out.println("#### Only permit 'Yes'/'No' values:");
                        yesNoOption = CmdInputOutput.selectStringOption();
                    }
                }
            }
        }
        return currentPath;
    }
    
    public static File selectFile () {
        System.out.println("#### Insert the file where the summary will be downloaded");
        File outputFile = new File(CmdInputOutput.selectStringOption());
        if (outputFile.exists()) {
            System.out.println("#### The file already exists. Do you want to overwrite it? (Yes/No)");
            String yesNoOption = CmdInputOutput.selectStringOption();
            while ((outputFile.exists()) && (!(yesNoOption.compareTo("Yes") == 0) | !(yesNoOption.compareTo("No") == 0))) {
                if (yesNoOption.compareTo("Yes") == 0) {
                    break;
                } else if (yesNoOption.compareTo("No") == 0) {
                    System.out.println("#### Insert the file where the summary will be downloaded");
                    outputFile = new File(CmdInputOutput.selectStringOption());
                } else {
                    System.out.println("#### Only permit 'Yes'/'No' values:");
                    yesNoOption = CmdInputOutput.selectStringOption();
                }
            }
        }
        return outputFile;
    }
    
    public static File selectReadableFile () {
        System.out.println("#### Insert the file to read");
        File outputFile = new File(CmdInputOutput.selectStringOption());
        if ( (! outputFile.exists()) | (outputFile.isDirectory()) ) {
            System.out.println("#### The file does not exists or is a directory. Do you want to specify a new one? (Yes/No)");
            String yesNoOption = CmdInputOutput.selectStringOption();
            while ( ( (! outputFile.exists()) | (outputFile.isDirectory()) ) && (!(yesNoOption.compareTo("Yes") == 0) | !(yesNoOption.compareTo("No") == 0))) {
                if (yesNoOption.compareTo("No") == 0) {
                    System.exit(-1);
                } else if (yesNoOption.compareTo("Yes") == 0) {
                    return selectReadableFile();
                } else {
                    System.out.println("#### Only permit 'Yes'/'No' values:");
                    yesNoOption = CmdInputOutput.selectStringOption();
                }
            }
        }
        return outputFile;
    }
    
    public static File selectDirectoryPath (File localDirWithFiles) {
        
        // Inform about the path of the file...
        if (!(localDirWithFiles.exists())) {
            localDirWithFiles.mkdir();
        }
        System.out.println("");
        System.out.println("#### The current local directory where files are downloaded is:");
        System.out.println("#### " + localDirWithFiles.getAbsolutePath());
        System.out.println("#### Do you want to change it? (Yes/No)");
        String yesNoOption = CmdInputOutput.selectStringOption();
        while (!(yesNoOption.compareTo("Yes") == 0) | !(yesNoOption.compareTo("No") == 0)) {
            if (yesNoOption.compareTo("Yes") == 0) {
                System.out.println("#### Insert the new directory path:");
                localDirWithFiles = new File(CmdInputOutput.selectStringOption());
                if (!(localDirWithFiles.exists())) {
                    localDirWithFiles.mkdir();
                }
                System.out.println("");
                System.out.println("#### The current local directory where files are downloaded is:");
                System.out.println("   "+localDirWithFiles.getAbsolutePath());
                System.out.println("");
                System.out.println("#### Do you want to change it? (Yes/No)");
                yesNoOption = CmdInputOutput.selectStringOption();
            } else if (yesNoOption.compareTo("No") == 0) {
                break;
            } else {
                System.out.println("#### Only permit 'Yes'/'No' values:");
                yesNoOption = CmdInputOutput.selectStringOption();
            }
        }
        
        if ( localDirWithFiles.isDirectory() ) return localDirWithFiles;
            
        return null;
        
    }
    
    /**
     * Genera un campo Data siempre y cuanto encuentre una fecha que 
     * supone que est expresada en formato YYYY-MM-DD. Si hay ms de
     * uno que cumple esta condicin se quedar con la primera ocurrencia.
     * 
     * @param strDateYearMonthDay
     * @return 
     */
    public static Date getDate (String strDateYearMonthDay) {
                
        // Primero buscamos dicho patrn en el string de entrada...
        // Buscamos el nombre del fichero en el patrn...
        Pattern p = Pattern.compile("\\d\\d\\d\\d-\\d\\d-\\d\\d");
        Matcher m = p.matcher(strDateYearMonthDay);
        if ( m.find() ) {
            strDateYearMonthDay = m.group(0);
            
            // Creamos el objeto fecha.
            java.util.Calendar fecha = Calendar.getInstance();
            Integer year = Integer.parseInt(strDateYearMonthDay.split("-")[0]);
            Integer month = Integer.parseInt(strDateYearMonthDay.split("-")[1]);
            Integer date = Integer.parseInt(strDateYearMonthDay.split("-")[2]);
            fecha.set(year, month, date, 0, 0, 0);
        
            return fecha.getTime();
            
        }
                
        throw new IllegalArgumentException("The str does not contain any date expressed like YYYY-MM-dd");
        
    }
    
    public static String currentTimeStringValue() {

        Calendar cal = Calendar.getInstance();
    	cal.getTime();
    	SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
    	
        return sdf.format(cal.getTime());
        
    }
    
    public static BufferedReader readPlainTextFile ( String pathFile ) throws FileNotFoundException {
        
        BufferedReader br = new BufferedReader(new FileReader(pathFile));
        return br;
        
    }
    
    public static Document readXMLFromFile (String pathFile) throws JDOMException, IOException {
        
        Document doc = null;

        SAXBuilder sb = new SAXBuilder();

        if ( pathFile.toLowerCase().startsWith("http:")) {
            URL url = new URL(pathFile);
            doc = sb.build(url);
        }
        else  {
            doc = sb.build(new File(pathFile));
        }
        
        return doc;
        
    }
    
    public static File writeXMLToFile (Document doc, String outputFile) throws IOException {        
        XMLOutputter xmlOutput = new XMLOutputter();
        xmlOutput.setFormat(Format.getPrettyFormat());
        xmlOutput.output(doc, new FileWriter(outputFile));
        //xmlOutput.output(doc, System.out);
        return new File(outputFile);
    }
    
    public static String getXMLString (Document doc, String outputfile) throws IOException {
        
        StringWriter stringWriter = new StringWriter();
        
        XMLOutputter xmlOutput = new XMLOutputter();
        xmlOutput.setFormat(Format.getPrettyFormat());
        xmlOutput.output(doc, stringWriter);
        
        stringWriter.close();
        return stringWriter.toString();
        
    }
    
    /**
     * Return the operative system in execution time
     * 
     * @return Operative system specified in type TypeOfOperativeSystem
     */
    public static TypeOfOperativeSystem getOperativeSystem () {
        
        String OS = System.getProperty("os.name").toLowerCase();
        
        if (OS.indexOf("win") >= 0) {
            return TypeOfOperativeSystem.WINDOWS;
        }
        
        if (OS.indexOf("mac") >= 0) {
            return TypeOfOperativeSystem.MACOSX;
        }
        
        if (OS.indexOf("nix") >= 0 || OS.indexOf("nux") >= 0 || OS.indexOf("aix") > 0 ) {
            return TypeOfOperativeSystem.LINUX;
        }
     
        if (OS.indexOf("sunos") >= 0) {
            return TypeOfOperativeSystem.SOLARIS;
        }
        
        return null;
        
    }
   
    public static String toString ( String[] args ) {
    	
    	String inputParameters = "";
		for ( String currenParam : args ) { inputParameters = inputParameters +" "+currenParam; }
		return inputParameters;
    	
    }
    
}
