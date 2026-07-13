package com.teamsync.repository;

import com.teamsync.entity.User;
import com.teamsync.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);

    List<User> findByTeamId(Long teamId);

    int countByRole(Role role);
}
