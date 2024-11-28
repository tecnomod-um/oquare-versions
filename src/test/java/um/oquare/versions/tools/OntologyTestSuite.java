package um.oquare.versions.tools;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import org.junit.Ignore;
import org.junit.Test;
import org.semanticweb.HermiT.Configuration;
import org.semanticweb.HermiT.Reasoner;
import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.MissingImportHandlingStrategy;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.model.OWLOntologyIRIMapper;
import org.semanticweb.owlapi.model.OWLOntologyManager;
import org.semanticweb.owlapi.reasoner.OWLReasoner;

import um.owlapi.utils.CatalogXmlIRIMapper;

public class OntologyTestSuite {
	private static final String INPUT_FOLDER = "/home/fabad/ontologies/siemens2/all_ontologies";
	private static final String OUTPUT = "/home/fabad/ontologies/siemens2/qualityCheck.tsv";
	private static final String CATALOG_FILE_NAME = "catalog-v001.xml";
	private static final String ERROR_NAMESPACE = "http://org.semanticweb.owlapi/error#";
	
	@Test
	@Ignore
	public void test2() throws OWLOntologyCreationException {
//		OWLOntologyManager  ontologyManager = OWLManager.createConcurrentOWLOntologyManager();
//		OWLOntologyIRIMapper iriMapper = null;
//		try {
//			iriMapper = new CatalogXmlIRIMapper(Path.of(INPUT_FOLDER, CATALOG_FILE_NAME).toFile().getAbsolutePath());
//		} catch (IOException e) {}
//		
//		ontologyManager.getIRIMappers().add(iriMapper);
//		
//		OWLOntology ontology = ontologyManager.loadOntologyFromOntologyDocument(Path.of(INPUT_FOLDER, "CoreOntologies__energy__base__quality-extension__annotations__1.1__quality-extension_annotations_VIEW.ttl").toFile());
		
		TestResult x = this.testLoadOntology(Path.of(INPUT_FOLDER, "CoreOntologies__third-party-modules__qudt__schema__SCHEMA_QUDT-MATHEMATICS-v2.1.ttl").toFile());
		System.out.println(x);
		
	}
	
	@Test
	public void test() throws IOException, OWLOntologyCreationException {
		File inputFolder = new File(INPUT_FOLDER);
		Map<File, List<TestResult>> results = new HashMap<>();
		for (File file : inputFolder.listFiles()) {
			if (file.isDirectory()) {
				continue;
			}
			
			if (CATALOG_FILE_NAME.equals(file.getName())) {
				continue;
			}
			
			List<TestResult> ontologyResults = testOntology(file);
			results.put(file, ontologyResults);
		}
		BufferedWriter writer = new BufferedWriter(new FileWriter(OUTPUT));
		writer.write(exportTestResults(results));
		writer.close();
	}

	private List<TestResult> testOntology(File file) {
		List<TestResult> testResults = new ArrayList<>();
		
		TestResult loadResult = testLoadOntology(file);
		testResults.add(loadResult);
		OWLOntology ontology = loadResult.getOntology();
		
		if (ontology != null) {
			TestResult errorClassResult = testOntologyErrors(file, ontology);
			testResults.add(errorClassResult);
			
			TestResult consistencyResult = testOntologyConsistency(file, ontology);
			testResults.add(consistencyResult);
		}
		
		return testResults;
		
	}

	private TestResult testLoadOntology(File file) {
		OWLOntologyManager  ontologyManager = OWLManager.createConcurrentOWLOntologyManager();
		OWLOntologyIRIMapper iriMapper = null;
		try {
			iriMapper = new CatalogXmlIRIMapper(Path.of(INPUT_FOLDER, CATALOG_FILE_NAME).toFile().getAbsolutePath());
		} catch (IOException e) {
			// never will happen
		}
		ontologyManager.getIRIMappers().add(iriMapper);
		// ontologyManager.getOntologyConfigurator().setMissingImportHandlingStrategy(MissingImportHandlingStrategy.SILENT);
		OWLOntology ontology = null;
		try {
			ontology = ontologyManager.loadOntologyFromOntologyDocument(file);
		} catch (Exception e) {
			//return new TestResult(null, file, "Ontology load", 1, e.getClass().getSimpleName());
			e.printStackTrace();
			return new TestResult(null, file, "Ontology load", 1, e.getMessage().split("\n")[0]);
		}
		return new TestResult(ontology, file, "Ontology load", 1, "ok");
	}
	
