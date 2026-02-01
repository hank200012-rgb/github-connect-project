package com.example.githubconnect.controller;

import com.example.githubconnect.entity.GitHubUser;
import com.example.githubconnect.service.GitHubService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/github")
public class GitHubController {

    @Autowired
    private GitHubService gitHubService;

    // 메인 페이지 - 사용자 목록 보기
    @GetMapping("/list")
    public String listUsers(Model model) {
        List<GitHubUser> users = gitHubService.getAllUsers();
        model.addAttribute("users", users);
        return "github/list";
    }

    // 새 사용자 추가 폼
    @GetMapping("/add")
    public String addUserForm() {
        return "github/add";
    }

    // GitHub 사용자 검색 및 저장
    @PostMapping("/save")
    public String saveUser(@RequestParam String username) {
        try {
            gitHubService.saveGitHubUser(username);
            return "redirect:/github/list";
        } catch (Exception e) {
            return "redirect:/github/add?error=true";
        }
    }

    // 사용자 상세 정보
    @GetMapping("/detail/{id}")
    public String userDetail(@PathVariable Long id, Model model) {
        GitHubUser user = gitHubService.getUserById(id);
        model.addAttribute("user", user);
        return "github/detail";
    }

    // 사용자 삭제
    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        gitHubService.deleteUser(id);
        return "redirect:/github/list";
    }

    // 사용자 수정 폼
    @GetMapping("/edit/{id}")
    public String editUserForm(@PathVariable Long id, Model model) {
        GitHubUser user = gitHubService.getUserById(id);
        model.addAttribute("user", user);
        return "github/edit";
    }

    // 사용자 정보 업데이트
    @PostMapping("/update/{id}")
    public String updateUser(@PathVariable Long id, @RequestParam String username) {
        gitHubService.updateUser(id, username);
        return "redirect:/github/list";
    }
}
