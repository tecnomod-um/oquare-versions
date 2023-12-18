package um.gwt.shared.oquare.model;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class OquareBasicMetrics implements Serializable {

	private static final long serialVersionUID = 3552650602838101845L;
	
	// Métricas no jerárquicas
	private Integer numberOfClasses;
	private Integer numberOfInstances;		
	private Integer sumOfAnnotations;
	private Integer numberOfUsagesOfProperties;
	private Integer sumOfAttributes;
	
	// Métricas jerárquicas
	private Integer numberOfLeafClasses;
	private Integer sumOfDirectAncestorsOfLeafClasses;
	private Integer sumOfDirectAncestorsOfClasses_Ass;
	private Integer sumOfDirectAncestorsOfClasses_Inf;
	private Integer numberOfClassesWithMoreThanOneDirectAncestor_Ass;
	private Integer numberOfClassesWithMoreThanOneDirectAncestor_Inf;
	private Integer sumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Ass;
	private Integer sumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Inf;
	private Integer sumOfClassRelationships;
	private Integer sumOfThingRelationships;
	
	// Metricas que trabajan con caminos
	private Integer numberOfPaths;
	private Integer sumOfPathLengthsFromLeavesToThing;
	private Integer maxDepth_Ass;
	private Integer maxDepth_Inf;
	private Integer numberOfCycles_Ass;
	private Integer numberOfCycles_Inf;
	
	public OquareBasicMetrics() {
	}
	
	@XmlElement
	public Integer getNumberOfClasses() {
		return numberOfClasses;
	}
	
	public void setNumberOfClasses(Integer numberOfClasses) {
		this.numberOfClasses = numberOfClasses;
	}
	
	@XmlElement
	public Integer getNumberOfLeafClasses() {
		return numberOfLeafClasses;
	}
	
	public void setNumberOfLeafClasses(Integer numberOfLeafClasses) {
		this.numberOfLeafClasses = numberOfLeafClasses;
	}
	
	@XmlElement
	public Integer getNumberOfUsagesOfProperties() {
		return numberOfUsagesOfProperties;
	}
	
	public void setNumberOfUsagesOfProperties(Integer numberOfUsagesOfProperties) {
		this.numberOfUsagesOfProperties = numberOfUsagesOfProperties;
	}
	
	@XmlElement
	public Integer getSumOfDirectAncestorsOfLeafClasses() {
		return sumOfDirectAncestorsOfLeafClasses;
	}
	
	public void setSumOfDirectAncestorsOfLeafClasses(Integer sumOfDirectAncestorsOfLeafClasses) {
		this.sumOfDirectAncestorsOfLeafClasses = sumOfDirectAncestorsOfLeafClasses;
	}	
	
	@XmlElement
	public Integer getSumOfDirectAncestorsOfClasses_Ass() {
		return sumOfDirectAncestorsOfClasses_Ass;
	}
	
	public void setSumOfDirectAncestorsOfClasses_Ass(Integer sumOfDirectAncestorsOfClasses_Ass) {
		this.sumOfDirectAncestorsOfClasses_Ass = sumOfDirectAncestorsOfClasses_Ass;
	}
	
	@XmlElement
	public Integer getSumOfDirectAncestorsOfClasses_Inf() {
		return sumOfDirectAncestorsOfClasses_Inf;
	}
	
	public void setSumOfDirectAncestorsOfClasses_Inf(Integer sumOfDirectAncestorsOfClasses_Inf) {
		this.sumOfDirectAncestorsOfClasses_Inf = sumOfDirectAncestorsOfClasses_Inf;
	}
	
	@XmlElement
	public Integer getSumOfPathLengthsFromLeavesToThing() {
		return sumOfPathLengthsFromLeavesToThing;
	}
	
	public void setSumOfPathLengthsFromLeavesToThing(Integer sumOfPathLengthsFromLeavesToThing) {
		this.sumOfPathLengthsFromLeavesToThing = sumOfPathLengthsFromLeavesToThing;
	}
	
	@XmlElement
	public Integer getNumberOfPaths() {
		return numberOfPaths;
	}
	
	public void setNumberOfPaths(Integer numberOfPaths) {
		this.numberOfPaths = numberOfPaths;
	}
	
	@XmlElement
	public Integer getNumberOfClassesWithMoreThanOneDirectAncestor_Ass() {
		return numberOfClassesWithMoreThanOneDirectAncestor_Ass;
	}
	
	public void setNumberOfClassesWithMoreThanOneDirectAncestor_Ass(Integer numberOfClassesWithMoreThanOneDirectAncestor_Ass) {
		this.numberOfClassesWithMoreThanOneDirectAncestor_Ass = numberOfClassesWithMoreThanOneDirectAncestor_Ass;
	}
	
	@XmlElement
	public Integer getSumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Ass() {
		return sumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Ass;
	}
	
	public void setSumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Ass(Integer sumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Ass) {
		this.sumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Ass = sumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Ass;
	}
	
	@XmlElement
	public Integer getSumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Inf() {
		return sumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Inf;
	}
	
	public void setSumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Inf(Integer sumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Inf) {
		this.sumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Inf = sumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Inf;
	}
	
	@XmlElement
	public Integer getNumberOfClassesWithMoreThanOneDirectAncestor_Inf() {
		return numberOfClassesWithMoreThanOneDirectAncestor_Inf;
	}
	
	public void setNumberOfClassesWithMoreThanOneDirectAncestor_Inf(Integer numberOfClassesWithMoreThanOneDirectAncestor_Inf) {
		this.numberOfClassesWithMoreThanOneDirectAncestor_Inf = numberOfClassesWithMoreThanOneDirectAncestor_Inf;
	}
	
	@XmlElement
	public Integer getNumberOfInstances() {
		return numberOfInstances;
	}

	public void setNumberOfInstances(Integer numberOfInstances) {
		this.numberOfInstances = numberOfInstances;
	}
	
	@XmlElement
	public Integer getSumOfClassRelationships() {
		return sumOfClassRelationships;
	}
	
	public void setSumOfClassRelationships(Integer sumOfClassRelationships) {
		this.sumOfClassRelationships = sumOfClassRelationships;
	}
	
	@XmlElement
	public Integer getSumOfThingRelationships() {
		return sumOfThingRelationships;
	}
	
	public void setSumOfThingRelationships(Integer sumOfThingRelationships) {
		this.sumOfThingRelationships = sumOfThingRelationships;
	}
	
	@XmlElement
	public Integer getSumOfAnnotations() {
		return sumOfAnnotations;
	}
	
	public void setSumOfAnnotations(Integer sumOfAnnotations) {
		this.sumOfAnnotations = sumOfAnnotations;
	}
	
	@XmlElement
	public Integer getSumOfAttributes() {
		return sumOfAttributes;
	}
	
	public void setSumOfAttributes(Integer sumOfAttributes) {
		this.sumOfAttributes = sumOfAttributes;
	}
	
	@XmlElement
	public Integer getMaxDepth_Ass() {
		return maxDepth_Ass;
	}
	
	public void setMaxDepth_Ass(Integer maxDepth_Ass) {
		this.maxDepth_Ass = maxDepth_Ass;
	}
	
	@XmlElement
	public Integer getMaxDepth_Inf() {
		return maxDepth_Inf;
	}
	
	public void setMaxDepth_Inf(Integer maxDepth_Inf) {
		this.maxDepth_Inf = maxDepth_Inf;
	}
	
	@XmlElement
	public Integer getNumberOfCycles_Ass() {
		return numberOfCycles_Ass;
	}
	
	public void setNumberOfCycles_Ass(Integer numberOfCycles_Ass) {
		this.numberOfCycles_Ass = numberOfCycles_Ass;
	}
	
	@XmlElement
	public Integer getNumberOfCycles_Inf() {
		return numberOfCycles_Inf;
	}
	
	public void setNumberOfCycles_Inf(Integer numberOfCycles_Inf) {
		this.numberOfCycles_Inf = numberOfCycles_Inf;
	}
	
	public List<String> getMetricNames() {
		LinkedList<String> nameList = new LinkedList<String>();
		
		nameList.addLast("maxDepth_Ass");
		nameList.addLast("maxDepth_Inf");
		nameList.addLast("numberOfClasses");
		nameList.addLast("numberOfClassesWithMoreThanOneDirectAncestor_Ass");
		nameList.addLast("numberOfClassesWithMoreThanOneDirectAncestor_Inf");
		nameList.addLast("numberOfCycles_Ass");
		nameList.addLast("numberOfCycles_Inf");
		nameList.addLast("numberOfInstances");
		nameList.addLast("numberOfLeafClasses");
		nameList.addLast("numberOfPaths");
		nameList.addLast("numberOfUsagesOfProperties");
		nameList.addLast("sumOfAnnotations");
		nameList.addLast("sumOfAttributes");
		nameList.addLast("sumOfClassRelationships");
		nameList.addLast("sumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Ass");
		nameList.addLast("sumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Inf");
		nameList.addLast("sumOfDirectAncestorsOfClasses_Ass");
		nameList.addLast("sumOfDirectAncestorsOfClasses_Inf");
		nameList.addLast("sumOfDirectAncestorsOfLeafClasses");
		nameList.addLast("sumOfPathLengthsFromLeavesToThing");
		nameList.addLast("sumOfThingRelationships");
		
		return nameList;
	}
	
	public List<Integer> getMetricValues() {
		List<String> metrics = getMetricNames();
		LinkedList<Integer> values = new LinkedList<>();
		for (String metric : metrics) {
			values.addLast(getMetricValue(metric));
		}
		return values;
	}
	
	public Integer getMetricValue(String metric) {
		switch(metric) {
			case "maxDepth_Ass":
				return maxDepth_Ass;
			case "maxDepth_Inf":
				return maxDepth_Inf;
			case "numberOfClasses":
				return numberOfClasses;
			case "numberOfClassesWithMoreThanOneDirectAncestor_Ass":
				return numberOfClassesWithMoreThanOneDirectAncestor_Ass;
			case "numberOfClassesWithMoreThanOneDirectAncestor_Inf":
				return numberOfClassesWithMoreThanOneDirectAncestor_Inf;
			case "numberOfCycles_Ass":
				return numberOfCycles_Ass;
			case "numberOfCycles_Inf":
				return numberOfCycles_Inf;
			case "numberOfInstances":
				return numberOfInstances;
			case "numberOfLeafClasses":
				return numberOfLeafClasses;
			case "numberOfPaths":
				return numberOfPaths;
			case "numberOfUsagesOfProperties":
				return numberOfUsagesOfProperties;
			case "sumOfAnnotations":
				return sumOfAnnotations;
			case "sumOfAttributes":
				return sumOfAttributes;
			case "sumOfClassRelationships":
				return sumOfClassRelationships;
			case "sumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Ass":
				return sumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Ass;
			case "sumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Inf":
				return sumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Inf;
			case "sumOfDirectAncestorsOfClasses_Ass":
				return sumOfDirectAncestorsOfClasses_Ass;
			case "sumOfDirectAncestorsOfClasses_Inf":
				return sumOfDirectAncestorsOfClasses_Inf;
			case "sumOfDirectAncestorsOfLeafClasses":
				return sumOfDirectAncestorsOfLeafClasses;
			case "sumOfPathLengthsFromLeavesToThing":
				return sumOfPathLengthsFromLeavesToThing;
			case "sumOfThingRelationships":
				return sumOfThingRelationships;
			}
		return null;
	}
	
}
