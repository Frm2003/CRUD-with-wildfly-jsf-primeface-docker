package org.eclipse.jakarta.hello.web.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.eclipse.jakarta.hello.application.services.IPersonService;
import org.eclipse.jakarta.hello.domain.entity.Address;
import org.eclipse.jakarta.hello.domain.entity.Contact;
import org.eclipse.jakarta.hello.domain.entity.Document;
import org.eclipse.jakarta.hello.domain.entity.Person;
import org.primefaces.PrimeFaces;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;

import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;

@Named("personBean")
@ViewScoped
public class PersonBean implements Serializable {
    private static final long serialVersionUID = 1L;

    @Inject
    private transient IPersonService service;

    @Getter
    private LazyDataModel<Person> persons;

    @Getter
    @Setter
    private Person person;

    @Getter
    @Setter
    private Integer id;

    @Getter
    @Setter
    private String nomeFiltro;

    @PostConstruct
    public void init() {
        if (this.person == null || this.person.getId() == null) {
            String idParam = FacesContext.getCurrentInstance()
                    .getExternalContext()
                    .getRequestParameterMap()
                    .get("id");

            if (idParam != null) {
                Integer id = Integer.valueOf(idParam);
                this.person = service.findById(id);
            } else {
                this.person = new Person();
                this.person.setDocumentos(new ArrayList<>());
                this.person.setEnderecos(new ArrayList<>());
                this.person.setContatos(new ArrayList<>());
            }
        }
        
        this.persons = new LazyDataModel<Person>() {
            private static final long serialVersionUID = 1L;

            @Override
            public List<Person> load(int first, int pageSize,
                                     Map<String, SortMeta> sortBy,
                                     Map<String, FilterMeta> filterBy) {
                setRowCount((int) service.countFilteredByNome(nomeFiltro));
                return service.findPaginatedFilteredByNome(first, pageSize, nomeFiltro);
            }

            @Override
            public String getRowKey(Person person) {
                return person.getId().toString();
            }

            @Override
            public Person getRowData(String rowKey) {
                Integer id = Integer.valueOf(rowKey);
                return service.findById(id);
            }

            @Override
            public int count(Map<String, FilterMeta> filterBy) {
                return (int) service.countFilteredByNome(nomeFiltro);
            }
        };
    }

    public LazyDataModel<Person> findAll() {
        return this.persons;
    }

    public String save() {
        if (this.person.getId() == null) {
            this.service.create(this.person);
        } else {
            this.service.update(this.person);
        }
        return "index.xhtml?faces-redirect=true";
    }
    
    public void delete(Integer id) {
    	Person entity = this.service.findById(id);
        this.service.delete(entity);
        this.persons = null;
        this.person = null;
        
        this.init();
        
        PrimeFaces.current().ajax().update("form:personTable");
        PrimeFaces.current().executeScript("PF('confirmDialog').hide();");
    }

    public void addEmptyDocument() {
        Document doc = new Document();
        doc.setPerson(person);
        this.person.getDocumentos().add(doc);
    }

    public void removeDocument(Document doc) {
        this.person.getDocumentos().remove(doc);
    }

    public void addEmptyContact() {
        Contact contact = new Contact();
        contact.setPerson(person);
        this.person.getContatos().add(contact);
    }

    public void removeContact(Contact contact) {
        this.person.getContatos().remove(contact);
    }

    public void addEmptyAddress() {
        Address address = new Address();
        address.setPerson(person);
        person.getEnderecos().add(address);
    }

    public void removeAddress(Address address) {
        person.getEnderecos().remove(address);
    }
    
    public void prepareDelete(Integer id) {
        this.id = id;
    }
}
