package org.eclipse.jakarta.hello.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@Table(name = "addresses")
@ToString
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nm_address", length = 500, nullable = false)
    private String address;

    @Column(name = "nr_address", length = 10)
    private String number;

    @Column(name = "nm_city", length = 20)
    private String city;

    @Column(name = "nm_state", length = 20)
    private String state;

    @Column(name = "nm_country", length = 20)
    private String country;

    @ManyToOne
    @JoinColumn(name = "person_id", nullable = false)
    private Person person;
    
}
