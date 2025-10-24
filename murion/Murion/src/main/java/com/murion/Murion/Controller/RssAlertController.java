package com.murion.Murion.Controller;

import com.murion.Murion.Entity.RssAlert;
import com.murion.Murion.Service.RssAlertService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/rss")
@RequiredArgsConstructor
public class RssAlertController {

    private final RssAlertService rssAlertService;
    @GetMapping("/fetch")
    public ResponseEntity<List<RssAlert>> fetchRssAlerts() {
        List<RssAlert> savedAlerts = rssAlertService.fetchAndSaveAlerts();
        return ResponseEntity.ok(savedAlerts);
    }
}
