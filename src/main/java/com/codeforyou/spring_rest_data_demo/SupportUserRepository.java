package com.codeforyou.spring_rest_data_demo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

@RepositoryRestResource(path = "supportusers")
public interface SupportUserRepository extends JpaRepository<SupportUser, Long> {

    @RestResource(path = "by-username", rel = "by-username")
    List<SupportUser> findByName(@Param("username") String username);
}
