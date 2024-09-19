package com.example.demo.entities;

import java.util.Date;

import java.util.List;
import java.util.Optional;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;

import javax.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Entity
@Table(name = "Client")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class Client  implements java.io.Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @JsonProperty("id") 
	    private Long idClient;
	    private String FirstName;
	    private String Lastname;
	    private String email;
	    private String CIN;
	    private boolean hasPaid;
	    private String message;
	   
	    @JsonProperty("available")
		private Boolean available; 
		@JsonFormat(pattern = "yyyy-mm-dd")

	    private Date RdvDemand;
		@JsonFormat(pattern = "yyyy-mm-dd")
	    private Date rdv;		  
		  // Start date and time of the booking
		 @Temporal(TemporalType.TIMESTAMP)
		 @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
	    private Date start;
		 @Temporal(TemporalType.TIMESTAMP)
		    private Date dateTime;
		  //End date and time of the booking
		 @Temporal(TemporalType.TIMESTAMP)
		 @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
		 private Date end;

	    
		  @ManyToOne
		    @JoinColumn(name = "Booking_id") 
		  @JsonBackReference
		  @JsonIgnore
		    @ToString.Exclude
		    private Booking booking;

	    @ManyToMany(mappedBy = "clients")
	    @JsonIgnore
	    @ToString.Exclude
	    private List<User> users;
	    
	    @OneToMany
	    private List<PaymentIntentDto> paymentIntentDto;
		public void setIdClient(Long id) {
			// TODO Auto-generated method stub
			
		}
		
		

}
