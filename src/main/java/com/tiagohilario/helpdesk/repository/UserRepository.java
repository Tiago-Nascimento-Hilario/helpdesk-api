package com.tiagohilario.helpdesk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tiagohilario.helpdesk.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

}
