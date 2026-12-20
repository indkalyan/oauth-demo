package com.example.oauth;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Welcome! OAuth2 application is running.";
    }

    @GetMapping("/profile")
    public Object profile(@AuthenticationPrincipal OidcUser user) {
        return user.getClaims();
    }
}
