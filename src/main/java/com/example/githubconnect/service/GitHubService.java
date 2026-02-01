package com.example.githubconnect.service;

import com.example.githubconnect.dto.GitHubUserDTO;
import com.example.githubconnect.entity.GitHubUser;
import com.example.githubconnect.repository.GitHubUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class GitHubService {

    @Autowired
    private GitHubUserRepository repository;

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String GITHUB_API_URL = "https://api.github.com/users/";

    // GitHub API에서 사용자 정보 가져오기
    public GitHubUserDTO fetchGitHubUser(String username) {
        String url = GITHUB_API_URL + username;
        return restTemplate.getForObject(url, GitHubUserDTO.class);
    }

    // GitHub 사용자 정보 저장
    public GitHubUser saveGitHubUser(String username) {
        // 1. GitHub API에서 정보 가져오기
        GitHubUserDTO dto = fetchGitHubUser(username);

        // 2. DTO를 Entity로 변환
        GitHubUser user = new GitHubUser();
        user.setGithubUsername(dto.getGithubUsername());
        user.setName(dto.getName());
        user.setAvatarUrl(dto.getAvatarUrl());
        user.setBio(dto.getBio());
        user.setPublicRepos(dto.getPublicRepos());
        user.setFollowers(dto.getFollowers());
        user.setFollowing(dto.getFollowing());

        // 3. 데이터베이스에 저장
        return repository.save(user);
    }

    // 전체 사용자 목록 조회
    public List<GitHubUser> getAllUsers() {
        return repository.findAll();
    }

    // ID로 사용자 찾기
    public GitHubUser getUserById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // 사용자 삭제
    public void deleteUser(Long id) {
        repository.deleteById(id);
    }

    // 사용자 정보 수정
    public GitHubUser updateUser(Long id, String username) {
        GitHubUser existingUser = repository.findById(id).orElse(null);
        if (existingUser != null) {
            // GitHub API에서 최신 정보 가져오기
            GitHubUserDTO dto = fetchGitHubUser(username);

            // 정보 업데이트
            existingUser.setGithubUsername(dto.getGithubUsername());
            existingUser.setName(dto.getName());
            existingUser.setAvatarUrl(dto.getAvatarUrl());
            existingUser.setBio(dto.getBio());
            existingUser.setPublicRepos(dto.getPublicRepos());
            existingUser.setFollowers(dto.getFollowers());
            existingUser.setFollowing(dto.getFollowing());

            return repository.save(existingUser);
        }
        return null;
    }
}