package org.eclipse.jakarta.hello.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@Table(name = "documents")
@ToString
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nr_document", length = 45, nullable = false)
    private String number;

    @Column(name = "tp_document", length = 45, nullable = false)
    private String type;

    @ManyToOne
    @JoinColumn(name = "person_id", nullable = false)
    private Person person;
    
}
