package com.example.demo.entities;





import javax.persistence.*;



import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Table(name ="Role")

@Builder

@Entity
@Getter
@Setter
@NoArgsConstructor 
@AllArgsConstructor 
@ToString

public class Role implements java.io.Serializable{
  
	private static final long serialVersionUID = 1L;
	/**
	 * 
	 */
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Enumerated(EnumType.STRING)
    private RoleType roleType;
   // @ManyToMany(mappedBy="roles",cascade =CascadeType.ALL)
   // @JsonIgnore
    //@ToString.Exclude
  //  private Set<User> users;
}
