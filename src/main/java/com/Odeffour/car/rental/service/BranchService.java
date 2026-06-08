package com.Odeffour.car.rental.service;

import com.Odeffour.car.rental.dto.BranchDTO;
import com.Odeffour.car.rental.entity.Branch;
import com.Odeffour.car.rental.repository.BranchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class BranchService {
    private final BranchRepository branchRepository;

public Branch createBranch(BranchDTO dto ){
    Branch branch = new Branch();
    branch.setName(dto.getName());
    branch.setLocation(dto.getLocation());
    branch.setPhone(dto.getPhone());
    branch.setEmail(dto.getEmail());
    branch.setManagerName(dto.getManagerName());
    return branchRepository.save(branch);
}
public List<Branch>  getAllBranches(){ return branchRepository.findAll();}

public Branch getBranchById(Long id) {
    return branchRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Branch not found"));
}

public Branch updateBranch(Long id, BranchDTO dto){
    Branch branch = getBranchById(id);
    branch.setName(dto.getName());
    branch.setLocation(dto.getLocation());
    branch.setPhone(dto.getPhone());
    branch.setEmail(dto.getEmail());
    branch.setManagerName(dto.getManagerName());
    return branchRepository.save(branch);
}
public void deleteBranch(Long id){ branchRepository.deleteById(id);}
}
