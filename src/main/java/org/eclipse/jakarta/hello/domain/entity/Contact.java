package org.eclipse.jakarta.hello.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@Table(name = "contacts")
@ToString
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nm_contact", length = 45, nullable = false)
    private String name;

    @Column(name = "nr_telephone", length = 45)
    private String telephone;

    @Column(name = "nm_email", length = 45)
    private String email;

    @ManyToOne
    @JoinColumn(name = "person_id", nullable = false)
    private Person person;

}

