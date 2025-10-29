package com.example.vasp.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlockchainAddress {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String address;
  private String network;

  @ManyToOne
  @JoinColumn(name = "vasp_id")
  private Vasp vasp;
}
