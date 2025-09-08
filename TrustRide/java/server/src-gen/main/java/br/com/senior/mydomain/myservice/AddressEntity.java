/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.GeneratedValue;
import org.hibernate.annotations.GenericGenerator;

import br.com.senior.custom.CustomEntity;
import br.com.senior.custom.odata.entity.ODataEntity;
import javax.persistence.Transient;
import org.springframework.data.domain.Persistable;

@Entity(name="my_domain.my_service.AddressEntity")
@ODataEntity(id = "address")
@Table(name="address")
public class AddressEntity extends CustomEntity implements Persistable<java.util.UUID> {
	
	public static final String SECURITY_RESOURCE = "res://senior.com.br/my_domain/my_service/entities/address";

	/**
	 * ID único do endereço
	 */
	@Id
	@GeneratedValue(generator = "uuid2")
	@GenericGenerator(name = "uuid2", strategy = "uuid2")
	@Column(name = "id", updatable = false)
	private java.util.UUID id;
	
	/**
	 * Nome da rua
	 */
	@Column(name = "street")
	private String street;
	
	/**
	 * Número do endereço
	 */
	@Column(name = "number")
	private Long number;
	
	/**
	 * Complemento do endereço
	 */
	@Column(name = "complement")
	private String complement;
	
	/**
	 * Bairro
	 */
	@Column(name = "neighborhood")
	private String neighborhood;
	
	/**
	 * Cidade
	 */
	@Column(name = "city")
	private String city;
	
	/**
	 * Estado
	 */
	@Column(name = "state")
	private String state;
	
	/**
	 * País
	 */
	@Column(name = "country")
	private String country;
	
	/**
	 * CEP
	 */
	@Column(name = "zip_code")
	private String zipCode;
	
	/**
	 * Coordenada de latitude
	 */
	@Column(name = "latitude")
	private Double latitude;
	
	/**
	 * Coordenada de longitude
	 */
	@Column(name = "longitude")
	private Double longitude;
	
	@Transient
	private boolean _newEntity;
	
	@Override
	public java.util.UUID getPk() {
		return this.id;
	}
	
	@Override
	public String getServiceEntityName() {
		return "address";
	}
	
	public java.util.UUID getId() {
		return id;
	}
	
	public String getStreet() {
		return street;
	}
	
	public Long getNumber() {
		return number;
	}
	
	public String getComplement() {
		return complement;
	}
	
	public String getNeighborhood() {
		return neighborhood;
	}
	
	public String getCity() {
		return city;
	}
	
	public String getState() {
		return state;
	}
	
	public String getCountry() {
		return country;
	}
	
	public String getZipCode() {
		return zipCode;
	}
	
	public Double getLatitude() {
		return latitude;
	}
	
	public Double getLongitude() {
		return longitude;
	}
	
	public void setId(java.util.UUID id) {
		this.id = id;
	}
	
	public void setStreet(String street) {
		this.street = street;
	}
	
	public void setNumber(Long number) {
		this.number = number;
	}
	
	public void setComplement(String complement) {
		this.complement = complement;
	}
	
	public void setNeighborhood(String neighborhood) {
		this.neighborhood = neighborhood;
	}
	
	public void setCity(String city) {
		this.city = city;
	}
	
	public void setState(String state) {
		this.state = state;
	}
	
	public void setCountry(String country) {
		this.country = country;
	}
	
	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}
	
	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}
	
	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}
	
	@Override
	public boolean isNew() {
		return _newEntity;
	}
	
	public void defineAsNewEntity() {
		this._newEntity = true;
	}
	
	@Override
	public int hashCode() {
	    int ret = 1;
	    if (id != null) {
	        ret = 31 * ret + id.hashCode();
	    }
	    return ret;
	}
	
	@Override
	public boolean equals(Object obj) {
	    if (this == obj) {
	        return true;
	    }
	    if (!(obj instanceof AddressEntity)) {
	        return false;
	    }
	    AddressEntity other = (AddressEntity) obj;
	    if (id == null) {
	        return false;
	    }
	    if ((id != null) && !id.equals(other.id)) {
	        return false;
	    }
	    return true;
	}
	
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		toString(sb, new ArrayList<>());
		return sb.toString();
	}
	
	void toString(StringBuilder sb, List<Object> appended) {
		AddressEntityStringSerializer.INSTANCE.serialize(this, sb, appended);
	}
	
}
