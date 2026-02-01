package com.example.githubconnect.repository;

import com.example.githubconnect.entity.GitHubUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GitHubUserRepository extends JpaRepository<GitHubUser, Long> {

    // GitHub 사용자명으로 찾기
    Optional<GitHubUser> findByGithubUsername(String githubUsername);

    // GitHub 사용자명 존재 여부 확인
    boolean existsByGithubUsername(String githubUsername);
}