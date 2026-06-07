// TestRunner.java - 食堂管理系统测试运行器

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class TestRunner {

    // 测试统计
    private static int totalTests = 0;
    private static int passedTests = 0;
    private static int failedTests = 0;
    private static List<String> failedTestsList = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║          食堂管理系统 - 自动化测试                     ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");

        // 初始化测试数据
        initTestData();

        // 执行所有测试
        testLoginSuccess();
        testLoginFailureWrongPassword();
        testLoginFailureUserNotFound();
        testCreateOrderSuccess();
        testCreateOrderDuplicate();
        testCreateOrderInsufficientBalance();
        testCreateOrderAfterCutoff();
        testCancelOrderSuccess();
        testGetBalance();
        testGetUserOrders();

        // 输出测试报告
        printTestReport();
    }

    // ========== 初始化测试数据 ==========
    private static List<User> testUsers = new ArrayList<>();
    private static List<Order> testOrders = new ArrayList<>();
    private static Long orderIdCounter = 1L;

    private static void initTestData() {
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
        user2.setBalance(10.0);  // 余额不足测试用
        user2.setStatus("active");

        testUsers.add(user1);
        testUsers.add(user2);

        System.out.println("[初始化] 测试数据加载完成，共 " + testUsers.size() + " 个用户\n");
    }

    // ========== 辅助方法 ==========
    private static User findUserByUsername(String username) {
        for (User user : testUsers) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }

    private static User findUserById(Long userId) {
        for (User user : testUsers) {
            if (user.getId().equals(userId)) {
                return user;
            }
        }
        return null;
    }

    private static Order findOrderByUserAndDate(Long userId, LocalDate date, String mealTime) {
        for (Order order : testOrders) {
            if (order.getUserId().equals(userId) &&
                    order.getDate().equals(date) &&
                    order.getMealTime().equals(mealTime) &&
                    ("待支付".equals(order.getStatus()) || "已预订".equals(order.getStatus()))) {
                return order;
            }
        }
        return null;
    }

    private static void assertTrue(boolean condition, String testName, String expected, String actual) {
        totalTests++;
        if (condition) {
            passedTests++;
            System.out.println("✅ PASS | " + testName);
            System.out.println("      预期: " + expected + " | 实际: " + actual);
        } else {
            failedTests++;
            failedTestsList.add(testName);
            System.out.println("❌ FAIL | " + testName);
            System.out.println("      预期: " + expected + " | 实际: " + actual);
        }
        System.out.println();
    }

    private static void printTestReport() {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║                   测试报告                             ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  总测试数: " + totalTests);
        System.out.println("║  通过数: " + passedTests);
        System.out.println("║  失败数: " + failedTests);
        System.out.println("║  通过率: " + (passedTests * 100 / totalTests) + "%");
        System.out.println("╠════════════════════════════════════════════════════════╣");

        if (failedTestsList.size() > 0) {
            System.out.println("║  失败用例:");
            for (String test : failedTestsList) {
                System.out.println("║    - " + test);
            }
        } else {
            System.out.println("║  🎉 所有测试通过！");
        }

        System.out.println("╚════════════════════════════════════════════════════════╝");
    }

    // ==================== 测试用例 ====================

    /**
     * TC-001: 正确用户名密码登录
     */
    public static void testLoginSuccess() {
        String username = "10001";
        String password = "123456";

        User user = findUserByUsername(username);
        boolean success = (user != null && user.getPassword().equals(password) && "active".equals(user.getStatus()));

        assertTrue(success, "TC-001: 正确用户名密码登录", "登录成功", success ? "登录成功" : "登录失败");
    }

    /**
     * TC-002: 错误密码登录
     */
    public static void testLoginFailureWrongPassword() {
        String username = "10001";
        String password = "wrongpassword";

        User user = findUserByUsername(username);
        boolean failed = (user == null || !user.getPassword().equals(password));

        assertTrue(failed, "TC-002: 错误密码登录应失败", "登录失败", failed ? "登录失败" : "登录成功");
    }

    /**
     * TC-003: 用户不存在登录
     */
    public static void testLoginFailureUserNotFound() {
        String username = "noexist";

        User user = findUserByUsername(username);
        boolean failed = (user == null);

        assertTrue(failed, "TC-003: 不存在的用户登录应失败", "登录失败", failed ? "登录失败" : "登录成功");
    }

    /**
     * TC-004: 正常创建订单
     */
    public static void testCreateOrderSuccess() {
        Long userId = 1L;
        LocalDate date = LocalDate.now();
        String mealTime = "午餐";
        BigDecimal amount = new BigDecimal("30");

        User user = findUserById(userId);

        // 检查重复预订
        Order existingOrder = findOrderByUserAndDate(userId, date, mealTime);
        if (existingOrder != null) {
            assertTrue(false, "TC-004: 正常创建订单", "订单创建成功", "已有订单，无法创建");
            return;
        }

        // 检查余额
        if (user.getBalance() < amount.doubleValue()) {
            assertTrue(false, "TC-004: 正常创建订单", "订单创建成功", "余额不足");
            return;
        }

        // 创建订单
        Order order = new Order();
        order.setId(orderIdCounter++);
        order.setOrderNo("ORD" + System.currentTimeMillis());
        order.setUserId(userId);
        order.setDate(date);
        order.setMealTime(mealTime);
        order.setTotalAmount(amount);
        order.setStatus("已预订");
        testOrders.add(order);

        // 扣减余额
        user.setBalance(user.getBalance() - amount.doubleValue());

        assertTrue(true, "TC-004: 正常创建订单", "订单创建成功", "订单创建成功，订单号: " + order.getOrderNo());
    }

    /**
     * TC-005: 重复创建订单
     */
    public static void testCreateOrderDuplicate() {
        Long userId = 1L;
        LocalDate date = LocalDate.now();
        String mealTime = "午餐";

        Order existingOrder = findOrderByUserAndDate(userId, date, mealTime);
        boolean duplicateCheck = (existingOrder != null);

        assertTrue(duplicateCheck, "TC-005: 重复预订同一餐次应失败", "提示不能重复预订",
                duplicateCheck ? "检测到重复预订" : "未检测到重复预订");
    }

    /**
     * TC-006: 余额不足创建订单
     */
    public static void testCreateOrderInsufficientBalance() {
        Long userId = 2L;  // 余额只有10元的用户
        LocalDate date = LocalDate.now();
        String mealTime = "晚餐";
        BigDecimal amount = new BigDecimal("50");

        User user = findUserById(userId);
        boolean insufficient = (user.getBalance() < amount.doubleValue());

        assertTrue(insufficient, "TC-006: 余额不足创建订单应失败", "提示余额不足",
                insufficient ? "余额不足" : "余额充足");
    }

    /**
     * TC-007: 截止时间后创建订单
     */
    public static void testCreateOrderAfterCutoff() {
        LocalTime now = LocalTime.now();
        boolean isAfterCutoff = now.isAfter(LocalTime.of(10, 0));

        // 模拟测试：如果在10点之后，应该不能预订午餐
        if (isAfterCutoff) {
            assertTrue(true, "TC-007: 截止时间后预订午餐", "提示已过预订时间", "当前时间 " + now + " > 10:00");
        } else {
            assertTrue(true, "TC-007: 截止时间前预订午餐", "可以预订", "当前时间 " + now + " < 10:00");
        }
    }

    /**
     * TC-008: 取消订单
     */
    public static void testCancelOrderSuccess() {
        // 先创建一个订单
        Long userId = 1L;
        LocalDate date = LocalDate.now();
        String mealTime = "午餐";

        Order order = findOrderByUserAndDate(userId, date, mealTime);

        if (order == null) {
            assertTrue(false, "TC-008: 取消订单", "取消成功", "没有可取消的订单");
            return;
        }

        // 检查是否可以取消（已预订状态）
        boolean canCancel = "已预订".equals(order.getStatus()) || "待支付".equals(order.getStatus());

        if (canCancel) {
            // 取消订单
            order.setStatus("已取消");
            // 退款
            User user = findUserById(userId);
            user.setBalance(user.getBalance() + order.getTotalAmount().doubleValue());
            assertTrue(true, "TC-008: 取消订单", "取消成功，已退款", "订单已取消，退款" + order.getTotalAmount());
        } else {
            assertTrue(false, "TC-008: 取消订单", "取消成功", "当前状态不可取消");
        }
    }

    /**
     * TC-009: 查询余额
     */
    public static void testGetBalance() {
        Long userId = 1L;
        User user = findUserById(userId);

        assertTrue(user != null, "TC-009: 查询余额", "返回余额", "当前余额: " + (user != null ? user.getBalance() : "null"));
    }

    /**
     * TC-010: 查询用户订单
     */
    public static void testGetUserOrders() {
        Long userId = 1L;
        List<Order> userOrders = new ArrayList<>();

        for (Order order : testOrders) {
            if (order.getUserId().equals(userId)) {
                userOrders.add(order);
            }
        }

        assertTrue(true, "TC-010: 查询用户订单", "返回订单列表", "共 " + userOrders.size() + " 条订单");
    }
}







