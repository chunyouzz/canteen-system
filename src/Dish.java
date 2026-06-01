// Dish.java - 与Main.java并排

import java.math.BigDecimal;

/**
 * 菜品实体类
 */
public class Dish {
    private Long id;
    private String name;
    private BigDecimal price;
    private String mealTime;  // 早餐/午餐/晚餐
    private String type;      // 荤菜/素菜/汤品/主食
    private String tags;      // 忌口标签
    private String description;
    private String status;    // on上架/off下架

    public Dish() {}

    public Dish(String name, BigDecimal price, String mealTime, String type) {
        this.name = name;
        this.price = price;
        this.mealTime = mealTime;
        this.type = type;
        this.status = "on";
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getMealTime() { return mealTime; }
    public void setMealTime(String mealTime) { this.mealTime = mealTime; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Dish{name='" + name + "', price=" + price + ", mealTime='" + mealTime + "', type='" + type + "'}";
    }
}