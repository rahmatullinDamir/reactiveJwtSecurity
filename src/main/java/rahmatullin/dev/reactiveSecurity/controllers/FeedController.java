package rahmatullin.dev.reactiveSecurity.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FeedController {
    @GetMapping("/feed")
    public String getFeedPage() {
        return "feed_page";
    }

    @GetMapping("/feed/admin")
    public String getFeedAdminPage() {
        return "feed_admin_page";
    }
}
