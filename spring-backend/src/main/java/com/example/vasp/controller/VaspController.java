package com.example.vasp.controller;

import com.example.vasp.model.BlockchainAddress;
import com.example.vasp.model.Vasp;
import com.example.vasp.service.VaspService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vasps")
@CrossOrigin(origins = "*")
public class VaspController {

  @Autowired
  private VaspService vaspService;

  @GetMapping
  public List<Vasp> getAllVasps() {
    return vaspService.getAllVasps();
  }

  @GetMapping("/searchByName")
  public List<Vasp> searchByName(@RequestParam String name) {
    return vaspService.searchByName(name);
  }

  @GetMapping("/searchByAddress")
  public List<Vasp> searchByAddress(@RequestParam String address) {
    return vaspService.searchByAddress(address);
  }

  @PostMapping
  public Vasp addVasp(@RequestBody Vasp vasp) {
    return vaspService.addVasp(vasp);
  }

  @PostMapping("/{vaspId}/address")
  public BlockchainAddress addAddress(@PathVariable Long vaspId, @RequestBody BlockchainAddress address) {
    return vaspService.addAddress(vaspId, address);
  }
}
