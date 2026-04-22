package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table (name="product_detail")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductDetail {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Product Name  is required")
	@Column(name = "name", nullable = false, unique = true)
	private String name;
	
	@NotBlank(message = "Product Description  is required")
	@Column(name = "description", nullable = false)
	private String description;
	 
	
	@Column(name = "created_date", updatable = false)
	private LocalDateTime createdDate;

	@Column(name = "updated_date")
	private LocalDateTime updatedDate;
	
	@NotBlank(message = "Barcode  is required")
	@Column(name = "barcode", nullable = false)
	private String barcode;
	
	@NotBlank(message = "Package Type  is required")
	@Column(name = "package_type", nullable = false)
	private String packageType;

	@Column(name = "package_date")
	private LocalDateTime packageDate;
	
	@Column(name = "expiry_date")
	private LocalDateTime expiryDate;
	
	@Column(name = "remarks")
	private String remarks;


	@PrePersist
	protected void onCreate() {
		createdDate = LocalDateTime.now();
		updatedDate = LocalDateTime.now();
	}

	@PreUpdate
	protected void onUpdate() {
		updatedDate = LocalDateTime.now();
	}
	
	
}
