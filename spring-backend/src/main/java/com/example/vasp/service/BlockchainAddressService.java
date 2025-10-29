package com.example.vasp.service;

import com.example.vasp.model.BlockchainAddress;
import com.example.vasp.repository.BlockchainAddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlockchainAddressService {

  @Autowired
  private BlockchainAddressRepository addressRepository;

  public List<BlockchainAddress> getAll() {
    return addressRepository.findAll();
  }

  public BlockchainAddress save(BlockchainAddress address) {
    return addressRepository.save(address);
  }
}
