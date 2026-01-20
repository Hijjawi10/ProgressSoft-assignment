package com.bloomberg;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/fx")
@Slf4j
public class FxDealController {

    @Autowired
    private FxDealService service;

    @PostMapping("/import")
    public ResponseEntity<?> importDeal(@RequestBody FxDeal deal) {
        try {
            FxDeal saved = service.saveDeal(deal);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            log.error("Error importing deal", e);
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}