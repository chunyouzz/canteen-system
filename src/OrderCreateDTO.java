// OrderCreateDTO.java - 数据传输对象

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 订单创建数据传输对象
 */
public class OrderCreateDTO {
    private Long userId;
    private LocalDate date;
    private String mealTime;
    private List<DishItem> dishList;
    private BigDecimal totalAmount;
    private String remark;

    /**
     * 菜品项内部类
     */
    public static class DishItem {
        private Long dishId;
        private String dishName;
        private Integer quantity;
        private BigDecimal price;

        public DishItem() {}

        public DishItem(Long dishId, Integer quantity) {
            this.dishId = dishId;
            this.quantity = quantity;
        }

        // Getters and Setters
        public Long getDishId() { return dishId; }
        public void setDishId(Long dishId) { this.dishId = dishId; }

        public String getDishName() { return dishName; }
        public void setDishName(String dishName) { this.dishName = dishName; }

        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }

        public BigDecimal getPrice() { return price; }
        public void setPrice(BigDecimal price) { this.price = price; }
    }

    // Getters and Setters
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getMealTime() { return mealTime; }
    public void setMealTime(String mealTime) { this.mealTime = mealTime; }

    public List<DishItem> getDishList() { return dishList; }
    public void setDishList(List<DishItem> dishList) { this.dishList = dishList; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}