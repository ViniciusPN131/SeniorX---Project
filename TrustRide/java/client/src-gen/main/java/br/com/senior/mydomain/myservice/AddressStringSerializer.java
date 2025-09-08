package br.com.senior.mydomain.myservice;

import java.util.List;

public class AddressStringSerializer {
    
	public static final AddressStringSerializer INSTANCE = new AddressStringSerializer();
    
    public void serialize(Address address, StringBuilder sb, List<Object> appended) {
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
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeId(Address address, StringBuilder sb) {
		sb.append("id=").append(address.id == null ? "null" : address.id);
	}
	
	protected void serializeStreet(Address address, StringBuilder sb) {
		sb.append("street=").append(address.street == null ? "null" : address.street);
	}
	
	protected void serializeNumber(Address address, StringBuilder sb) {
		sb.append("number=").append(address.number == null ? "null" : address.number);
	}
	
	protected void serializeComplement(Address address, StringBuilder sb) {
		sb.append("complement=").append(address.complement == null ? "null" : address.complement);
	}
	
	protected void serializeNeighborhood(Address address, StringBuilder sb) {
		sb.append("neighborhood=").append(address.neighborhood == null ? "null" : address.neighborhood);
	}
	
	protected void serializeCity(Address address, StringBuilder sb) {
		sb.append("city=").append(address.city == null ? "null" : address.city);
	}
	
	protected void serializeState(Address address, StringBuilder sb) {
		sb.append("state=").append(address.state == null ? "null" : address.state);
	}
	
	protected void serializeCountry(Address address, StringBuilder sb) {
		sb.append("country=").append(address.country == null ? "null" : address.country);
	}
	
	protected void serializeZipCode(Address address, StringBuilder sb) {
		sb.append("zipCode=").append(address.zipCode == null ? "null" : address.zipCode);
	}
	
	protected void serializeLatitude(Address address, StringBuilder sb) {
		sb.append("latitude=").append(address.latitude == null ? "null" : address.latitude);
	}
	
	protected void serializeLongitude(Address address, StringBuilder sb) {
		sb.append("longitude=").append(address.longitude == null ? "null" : address.longitude);
	}
}
