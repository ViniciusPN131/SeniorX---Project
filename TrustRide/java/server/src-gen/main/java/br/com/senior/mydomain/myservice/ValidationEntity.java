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
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import org.hibernate.annotations.GenericGenerator;

import br.com.senior.custom.CustomEntity;
import br.com.senior.custom.odata.entity.ODataEntity;

import javax.persistence.FetchType;
import javax.persistence.ManyToOne;
import javax.persistence.JoinColumn;
import javax.persistence.Transient;
import org.springframework.data.domain.Persistable;

@Entity(name="my_domain.my_service.ValidationEntity")
@ODataEntity(id = "validation")
@Table(name="validation")
public class ValidationEntity extends CustomEntity implements Persistable<java.util.UUID> {
	
	public static final String SECURITY_RESOURCE = "res://senior.com.br/my_domain/my_service/entities/validation";

	/**
	 * ID único da validação
	 */
	@Id
	@GeneratedValue(generator = "uuid2")
	@GenericGenerator(name = "uuid2", strategy = "uuid2")
	@Column(name = "id", updatable = false)
	private java.util.UUID id;
	
	/**
	 * Usuário associado à validação
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "app_user")
	private AppUserEntity appUser;
	
	/**
	 * Tipo de validação
	 */
	@Enumerated(EnumType.STRING)
	@Column(name = "validation")
	private ValidationType validation;
	
	/**
	 * Numero do documento para validação
	 */
	@Column(name = "document_code")
	private String documentCode;
	
	/**
	 * Status atual da validação
	 */
	@Enumerated(EnumType.STRING)
	@Column(name = "status")
	private ValidationStatus status;
	
	/**
	 * Data da validação
	 */
	@Column(name = "validation_date")
	private java.time.LocalDate validationDate;
	
	@Transient
	private boolean _newEntity;
	
	@Override
	public java.util.UUID getPk() {
		return this.id;
	}
	
	@Override
	public String getServiceEntityName() {
		return "validation";
	}
	
	public java.util.UUID getId() {
		return id;
	}
	
	public AppUserEntity getAppUser() {
		return appUser;
	}
	
	public ValidationType getValidation() {
		return validation;
	}
	
	public String getDocumentCode() {
		return documentCode;
	}
	
	public ValidationStatus getStatus() {
		return status;
	}
	
	public java.time.LocalDate getValidationDate() {
		return validationDate;
	}
	
	public void setId(java.util.UUID id) {
		this.id = id;
	}
	
	public void setAppUser(AppUserEntity appUser) {
		this.appUser = appUser;
	}
	
	public void setValidation(ValidationType validation) {
		this.validation = validation;
	}
	
	public void setDocumentCode(String documentCode) {
		this.documentCode = documentCode;
	}
	
	public void setStatus(ValidationStatus status) {
		this.status = status;
	}
	
	public void setValidationDate(java.time.LocalDate validationDate) {
		this.validationDate = validationDate;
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
	    if (!(obj instanceof ValidationEntity)) {
	        return false;
	    }
	    ValidationEntity other = (ValidationEntity) obj;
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
		ValidationEntityStringSerializer.INSTANCE.serialize(this, sb, appended);
	}
	
}
