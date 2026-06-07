// OrderService.java - 订单业务逻辑类（修复版）

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 订单业务逻辑类
 */
public class OrderService {

    // 模拟数据库存储
    private static List<Order> orders = new ArrayList<>();
    private static List<User> users = new ArrayList<>();
    private static Long orderIdCounter = 1L;

    // 午餐截止时间
    private static final LocalTime LUNCH_CUTOFF = LocalTime.of(10, 0);

    /**
     * 初始化测试数据
     */
    public static void initTestData() {
        users.clear();
        orders.clear();
        orderIdCounter = 1L;

        // 创建测试用户
        User user1 = new User();
        user1.setId(1L);
        user1.setUsername("10001");
        user1.setPassword("123456");
        user1.setRealName("张三");
        user1.setRole("diner");
        user1.setBalance(500.0);
        user1.setStatus("active");

        User user2 = new User();
        user2.setId(2L);
        user2.setUsername("10002");
        user2.setPassword("123456");
        user2.setRealName("李四");
        user2.setRole("diner");
        user2.setBalance(10.0);
        user2.setStatus("active");

        users.add(user1);
        users.add(user2);

        System.out.println("初始化完成，共 " + users.size() + " 个用户");
    }

    /**
     * 创建订单（预订餐品）
     */
    public Result<Order> createOrder(Long userId, LocalDate date, String mealTime, BigDecimal totalAmount) {
        // 1. 查找用户
        User user = findUserById(userId);
        if (user == null) {
            return Result.error("用户不存在");
        }

        // 2. 校验订餐截止时间
        LocalTime now = LocalTime.now();
        if ("午餐".equals(mealTime) && now.isAfter(LUNCH_CUTOFF)) {
            return Result.error("午餐预订截止时间为10:00，当前已过预订时间");
        }

        // 3. 检查是否已有订单
        for (Order order : orders) {
            if (order.getUserId().equals(userId) &&
                    order.getDate().equals(date) &&
                    order.getMealTime().equals(mealTime) &&
                    ("待支付".equals(order.getStatus()) || "已预订".equals(order.getStatus()))) {
                return Result.error("您已预订该餐次，不能重复预订");
            }
        }

        // 4. 校验余额
        if (user.getBalance() < totalAmount.doubleValue()) {
            return Result.error("余额不足，当前余额：" + user.getBalance());
        }

        // 5. 扣减余额
        user.setBalance(user.getBalance() - totalAmount.doubleValue());

        // 6. 生成订单
        String orderNo = generateOrderNo();
        Order order = new Order(orderNo, userId, date, mealTime, totalAmount);
        order.setId(orderIdCounter++);
        order.setStatus("已预订");
        orders.add(order);

        System.out.println("订单创建成功：" + orderNo + "，用户：" + user.getRealName() + "，金额：" + totalAmount);

        return Result.success(order);
    }

    /**
     * 取消订单
     */
    public Result<Boolean> cancelOrder(Long orderId, Long userId) {
        // 1. 查找订单
        Order order = findOrderById(orderId);
        if (order == null) {
            return Result.error("订单不存在");
        }

        // 2. 校验订单所属
        if (!order.getUserId().equals(userId)) {
            return Result.error("无权操作此订单");
        }

        // 3. 校验订单状态
        if (!"已预订".equals(order.getStatus()) && !"待支付".equals(order.getStatus())) {
            return Result.error("当前订单状态不可取消");
        }

        // 4. 校验取消时间
        LocalTime now = LocalTime.now();
        if ("午餐".equals(order.getMealTime()) && now.isAfter(LUNCH_CUTOFF)) {
            return Result.error("已超过取消时间，无法取消");
        }

        // 5. 退款
        User user = findUserById(userId);
        user.setBalance(user.getBalance() + order.getTotalAmount().doubleValue());

        // 6. 更新订单状态
        order.setStatus("已取消");
        order.setCancelTime(LocalDateTime.now());

        System.out.println("订单取消成功：" + order.getOrderNo() + "，退款：" + order.getTotalAmount());

        return Result.success(true);
    }

    /**
     * 查询用户订单
     */
    public Result<List<Order>> getUserOrders(Long userId) {
        List<Order> userOrders = new ArrayList<>();
        for (Order order : orders) {
            if (order.getUserId().equals(userId)) {
                userOrders.add(order);
            }
        }
        return Result.success(userOrders);
    }

    // ========== 辅助方法 ==========

    private User findUserById(Long userId) {
        for (User user : users) {
            if (user.getId().equals(userId)) {
                return user;
            }
        }
        return null;
    }

    private Order findOrderById(Long orderId) {
        for (Order order : orders) {
            if (order.getId().equals(orderId)) {
                return order;
            }
        }
        return null;
    }

    private String generateOrderNo() {
        String dateStr = LocalDate.now().toString().replace("-", "");
        String timestamp = String.valueOf(System.currentTimeMillis());
        String suffix = timestamp.substring(timestamp.length() - 6);
        return dateStr + "02" + suffix;
    }

    // 供Main.java调用的显示方法
    public static void showAllOrders() {
        System.out.println("\n========== 所有订单 ==========");
        for (Order order : orders) {
            System.out.println(order);
        }
        System.out.println("==============================\n");
    }

    public static void showAllUsers() {
        System.out.println("\n========== 所有用户 ==========");
        for (User user : users) {
            System.out.println(user);
        }
        System.out.println("==============================\n");
    }
}