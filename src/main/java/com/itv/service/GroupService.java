package com.itv.service;

import java.util.List;

import com.itv.entity.Group;

public interface GroupService {

    Group addGroup(Group group);

    List<Group> getAllGroups();

    Group updateGroup(Integer id, Group group);

    String deleteGroup(Integer id);
    long countGroups();

}