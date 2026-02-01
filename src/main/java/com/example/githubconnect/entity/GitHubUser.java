package com.example.githubconnect.entity;

import jakarta.persistence.*;
        import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "github_users")
@Getter
@Setter
@NoArgsConstructor
public class GitHubUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String githubUsername;  // GitHub 아이디

    @Column(nullable = true)
    private String name;  // 이름

    @Column
    private String avatarUrl;  // 프로필 사진 URL

    @Column
    private String bio;  // 자기소개

    @Column
    private Integer publicRepos;  // 공개 저장소 개수

    @Column
    private Integer followers;  // 팔로워 수

    @Column
    private Integer following;  // 팔로잉 수

    @Column
    private LocalDateTime createdAt;  // 저장된 시간

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}