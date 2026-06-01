// Order.java - 与Main.java并排

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 订单实体类
 */
public class Order {
    private Long id;
    private String orderNo;
    private Long userId;
    private LocalDate date;
    private String mealTime;
    private BigDecimal totalAmount;
    private String status;  // 待支付/已预订/已完成/已取消/已退款
    private LocalDateTime payTime;
    private LocalDateTime cancelTime;
    private String remark;
    private LocalDateTime createTime;

    public Order() {}

    public Order(String orderNo, Long userId, LocalDate date, String mealTime, BigDecimal totalAmount) {
        this.orderNo = orderNo;
        this.userId = userId;
        this.date = date;
        this.mealTime = mealTime;
        this.totalAmount = totalAmount;
        this.status = "待支付";
        this.createTime = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getMealTime() { return mealTime; }
    public void setMealTime(String mealTime) { this.mealTime = mealTime; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getPayTime() { return payTime; }
    public void setPayTime(LocalDateTime payTime) { this.payTime = payTime; }

    public LocalDateTime getCancelTime() { return cancelTime; }
    public void setCancelTime(LocalDateTime cancelTime) { this.cancelTime = cancelTime; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }

    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }

    @Override
    public String toString() {
        return "Order{orderNo='" + orderNo + "', userId=" + userId + ", totalAmount=" + totalAmount + ", status='" + status + "'}";
    }
}