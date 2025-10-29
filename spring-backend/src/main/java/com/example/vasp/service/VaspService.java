package com.example.vasp.service;

import com.example.vasp.model.BlockchainAddress;
import com.example.vasp.model.Vasp;
import com.example.vasp.repository.BlockchainAddressRepository;
import com.example.vasp.repository.VaspRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class VaspService {

  @Autowired
  private VaspRepository vaspRepository;

  @Autowired
  private BlockchainAddressRepository addressRepository;

  // --- Read all Vasps ---
  public List<Vasp> getAllVasps() {
    return vaspRepository.findAll();
  }

  // --- Search by VASP name ---
  public List<Vasp> searchByName(String name) {
    return vaspRepository.findByVaspNameContainingIgnoreCase(name);
  }

  // --- Search by Blockchain Address ---
  public List<Vasp> searchByAddress(String address) {
    List<BlockchainAddress> addresses = addressRepository.findByAddressContainingIgnoreCase(address);
    Set<Vasp> vasps = new HashSet<>();
    for (BlockchainAddress a : addresses) {
      vasps.add(a.getVasp());
    }
    return new ArrayList<>(vasps);
  }

  // --- Add new VASP ---
  public Vasp addVasp(Vasp vasp) {
    return vaspRepository.save(vasp);
  }

  // --- Add new Blockchain Address for specific VASP ---
  public BlockchainAddress addAddress(Long vaspId, BlockchainAddress address) {
    Vasp vasp = vaspRepository.findById(vaspId)
        .orElseThrow(() -> new RuntimeException("VASP not found with id: " + vaspId));
    address.setVasp(vasp);
    return addressRepository.save(address);
  }
}
