/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.List;

public class AddressEntityStringSerializer {
	
	public static final AddressEntityStringSerializer INSTANCE = new AddressEntityStringSerializer();
    
    public void serialize(AddressEntity address, StringBuilder sb, List<Object> appended) {
		sb.append(address.getClass().getSimpleName()).append(" [");
		if (appended.contains(address)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(address);
		serializeId(address, sb);
		sb.append(", ");
		serializeStreet(address, sb);
		sb.append(", ");
		serializeNumber(address, sb);
		sb.append(", ");
		serializeComplement(address, sb);
		sb.append(", ");
		serializeNeighborhood(address, sb);
		sb.append(", ");
		serializeCity(address, sb);
		sb.append(", ");
		serializeState(address, sb);
		sb.append(", ");
		serializeCountry(address, sb);
		sb.append(", ");
		serializeZipCode(address, sb);
		sb.append(", ");
		serializeLatitude(address, sb);
		sb.append(", ");
		serializeLongitude(address, sb);
		sb.append(", ").append(", ");
		sb.append(']');
	}
	
	protected void serializeId(AddressEntity address, StringBuilder sb) {
		sb.append("id=").append(address.getId() == null ? "null" : address.getId());
	}
	
	protected void serializeStreet(AddressEntity address, StringBuilder sb) {
		sb.append("street=").append(address.getStreet() == null ? "null" : address.getStreet());
	}
	
	protected void serializeNumber(AddressEntity address, StringBuilder sb) {
		sb.append("number=").append(address.getNumber() == null ? "null" : address.getNumber());
	}
	
	protected void serializeComplement(AddressEntity address, StringBuilder sb) {
		sb.append("complement=").append(address.getComplement() == null ? "null" : address.getComplement());
	}
	
	protected void serializeNeighborhood(AddressEntity address, StringBuilder sb) {
		sb.append("neighborhood=").append(address.getNeighborhood() == null ? "null" : address.getNeighborhood());
	}
	
	protected void serializeCity(AddressEntity address, StringBuilder sb) {
		sb.append("city=").append(address.getCity() == null ? "null" : address.getCity());
	}
	
	protected void serializeState(AddressEntity address, StringBuilder sb) {
		sb.append("state=").append(address.getState() == null ? "null" : address.getState());
	}
	
	protected void serializeCountry(AddressEntity address, StringBuilder sb) {
		sb.append("country=").append(address.getCountry() == null ? "null" : address.getCountry());
	}
	
	protected void serializeZipCode(AddressEntity address, StringBuilder sb) {
		sb.append("zipCode=").append(address.getZipCode() == null ? "null" : address.getZipCode());
	}
	
	protected void serializeLatitude(AddressEntity address, StringBuilder sb) {
		sb.append("latitude=").append(address.getLatitude() == null ? "null" : address.getLatitude());
	}
	
	protected void serializeLongitude(AddressEntity address, StringBuilder sb) {
		sb.append("longitude=").append(address.getLongitude() == null ? "null" : address.getLongitude());
	}
}
