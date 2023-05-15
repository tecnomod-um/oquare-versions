package um.gwt.shared.oquare.model;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class OquarePerformanceInformation implements Serializable {

	private static final long serialVersionUID = -9157750793476411434L;
	
	private TypeOfProcessing processingType = null;
	private Long jvmMaxMem = null;
	private Long oquareExecutionTime = null;
	private Integer classesInSignature = null;
	private Integer leafClassesInSignature = null;
	private Long classificationTime = null;
	private Long neo4GraphBuiltTime = null;
	private Long pathSearchTime = null;
	
	public OquarePerformanceInformation() {
	}
	
	@XmlElement
	public TypeOfProcessing getProcessingType() {
		return processingType;
	}
	
	public void setProcessingType(TypeOfProcessing processingType) {
		this.processingType = processingType;
	}
	
	@XmlElement
	public Long getJvmMaxMem() {
		return jvmMaxMem;
	}
	
	public void setJvmMaxMem(Long jvmMaxMem) {
		this.jvmMaxMem = jvmMaxMem;
	}
	
	@XmlElement
	public Long getOquareExecutionTime() {
		return oquareExecutionTime;
	}
	
	public void setOquareExecutionTime(Long oquareExecutionTime) {
		this.oquareExecutionTime = oquareExecutionTime;
	}
	
	@XmlElement
	public Integer getClassesInSignature() {
		return classesInSignature;
	}
	
	public void setClassesInSignature(Integer classesInSignature) {
		this.classesInSignature = classesInSignature;
	}
	
	@XmlElement
	public Integer getLeafClassesInSignature() {
		return leafClassesInSignature;
	}
	
	public void setLeafClassesInSignature(Integer leafClassesInSignature) {
		this.leafClassesInSignature = leafClassesInSignature;
	}
	
	@XmlElement
	public Long getClassificationTime() {
		return classificationTime;
	}
	
	public void setClassificationTime(Long classificationTime) {
		this.classificationTime = classificationTime;
	}
	
	@XmlElement
	public Long getNeo4GraphBuiltTime() {
		return neo4GraphBuiltTime;
	}
	
	public void setNeo4GraphBuiltTime(Long neo4GraphBuiltTime) {
		this.neo4GraphBuiltTime = neo4GraphBuiltTime;
	}
	
	@XmlElement
	public Long getPathSearchTime() {
		return pathSearchTime;
	}
	
	public void setPathSearchTime(Long pathSearchTime) {
		this.pathSearchTime = pathSearchTime;
	}
	
}