	private TestResult testOntologyErrors(File ontologyFile, OWLOntology ontology) {
		Set<OWLClass> errorClasses = getErrorClasses(ontology);
		if (errorClasses.isEmpty()) {
			return new TestResult(ontology, ontologyFile, "Error classes", 2, "ok");
		} else {
			return new TestResult(ontology, ontologyFile, "Error classes", 2, String.valueOf(errorClasses.size()));
		}
	}
	
	private TestResult testOntologyConsistency(File ontologyFile, OWLOntology ontology) {
		try {
			OWLReasoner reasoner = new Reasoner(new Configuration(), ontology);
			
			if (reasoner.isConsistent()) {
				return new TestResult(ontology, ontologyFile, "Consistency", 3, "ok");
			} else {
				return new TestResult(ontology, ontologyFile, "Consistency", 3, "Inconsistent");
			}
		} catch(Exception e) {
			return new TestResult(ontology, ontologyFile, "Consistency", 3, e.getClass().getSimpleName());
		}
	}
	
	private Set<OWLClass> getErrorClasses(OWLOntology ontology) {
		return ontology.classesInSignature().filter(owlClass -> (owlClass.getIRI().toString().startsWith(ERROR_NAMESPACE))).collect(Collectors.toSet());
	}
	
	private String exportTestResults(Map<File, List<TestResult>> results) {
		StringBuilder sb = new StringBuilder();
		sb.append("Ontology");
		sb.append("\t");
		sb.append("Ontology load");
		sb.append("\t");
		sb.append("Error classes");
		sb.append("\t");
		sb.append("Consistency");
		sb.append("\n");
		for (Entry <File, List<TestResult>> entry : results.entrySet()) {
			File ontologyFile = entry.getKey();
			sb.append(ontologyFile.getName());
			List<TestResult> resultList = entry.getValue();
			Collections.sort(resultList, new Comparator<TestResult>() {

				@Override
				public int compare(TestResult o1, TestResult o2) {
					return Integer.valueOf(o1.getPhaseOrder()).compareTo(Integer.valueOf(o2.getPhaseOrder()));
				}
				
			});
			for(TestResult result : entry.getValue()) {
				sb.append("\t");
				sb.append(result.status);
			}
			sb.append("\n");
		}
		return sb.toString();
	}
	
	private class TestResult {
		@Override
		public String toString() {
			StringBuilder builder = new StringBuilder();
			builder.append("TestResult [ontology=");
			builder.append(ontology);
			builder.append(", file=");
			builder.append(file);
			builder.append(", phase=");
			builder.append(phase);
			builder.append(", phaseOrder=");
			builder.append(phaseOrder);
			builder.append(", status=");
			builder.append(status);
			builder.append("]");
			return builder.toString();
		}
		private OWLOntology ontology;
		private File file;
		private String phase;
		private int phaseOrder;
		private String status;
		public TestResult(OWLOntology ontology, File file, String phase, int phaseOrder, String status) {
			super();
			this.ontology = ontology;
			this.file = file;
			this.phase = phase;
			this.phaseOrder = phaseOrder;
			this.status = status;
		}
		public OWLOntology getOntology() {
			return ontology;
		}
		public void setOntology(OWLOntology ontology) {
			this.ontology = ontology;
		}
		public File getFile() {
			return file;
		}
		public void setFile(File file) {
			this.file = file;
		}
		public String getPhase() {
			return phase;
		}
		public void setPhase(String phase) {
			this.phase = phase;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public int getPhaseOrder() {
			return phaseOrder;
		}
		public void setPhaseOrder(int phaseOrder) {
			this.phaseOrder = phaseOrder;
		}
		
		
	}

}
