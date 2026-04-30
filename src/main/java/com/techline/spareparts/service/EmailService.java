package com.techline.spareparts.service;

import com.techline.spareparts.entity.Sale;
import com.techline.spareparts.entity.SaleItem;
import com.techline.spareparts.entity.ServiceTicket;
import com.techline.spareparts.entity.WarrantyClaim;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;

    // ─── Order Confirmation ───────────────────────────────────────────────────

    public void sendOrderConfirmation(Sale sale) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(sale.getCustomer().getEmail());
            helper.setSubject("TechLine Computers - Order Confirmed #TL-" + sale.getId());

            StringBuilder htmlMsg = new StringBuilder();
            htmlMsg.append("<!DOCTYPE html><html><head><style>")
                   .append("@media only screen and (max-width: 600px) { .content { width: 100% !important; border-radius: 0 !important; } }")
                   .append("</style></head><body style=\"margin: 0; padding: 0; background-color: #f4f7f6; font-family: 'Segoe UI', Helvetica, Arial, sans-serif;\">")
                   .append("<table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" width=\"100%\"><tr><td align=\"center\" style=\"padding: 40px 0;\">")
                   .append("<table class=\"content\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\" width=\"600\" style=\"background-color: #ffffff; border-radius: 10px; overflow: hidden; box-shadow: 0 4px 10px rgba(0,0,0,0.05);\">")
                   .append("<tr><td align=\"center\" style=\"background: linear-gradient(135deg, #1e3c72 0%, #2a5298 100%); padding: 40px 20px;\">")
                   .append("<h1 style=\"color: #ffffff; margin: 0; font-size: 28px;\">Order Confirmed!</h1></td></tr>")
                   .append("<tr><td style=\"padding: 40px 30px;\">")
                   .append("<p style=\"font-size: 16px; color: #333333; margin-top: 0;\">Hi ").append(sale.getCustomer().getName()).append(",</p>")
                   .append("<p style=\"font-size: 16px; color: #555555; line-height: 1.5;\">We've received your payment for order <strong>#TL-").append(sale.getId()).append("</strong>. Our team is already boxing up your tech!</p>")
                   .append("<table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" width=\"100%\" style=\"margin: 30px 0; border-top: 1px solid #eeeeee;\">");

            for (SaleItem item : sale.getItems()) {
                htmlMsg.append("<tr>")
                       .append("<td style=\"padding: 15px 0; font-size: 16px; color: #333333;\">").append(item.getProduct().getName()).append("</td>")
                       .append("<td align=\"right\" style=\"padding: 15px 0; font-size: 16px; font-weight: bold; color: #333333;\">").append(item.getTotalPrice()).append(" LKR</td>")
                       .append("</tr>");
            }

            BigDecimal shipping = new BigDecimal("400.00");
            BigDecimal totalPaid = sale.getTotalAmount().add(shipping);

            htmlMsg.append("<tr>")
                   .append("<td style=\"padding: 5px 0; font-size: 14px; color: #777777;\">Shipping</td>")
                   .append("<td align=\"right\" style=\"padding: 5px 0; font-size: 14px; color: #777777;\">").append(shipping).append(" LKR</td>")
                   .append("</tr><tr>")
                   .append("<td style=\"padding: 15px 0; font-size: 18px; font-weight: bold; color: #1e3c72; border-top: 1px solid #eeeeee;\">Total Paid</td>")
                   .append("<td align=\"right\" style=\"padding: 15px 0; font-size: 18px; font-weight: bold; color: #1e3c72; border-top: 1px solid #eeeeee;\">").append(totalPaid).append(" LKR</td>")
                   .append("</tr></table>")
                   .append("<p style=\"font-size: 14px; color: #777777;\">Items will be delivered to:<br>").append(sale.getCustomer().getAddress()).append("</p>")
                   .append("</td></tr><tr><td align=\"center\" style=\"padding: 30px; background-color: #f9f9f9; border-top: 1px solid #eeeeee;\">")
                   .append("<p style=\"font-size: 12px; color: #999999; margin: 0;\">&copy; ").append(java.time.Year.now().getValue()).append(" TechLine Computers. All rights reserved.</p>")
                   .append("</td></tr></table></td></tr></table></body></html>");

            helper.setText(htmlMsg.toString(), true);
            mailSender.send(message);
            log.info("Order confirmation email sent successfully to {}", sale.getCustomer().getEmail());

        } catch (Exception e) {
            log.error("Failed to send order confirmation email to {}", sale.getCustomer().getEmail(), e);
        }
    }

    // ─── Warranty Claim — APPROVED ────────────────────────────────────────────

    public void sendClaimApproved(WarrantyClaim claim) {
        String recipientEmail = resolveClaimEmail(claim);
        String recipientName  = resolveClaimName(claim);
        if (recipientEmail == null || recipientEmail.isBlank()) {
            log.warn("Cannot send approval email for claim #{}: no customer email available.", claim.getId());
            return;
        }
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setTo(recipientEmail);
            helper.setSubject("TechLine Computers \u2014 Warranty Claim #" + claim.getId() + " Approved \u2705");

            String finishDateStr = claim.getEstimatedFinishDate() != null
                    ? claim.getEstimatedFinishDate().toString()
                    : "To be confirmed";

            String html = "<!DOCTYPE html><html><body style=\"margin:0;padding:0;background:#f4f7f6;font-family:'Segoe UI',sans-serif;\">"
                + "<table width=\"100%\" cellpadding=\"0\" cellspacing=\"0\"><tr><td align=\"center\" style=\"padding:40px 0;\">"
                + "<table width=\"600\" style=\"background:#fff;border-radius:10px;overflow:hidden;box-shadow:0 4px 10px rgba(0,0,0,0.05);\">"
                + "<tr><td style=\"background:linear-gradient(135deg,#10b981 0%,#059669 100%);padding:40px 20px;text-align:center;\">"
                + "<h1 style=\"color:#fff;margin:0;font-size:26px;\">\u2705 Warranty Claim Approved</h1></td></tr>"
                + "<tr><td style=\"padding:40px 30px;\">"
                + "<p style=\"font-size:16px;color:#333;\">Hi " + recipientName + ",</p>"
                + "<p style=\"font-size:15px;color:#555;line-height:1.6;\">Great news! Your warranty claim <strong>#" + claim.getId() + "</strong> "
                + "has been <strong style=\"color:#10b981;\">approved</strong> by our Customer Service team.</p>"
                + "<table width=\"100%\" style=\"background:#f0fdf4;border-radius:8px;padding:20px;margin:20px 0;border:1px solid #bbf7d0;\">"
                + "<tr><td style=\"font-size:14px;color:#065f46;\"><strong>Product:</strong> " + (claim.getProductCode() != null ? claim.getProductCode() : "\u2014") + "</td></tr>"
                + "<tr><td style=\"font-size:14px;color:#065f46;padding-top:8px;\"><strong>Estimated Completion:</strong> " + finishDateStr + "</td></tr>"
                + "</table>"
                + "<p style=\"font-size:14px;color:#555;\">Our team will contact you shortly to arrange the next steps. "
                + "If you have any questions, please don't hesitate to reach out.</p>"
                + "<p style=\"font-size:14px;color:#777;\">Thank you for choosing TechLine Computers.</p>"
                + "</td></tr><tr><td style=\"background:#f9f9f9;padding:20px;text-align:center;border-top:1px solid #eee;\">"
                + "<p style=\"font-size:12px;color:#999;margin:0;\">&copy; " + java.time.Year.now().getValue() + " TechLine Computers. All rights reserved.</p>"
                + "</td></tr></table></td></tr></table></body></html>";

            helper.setText(html, true);
            mailSender.send(message);
            log.info("Claim approval email sent to {} for claim #{}", recipientEmail, claim.getId());
        } catch (Exception e) {
            log.error("Failed to send claim approval email for claim #{}", claim.getId(), e);
        }
    }

    // ─── Warranty Claim — REJECTED ────────────────────────────────────────────

    public void sendClaimRejected(WarrantyClaim claim) {
        String recipientEmail = resolveClaimEmail(claim);
        String recipientName  = resolveClaimName(claim);
        if (recipientEmail == null || recipientEmail.isBlank()) {
            log.warn("Cannot send rejection email for claim #{}: no customer email available.", claim.getId());
            return;
        }
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setTo(recipientEmail);
            helper.setSubject("TechLine Computers \u2014 Warranty Claim #" + claim.getId() + " Update");

            String reason = (claim.getRejectionReason() != null && !claim.getRejectionReason().isBlank())
                    ? claim.getRejectionReason()
                    : "The claim did not meet our warranty policy criteria.";

            String html = "<!DOCTYPE html><html><body style=\"margin:0;padding:0;background:#f4f7f6;font-family:'Segoe UI',sans-serif;\">"
                + "<table width=\"100%\" cellpadding=\"0\" cellspacing=\"0\"><tr><td align=\"center\" style=\"padding:40px 0;\">"
                + "<table width=\"600\" style=\"background:#fff;border-radius:10px;overflow:hidden;box-shadow:0 4px 10px rgba(0,0,0,0.05);\">"
                + "<tr><td style=\"background:linear-gradient(135deg,#ef4444 0%,#b91c1c 100%);padding:40px 20px;text-align:center;\">"
                + "<h1 style=\"color:#fff;margin:0;font-size:26px;\">Warranty Claim Update</h1></td></tr>"
                + "<tr><td style=\"padding:40px 30px;\">"
                + "<p style=\"font-size:16px;color:#333;\">Hi " + recipientName + ",</p>"
                + "<p style=\"font-size:15px;color:#555;line-height:1.6;\">After careful review, we regret to inform you that your warranty claim "
                + "<strong>#" + claim.getId() + "</strong> has been <strong style=\"color:#ef4444;\">declined</strong>.</p>"
                + "<table width=\"100%\" style=\"background:#fff5f5;border-radius:8px;padding:20px;margin:20px 0;border:1px solid #fecaca;\">"
                + "<tr><td style=\"font-size:14px;color:#7f1d1d;\"><strong>Product:</strong> " + (claim.getProductCode() != null ? claim.getProductCode() : "\u2014") + "</td></tr>"
                + "<tr><td style=\"font-size:14px;color:#7f1d1d;padding-top:8px;\"><strong>Reason:</strong> " + reason + "</td></tr>"
                + "</table>"
                + "<p style=\"font-size:14px;color:#555;\">If you believe this decision is incorrect, please contact our Customer Service team.</p>"
                + "<p style=\"font-size:14px;color:#777;\">We appreciate your understanding.</p>"
                + "</td></tr><tr><td style=\"background:#f9f9f9;padding:20px;text-align:center;border-top:1px solid #eee;\">"
                + "<p style=\"font-size:12px;color:#999;margin:0;\">&copy; " + java.time.Year.now().getValue() + " TechLine Computers. All rights reserved.</p>"
                + "</td></tr></table></td></tr></table></body></html>";

            helper.setText(html, true);
            mailSender.send(message);
            log.info("Claim rejection email sent to {} for claim #{}", recipientEmail, claim.getId());
        } catch (Exception e) {
            log.error("Failed to send claim rejection email for claim #{}", claim.getId(), e);
        }
    }

    // ─── Service Ticket — Status Update ──────────────────────────────────────

    public void sendTicketStatusUpdated(ServiceTicket ticket) {
        if (ticket.getCustomer() == null || ticket.getCustomer().getEmail() == null
                || ticket.getCustomer().getEmail().isBlank()) {
            log.warn("Cannot send ticket status email for ticket #{}: no customer email.", ticket.getId());
            return;
        }
        String recipientEmail = ticket.getCustomer().getEmail();
        String recipientName  = ticket.getCustomer().getName();
        boolean completed = ticket.getStatus() == ServiceTicket.ServiceTicketStatus.COMPLETED;
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setTo(recipientEmail);
            helper.setSubject("TechLine Computers \u2014 Service Ticket #" + ticket.getId() + " "
                    + (completed ? "Completed \u2705" : "Status Update"));

            String headerColor = completed
                    ? "linear-gradient(135deg,#10b981 0%,#059669 100%)"
                    : "linear-gradient(135deg,#f59e0b 0%,#d97706 100%)";
            String statusLabel = ticket.getStatus().toString().replace("_", " ");

            String html = "<!DOCTYPE html><html><body style=\"margin:0;padding:0;background:#f4f7f6;font-family:'Segoe UI',sans-serif;\">"
                + "<table width=\"100%\" cellpadding=\"0\" cellspacing=\"0\"><tr><td align=\"center\" style=\"padding:40px 0;\">"
                + "<table width=\"600\" style=\"background:#fff;border-radius:10px;overflow:hidden;\">"
                + "<tr><td style=\"background:" + headerColor + ";padding:36px 20px;text-align:center;\">"
                + "<h1 style=\"color:#fff;margin:0;font-size:24px;\">Service Ticket Update</h1></td></tr>"
                + "<tr><td style=\"padding:36px 30px;\">"
                + "<p style=\"font-size:16px;color:#333;\">Hi " + recipientName + ",</p>"
                + "<p style=\"font-size:15px;color:#555;line-height:1.6;\">Your service ticket <strong>#" + ticket.getId()
                + "</strong> status has been updated to <strong>" + statusLabel + "</strong>.</p>"
                + (ticket.getDescription() != null ? "<p style=\"font-size:14px;color:#777;\"><em>" + ticket.getDescription() + "</em></p>" : "")
                + "<p style=\"font-size:14px;color:#555;\">If you have any questions please contact our support team.</p>"
                + "</td></tr><tr><td style=\"background:#f9f9f9;padding:16px;text-align:center;border-top:1px solid #eee;\">"
                + "<p style=\"font-size:12px;color:#999;margin:0;\">&copy; " + java.time.Year.now().getValue() + " TechLine Computers.</p>"
                + "</td></tr></table></td></tr></table></body></html>";

            helper.setText(html, true);
            mailSender.send(message);
            log.info("Ticket status email sent to {} for ticket #{}", recipientEmail, ticket.getId());
        } catch (Exception e) {
            log.error("Failed to send ticket status email for ticket #{}", ticket.getId(), e);
        }
    }

    // ─── Helpers ──────────────────────────────────────────────────────────────

    private String resolveClaimEmail(WarrantyClaim claim) {
        if (claim.getCustomerEmail() != null && !claim.getCustomerEmail().isBlank())
            return claim.getCustomerEmail();
        if (claim.getServiceTicket() != null && claim.getServiceTicket().getCustomer() != null)
            return claim.getServiceTicket().getCustomer().getEmail();
        return null;
    }

    private String resolveClaimName(WarrantyClaim claim) {
        if (claim.getCustomerName() != null && !claim.getCustomerName().isBlank())
            return claim.getCustomerName();
        if (claim.getServiceTicket() != null && claim.getServiceTicket().getCustomer() != null)
            return claim.getServiceTicket().getCustomer().getName();
        return "Valued Customer";
    }
}
