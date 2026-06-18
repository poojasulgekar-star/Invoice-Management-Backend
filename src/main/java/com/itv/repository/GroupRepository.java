package com.itv.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.itv.entity.Group;

public interface GroupRepository extends JpaRepository<Group, Integer> {

    Optional<Group> findByGroupNameIgnoreCase(String groupName);

    List<Group> findByIsActiveTrue();

}