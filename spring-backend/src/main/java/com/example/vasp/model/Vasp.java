package com.example.vasp.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vasp {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long vaspId;

  private String vaspName;

  @OneToMany(mappedBy = "vasp", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  private List<BlockchainAddress> blockchainAddresses;
}
