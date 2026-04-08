package org.bhupendra.year26.carrental.repo;

import org.bhupendra.year26.carrental.model.Branch;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class BranchRepo {
    private Map<String, Branch> branches = new HashMap<>();

    public void registerBranch(Branch branch) {
        branches.put(branch.getId(), branch);
    }

    public Optional<Branch> findById(String branchId) {
        return Optional.ofNullable(branches.get(branchId));
    }
}
