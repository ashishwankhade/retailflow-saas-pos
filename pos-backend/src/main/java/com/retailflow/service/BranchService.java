package com.retailflow.service;


import com.retailflow.exception.ResourceNotFoundException;
import com.retailflow.exception.UserException;
import com.retailflow.modal.User;
import com.retailflow.payload.dto.BranchDTO;
import com.retailflow.payload.dto.UserDTO;

import java.util.List;

public interface BranchService {
    BranchDTO createBranch(BranchDTO branchDto, User user);
    BranchDTO getBranchById(Long id);
    List<BranchDTO> getAllBranchesByStoreId(Long storeId) throws UserException;
    BranchDTO updateBranch(Long id, BranchDTO branchDto, User user) throws Exception;

    void deleteBranch(Long id);
}

