
package com.example.borrowing;

public class BorrowResponse {
    private String borrowId;
    private String status;
    private String message;

    public BorrowResponse() {}

    public BorrowResponse(String borrowId, String status, String message) {
        this.borrowId = borrowId;
        this.status = status;
        this.message = message;
    }

    public String getBorrowId() { return borrowId; }
    public void setBorrowId(String borrowId) { this.borrowId = borrowId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
