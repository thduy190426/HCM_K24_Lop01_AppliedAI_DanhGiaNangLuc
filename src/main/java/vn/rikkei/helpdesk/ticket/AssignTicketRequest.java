package vn.rikkei.helpdesk.ticket;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AssignTicketRequest(
        @NotBlank(message = "assignee không được để trống")
        @Email(message = "assignee phải là email hợp lệ")
        String assignee) {

    public AssignTicketRequest {
        assignee = assignee == null ? null : assignee.trim();
    }
}
