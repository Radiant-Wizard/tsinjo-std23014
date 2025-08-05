package com.rw.tsinjo.model;

import jakarta.persistence.*;
import java.util.List;
import lombok.Data;

@Data
@Entity
@Table(name = "donor")
public class Donor {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String fullName;
  private String email;

  @OneToMany(mappedBy = "donor", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Donation> donations;
}
