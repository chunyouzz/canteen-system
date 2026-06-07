// Main.java

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 食堂管理系统 - 主入口
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("      食堂管理系统 V1.0");
        System.out.println("========================================\n");

        // 1. 初始化测试数据
        OrderService.initTestData();

        // 2. 显示所有用户
        OrderService.showAllUsers();

        // 3. 测试创建订单
        OrderService orderService = new OrderService();

        System.out.println("【测试1】用户1（张三）预订午餐，金额50元");
        Result<Order> result1 = orderService.createOrder(1L, LocalDate.now(), "午餐", new BigDecimal("50"));
        System.out.println("结果：" + result1.getMessage());
        if (result1.getData() != null) {
            System.out.println("订单：" + result1.getData());
        }

        System.out.println("\n【测试2】用户2（李四）预订午餐，金额30元");
        Result<Order> result2 = orderService.createOrder(2L, LocalDate.now(), "午餐", new BigDecimal("30"));
        System.out.println("结果：" + result2.getMessage());
        if (result2.getData() != null) {
            System.out.println("订单：" + result2.getData());
        }

        System.out.println("\n【测试3】用户1（张三）再次预订午餐（应失败）");
        Result<Order> result3 = orderService.createOrder(1L, LocalDate.now(), "午餐", new BigDecimal("20"));
        System.out.println("结果：" + result3.getMessage());

        System.out.println("\n【测试4】用户1（张三）查询自己的订单");
        Result<java.util.List<Order>> result4 = orderService.getUserOrders(1L);
        System.out.println("查询结果：");
        for (Order order : result4.getData()) {
            System.out.println("  - " + order);
        }

        System.out.println("\n【测试5】用户1（张三）取消订单");
        if (result4.getData() != null && !result4.getData().isEmpty()) {
            Long orderId = result4.getData().get(0).getId();
            Result<Boolean> result5 = orderService.cancelOrder(orderId, 1L);
            System.out.println("结果：" + result5.getMessage());
        }

        // 4. 最终状态
        System.out.println("\n========== 最终状态 ==========");
        OrderService.showAllUsers();
        OrderService.showAllOrders();

        System.out.println("\n系统运行结束！");
    }
    // Main.java - 食堂管理系统主入口（修复版）

import java.math.BigDecimal;
import java.time.LocalDate;

    /**
     * 食堂管理系统 - 主入口
     */
    public class Main {
        public static void main(String[] args) {
            System.out.println("========================================");
            System.out.println("      食堂管理系统 V1.0");
            System.out.println("========================================\n");

            // 1. 初始化测试数据
            OrderService.initTestData();

            // 2. 显示所有用户
            OrderService.showAllUsers();

            // 3. 测试创建订单
            OrderService orderService = new OrderService();

            System.out.println("【测试1】用户1（张三）预订午餐，金额50元");
            Result<Order> result1 = orderService.createOrder(1L, LocalDate.now(), "午餐", new BigDecimal("50"));
            System.out.println("结果：" + result1.getMessage());
            if (result1.getData() != null) {
                System.out.println("订单：" + result1.getData());
            }

            System.out.println("\n【测试2】用户2（李四）预订午餐，金额30元");
            Result<Order> result2 = orderService.createOrder(2L, LocalDate.now(), "午餐", new BigDecimal("30"));
            System.out.println("结果：" + result2.getMessage());
            if (result2.getData() != null) {
                System.out.println("订单：" + result2.getData());
            }

            System.out.println("\n【测试3】用户1（张三）再次预订午餐（应失败）");
            Result<Order> result3 = orderService.createOrder(1L, LocalDate.now(), "午餐", new BigDecimal("20"));
            System.out.println("结果：" + result3.getMessage());

            System.out.println("\n【测试4】用户1（张三）查询自己的订单");
            Result<java.util.List<Order>> result4 = orderService.getUserOrders(1L);
            System.out.println("查询结果：");
            if (result4.getData() != null) {
                for (Order order : result4.getData()) {
                    System.out.println("  - " + order);
                }
            }

            System.out.println("\n【测试5】用户1（张三）取消订单");
            if (result4.getData() != null && !result4.getData().isEmpty()) {
                Long orderId = result4.getData().get(0).getId();
                Result<Boolean> result5 = orderService.cancelOrder(orderId, 1L);
                System.out.println("结果：" + result5.getMessage());
            }

            // 4. 最终状态
            System.out.println("\n========== 最终状态 ==========");
            OrderService.showAllUsers();
            OrderService.showAllOrders();

            System.out.println("\n系统运行结束！");
        }
    }
}