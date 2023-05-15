package um.oquare.beans;

import static org.junit.Assert.assertNotNull;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.OquareBasicMetrics;
import um.library.xml.LoadFromXML;

public class Test_OquareBasicMetrics {

	public static String xmlValue = null;
	
	@BeforeClass
	public static void oneTimeSetUp () {
		
		xmlValue = "";
		xmlValue += "<oquareBasicMetrics>"+"\n";
		xmlValue += "  <numeroCaminosTotales>209</numeroCaminosTotales>"+"\n";
		xmlValue += "  <numeroClases>259</numeroClases>"+"\n";
		xmlValue += "  <numeroClasesHoja>209</numeroClasesHoja>"+"\n";
		xmlValue += "  <numeroClasesMasDeUnPadreDirecto_Ass>0</numeroClasesMasDeUnPadreDirecto_Ass>"+"\n";
		xmlValue += "  <numeroClasesMasDeUnPadreDirecto_Inf>0</numeroClasesMasDeUnPadreDirecto_Inf>"+"\n";
		xmlValue += "  <numeroPropiedades>1</numeroPropiedades>"+"\n";
		xmlValue += "  <numeroTotalDeInstancias>1</numeroTotalDeInstancias>"+"\n";
		xmlValue += "  <profundidadMaxima_Ass>7</profundidadMaxima_Ass>"+"\n";
		xmlValue += "  <profundidadMaxima_Inf>8</profundidadMaxima_Inf>"+"\n";
		xmlValue += "  <numeroCiclos_Ass>1</numeroCiclos_Ass>"+"\n";
		xmlValue += "  <numeroCiclos_Inf>-1</numeroCiclos_Inf>"+"\n";
		xmlValue += "  <sumaAnotaciones>259</sumaAnotaciones>"+"\n";
		xmlValue += "  <sumaAtributos>0</sumaAtributos>"+"\n";
		xmlValue += "  <sumaCaminosHojaHastaThing>1096</sumaCaminosHojaHastaThing>"+"\n";
		xmlValue += "  <sumaPadresDirectosClasesHoja>209</sumaPadresDirectosClasesHoja>"+"\n";
		xmlValue += "  <sumaPadresDirectosClases_Ass>258</sumaPadresDirectosClases_Ass>"+"\n";
		xmlValue += "  <sumaPadresDirectosClases_Inf>259</sumaPadresDirectosClases_Inf>"+"\n";
		xmlValue += "  <sumaRelacionesClase>467</sumaRelacionesClase>"+"\n";
		xmlValue += "  <sumaRelacionesThing>1</sumaRelacionesThing>"+"\n";
		xmlValue += "</oquareBasicMetrics>"+"\n";
	}
	
	@Test
	public void test() throws JAXBException, UnsupportedEncodingException {
		// STEP 1: Load the XML
		OquareBasicMetrics value = (OquareBasicMetrics) LoadFromXML.string2obj(OquareBasicMetrics.class, xmlValue);
		assertNotNull(value);
	}

}
