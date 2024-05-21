package com.example.demo.entities;

import java.util.Date;
import java.util.List;



import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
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

	    @Lob
	    @Column(columnDefinition = "BLOB")
	    private byte[] photo;

	    
	    @JsonFormat(pattern = "yyyy-mm-dd")

	    private Date date_dispo;

	    @ManyToMany(mappedBy = "clients")
	    @JsonIgnore
	    @ToString.Exclude
	    private List<User> users;


}
