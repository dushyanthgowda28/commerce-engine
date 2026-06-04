package com.commercehub.platform.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/commerce-engine")
public class HeartbeatController {

    @GetMapping(value = "/heartbeat")
    public ResponseEntity<String> heartbeat() {
        return ResponseEntity.ok("Successful");
    }
}

