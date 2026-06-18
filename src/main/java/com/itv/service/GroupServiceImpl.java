package com.itv.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itv.entity.Group;
import com.itv.repository.GroupRepository;

@Service
public class GroupServiceImpl implements GroupService {

	    @Autowired
	    private GroupRepository groupRepository;

	    @Override
	    public Group addGroup(Group group) {

	    	 Optional<Group> existing =
	    	            groupRepository.findByGroupNameIgnoreCase(group.getGroupName());

	    	    if (existing.isPresent()) {
	    	        throw new RuntimeException("Group Name already exists");
	    	    }

	    	    group.setIsActive(true);

	    	    return groupRepository.save(group);
	    	}

	    @Override
	    public List<Group> getAllGroups() {

	        return groupRepository.findByIsActiveTrue();
	    }

	    @Override
	    public Group updateGroup(Integer id, Group group) {

	        Group existingGroup = groupRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Group not found"));

	        Optional<Group> duplicate =
	                groupRepository.findByGroupNameIgnoreCase(group.getGroupName());

	        if (duplicate.isPresent()
	                && !duplicate.get().getGroupId().equals(id)) {
	            throw new RuntimeException("Group Name already exists");
	        }

	        existingGroup.setGroupName(group.getGroupName());
	        existingGroup.setIsActive(true);

	        return groupRepository.save(existingGroup);
	    }

	    @Override
	    public String deleteGroup(Integer id) {

	        Group group = groupRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Group not found"));

	        group.setIsActive(false);

	        groupRepository.save(group);

	        return "Group deleted successfully.";
	    }
	    @Override
	    public long countGroups() {
	        return groupRepository.findByIsActiveTrue().size();
	    }
}
