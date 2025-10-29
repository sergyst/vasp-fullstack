// VaspRepository.java
package com.example.vasp.repository;

import com.example.vasp.model.Vasp;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VaspRepository extends JpaRepository<Vasp, Long> {
  List<Vasp> findByVaspNameContainingIgnoreCase(String name);
}
