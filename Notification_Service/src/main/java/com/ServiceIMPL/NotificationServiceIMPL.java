package com.ServiceIMPL;

import java.time.LocalDate;
import java.util.List;

import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.Entity.Budget;
import com.Repo.BudgetRepo;
import com.Service.NotificationService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class NotificationServiceIMPL implements NotificationService {

    @Autowired
    private BudgetRepo budgetRepo;

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public String sendBudgetLimitExceededNotification() {

        List<Budget> exceededBudgets = budgetRepo.findExceededBudgets();

        if (exceededBudgets.isEmpty()) {
            return "No budgets have exceeded the limit";
        }

        int mailCount = 0;

        for (Budget budget : exceededBudgets) {
            sendExceedLimitMail(budget);
            mailCount++;
        }

        return mailCount + " budget limit exceeded notification(s) sent";
    }

    @Override
    public String sendMonthEndReminder() {

        LocalDate tomorrow = LocalDate.now().plusDays(1);
        List<Budget> endingBudgets = budgetRepo.findBudgetsEndingOn(tomorrow);

        if (endingBudgets.isEmpty()) {
            return "No budgets ending tomorrow";
        }

        int mailCount = 0;

        for (Budget budget : endingBudgets) {
            sendMonthEndMail(budget);
            mailCount++;
        }

        return mailCount + " month-end reminder(s) sent";
    }

    // ===== MAIL METHODS =====

    private void sendExceedLimitMail(Budget budget) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(budget.getUser().getEmail());
            helper.setSubject("⚠ Budget Limit Exceeded");

            helper.setText(
                    "<h3>Budget Alert</h3>" +
                    "<p>Category: " + budget.getCategoryType() + "</p>" +
                    "<p>Limit: ₹" + budget.getLimitAmount() + "</p>" +
                    "<p>Spent: ₹" + budget.getCurrentSpent() + "</p>",
                    true
            );

            mailSender.send(message);
            log.info("Exceed limit mail sent to {}", budget.getUser().getEmail());

        } catch (Exception e) {
            log.error("Mail sending failed", e);
        }
    }

    private void sendMonthEndMail(Budget budget) {
        try {
            double remaining = budget.getLimitAmount() - budget.getCurrentSpent();

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(budget.getUser().getEmail());
            helper.setSubject("⏰ Budget Ending Tomorrow");

            helper.setText(
                    "<h3>Reminder</h3>" +
                    "<p>Your budget ends on " + budget.getEndDate() + "</p>" +
                    "<p>Remaining Amount: ₹" + remaining + "</p>",
                    true
            );

            mailSender.send(message);
            log.info("Month end reminder sent to {}", budget.getUser().getEmail());

        } catch (Exception e) {
            log.error("Mail sending failed", e);
        }
    }
}
