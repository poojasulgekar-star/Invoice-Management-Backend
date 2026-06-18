package com.itv.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.itv.entity.Group;
import com.itv.service.GroupService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/groups")
@CrossOrigin(origins = "http://localhost:5173")
public class GroupController {
	@Autowired
    private GroupService groupService;

    @PostMapping
    public Group addGroup( @Valid @RequestBody Group group) {
        return groupService.addGroup(group);
    }

    @GetMapping
    public List<Group> getAllGroups() {
        return groupService.getAllGroups();
    }

    @PutMapping("/{id}")
    public Group updateGroup(@PathVariable Integer id,
                             @RequestBody Group group) {

        return groupService.updateGroup(id, group);
    }

    @DeleteMapping("/{id}")
    public String deleteGroup(@PathVariable Integer id) {

        return groupService.deleteGroup(id);
    }
    
    @GetMapping("/count")
    public long countGroups() {
        return groupService.countGroups();
    }

}