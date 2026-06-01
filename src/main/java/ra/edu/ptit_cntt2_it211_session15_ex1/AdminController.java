package ra.edu.ptit_cntt2_it211_session15_ex1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// Giả định có Controller để mô phỏng các trang web
@RestController
public class AdminController {

    @GetMapping("/admin/orders")
    public String getOrders() {
        return "List of all orders (ADMIN only)";
    }

    @GetMapping("/public/products")
    public String getPublicProducts() {
        return "List of public products";
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to SmartRetail Hub Homepage";
    }

    @GetMapping("/user/profile")
    public String userProfile() {
        return "User Profile Page";
    }
}
