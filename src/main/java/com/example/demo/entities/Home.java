package com.example.demo.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name ="Home")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

	public class Home implements java.io.Serializable {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "location_name")
    @JsonProperty("locationName")
    private String locationName;
    
    @JsonProperty("latitude")
    @Column(name = "latitude")
    private double latitude;
    
    @JsonProperty("longitude")
    @Column(name = "longitude")
    private double longitude;
}
	   
	    
	


