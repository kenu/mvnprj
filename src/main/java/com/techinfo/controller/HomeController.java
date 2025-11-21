package com.techinfo.controller;

import com.techinfo.model.TechTopic;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        List<TechTopic> topics = new ArrayList<>();
        topics.add(new TechTopic("maven", "Maven", "빌드 자동화 및 프로젝트 관리 도구", "📦"));
        topics.add(new TechTopic("network-separation", "망분리", "내부망과 외부망 분리를 통한 보안 강화", "🔒"));
        // 나중에 추가할 주제들
        // topics.add(new TechTopic("gradle", "Gradle", "유연한 빌드 자동화 시스템", "🔧"));
        // topics.add(new TechTopic("spring", "Spring", "Java 엔터프라이즈 애플리케이션 프레임워크", "🌱"));
        
        model.addAttribute("topics", topics);
        return "home";
    }
}
