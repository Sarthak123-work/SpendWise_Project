package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Service.NotificationService;

@RestController
@RequestMapping("/NotificationService")
public class NotificationController {

    @Autowired
    private NotificationService ns;

    @PostMapping("/budget-limit")
    public ResponseEntity<String> triggerBudgetLimitNotification() {
        return ResponseEntity.ok(
                ns.sendBudgetLimitExceededNotification());
    }

    @PostMapping("/month-end")
    public ResponseEntity<String> triggerMonthEndNotification() {
        return ResponseEntity.ok(
                ns.sendMonthEndReminder());
    }

}
