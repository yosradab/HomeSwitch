package com.example.demo.entities;



import java.util.Date;

import java.util.List;
import java.util.Optional;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Entity
@Table(name = "PaymentIntentDto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder

public class PaymentIntentDto implements java.io.Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @JsonProperty("id") 
    private long  id;


	    private String description;
	    private int amount;
	    private Currency currency;
	    
	   
	    private int pincode;
	    private String cardType;
	    private int cardNumber;
	    private Date expDate;
	    private String CVV;
	    
	    @ManyToOne
	    @JoinColumn(name = "ClientId") 
	    private Client client;
	   
	}



