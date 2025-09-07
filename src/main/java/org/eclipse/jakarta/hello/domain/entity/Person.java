package org.eclipse.jakarta.hello.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "persons")
@ToString
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nm_person", length = 200, nullable = false)
    private String nome;

    @Column(name = "tp_person", length = 2, nullable = false)
    private String tipo;

	@Column(name = "nm_email", length = 200)
    private String email;

    @Column(name = "nr_telephone", length = 200)
    private String telefone;
    
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, mappedBy = "person", orphanRemoval = true)
    private List<Document> documentos;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, mappedBy = "person", orphanRemoval = true)
    private List<Address> enderecos;

	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, mappedBy = "person", orphanRemoval = true)
    private List<Contact> contatos;
    
}
