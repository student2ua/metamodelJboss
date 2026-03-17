package edu.tor.jboss.model;

import javax.persistence.Entity;
import javax.persistence.Id;

/**
 * User: tor
 * Date: 17.03.2026
 * Time: 18:43
 */
@Entity
public class Category {
    @Id
    private Long id;
    private String name;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
