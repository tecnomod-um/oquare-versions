package um.gwt.shared.oquare.model;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import um.gwt.shared.oquare.astrid.EndpointStates;
import um.gwt.shared.oquare.astrid.Interval;

@XmlRootElement
public class OquareInterval implements Serializable {

	private static final long serialVersionUID = -7008378225914685860L;
	
	private EndpointStates leftEndpointState;
	private double leftEndpoint;
	private double rightEndpoint;
	private EndpointStates rightEndpointState;
	
	@SuppressWarnings("unused")
	private OquareInterval () {
		// bindx.toXML
	}
	
	public OquareInterval(Interval interval) {
		this.leftEndpointState = interval.getLeftEndpointState();
		this.leftEndpoint = interval.getLeftEndpoint();
		this.rightEndpoint = interval.getRightEndpoint();
		this.rightEndpointState = interval.getRightEndpointState();
	}
	
	// GETTERS AND SETTERS
	
	@XmlElement
	public EndpointStates getLeftEndpointState() {
		return leftEndpointState;
	}
	
	public void setLeftEndpointState(EndpointStates leftEndpointState) {
		this.leftEndpointState = leftEndpointState;
	}
	
	@XmlElement
	public double getLeftEndpoint() {
		return leftEndpoint;
	}
	
	public void setLeftEndpoint(double leftEndpoint) {
		this.leftEndpoint = leftEndpoint;
	}
	
	@XmlElement
	public EndpointStates getRightEndpointState() {
		return rightEndpointState;
	}
	
	public void setRightEndpointState(EndpointStates rightEndpointState) {
		this.rightEndpointState = rightEndpointState;
	}
	
	@XmlElement
	public double getRightEndpoint() {
		return rightEndpoint;
	}
	
	public void setRightEndpoint(double rightEndpoint) {
		this.rightEndpoint = rightEndpoint;
	}
	
	// TO STRING
	
	@Override
	public String toString() {
		String toReturn = "";
		switch( getLeftEndpointState()) {
			case CLOSED:
				toReturn += "[";
				break;
			case INFINITE:
				toReturn += "inf";
				break;
			case OPEN:
				toReturn += "(";
				break;
		}
		toReturn += getLeftEndpoint() + ", "+ getRightEndpoint();
		switch( getRightEndpointState()) {
			case CLOSED:
				toReturn += "]";
				break;
			case INFINITE:
				toReturn += "inf";
				break;
			case OPEN:
				toReturn += ")";
				break;
		}
		return toReturn;
	}
	
}
