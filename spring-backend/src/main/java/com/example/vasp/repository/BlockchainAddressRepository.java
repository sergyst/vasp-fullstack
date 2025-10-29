// BlockchainAddressRepository.java
package com.example.vasp.repository;

import com.example.vasp.model.BlockchainAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BlockchainAddressRepository extends JpaRepository<BlockchainAddress, Long> {
  List<BlockchainAddress> findByAddressContainingIgnoreCase(String address);
}
