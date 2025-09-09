
package com.example.borrowing;

import jakarta.validation.constraints.NotBlank;

public class BorrowRequest {
    @NotBlank
    private String userId;
    @NotBlank
    private String isbn;
    @NotBlank
    private String borrowDate;
    @NotBlank
    private String dueDate;

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getBorrowDate() { return borrowDate; }
    public void setBorrowDate(String borrowDate) { this.borrowDate = borrowDate; }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
}
