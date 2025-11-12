package com.sarath.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
public class Actor {

@Id
@GeneratedValue(strategy = GenerationType.AUTO)
private int actorId;

@Column(name = "first_name")
private String firstName;

@Column(name = "last_name")
private String lastName;

private Date lastUpdate;

@ManyToMany(mappedBy = "actors")
private List<Film> films;
}
