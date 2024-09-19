package com.example.demo.entities;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonBackReference;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "booking")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Booking implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty("id") 
    private Long id;

    @JsonProperty("Demand")
    private String Demand;

   
   
    @ManyToOne
    @JoinColumn(name = "clientDemanded") 
    @JsonBackReference ("clientDemandedRef")
    @ToString.Exclude
    private Client clientDemanded;

    @ManyToOne
    @JoinColumn(name = "clientConnected")
    @JsonBackReference("clientConnectedRef")
 
    @ToString.Exclude
    private Client clientConnected;

    @JsonProperty("approved")
    private boolean approved;

    public static long getSerialversionuid() {
        return serialVersionUID;
    }
}
