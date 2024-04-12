package com.example.demo.entities;



import java.util.List;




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
@Table(name = "Admin")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class Admin  implements java.io.Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @JsonProperty("id") 
	    private Long idAdmin;
	    private String FirstName;
	    private String Lastname;
	    private String email;
	    private String CIN;
	    
	    @ManyToMany(mappedBy = "admins")
	    @JsonIgnore
	    @ToString.Exclude
	    private List<User> users;

}
