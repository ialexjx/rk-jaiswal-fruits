package com.rkjaiswal.fruits.controller;

import com.rkjaiswal.fruits.service.FruitDataService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@Controller
public class FruitShopController {

    private final FruitDataService fruitDataService;
    private final AtomicInteger gyanIndex = new AtomicInteger(0);

    public FruitShopController(FruitDataService fruitDataService) {
        this.fruitDataService = fruitDataService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("shop", fruitDataService.getShopInfo());
        model.addAttribute("fruits", fruitDataService.getFruits());
        model.addAttribute("seasons", fruitDataService.getSeasonGuides());
        model.addAttribute("deliveryAreas", fruitDataService.getDeliveryAreas());
        model.addAttribute("guarantees", fruitDataService.getGuaranteePillars());
        model.addAttribute("comparisons", fruitDataService.getSavageComparisons());
        model.addAttribute("gyanList", fruitDataService.getFalGyanQuotes());
        model.addAttribute("activePage", "home");
        return "index";
    }

    @GetMapping("/owners")
    public String owners(Model model) {
        model.addAttribute("shop", fruitDataService.getShopInfo());
        model.addAttribute("owners", fruitDataService.getOwners());
        model.addAttribute("deliveryAreas", fruitDataService.getDeliveryAreas());
        model.addAttribute("guarantees", fruitDataService.getGuaranteePillars());
        model.addAttribute("activePage", "owners");
        return "owners";
    }

    @GetMapping("/api/gyan")
    @ResponseBody
    public ResponseEntity<Map<String, String>> getNextGyan() {
        List<String> quotes = fruitDataService.getFalGyanQuotes();
        int idx = Math.abs(gyanIndex.getAndIncrement() % quotes.size());
        return ResponseEntity.ok(Map.of(
                "quote", quotes.get(idx),
                "index", String.valueOf(idx + 1),
                "total", String.valueOf(quotes.size()),
                "timestamp", LocalDateTime.now().toString()
        ));
    }

    @GetMapping("/api/fruits")
    @ResponseBody
    public ResponseEntity<?> getAllFruits() {
        return ResponseEntity.ok(fruitDataService.getFruits());
    }

    @GetMapping("/api/health")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> health() {
        return ResponseEntity.ok(Map.of(
                "status", "FRESH_AND_OPEN",
                "shop", "RK Fruit and Company & Jaiswal Fruit and Company",
                "city", "Deoria, Uttar Pradesh - 274001",
                "since", 2019,
                "javaVersion", System.getProperty("java.version")
        ));
    }
}
