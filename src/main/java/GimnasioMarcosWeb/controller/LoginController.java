package com.gimnasio.gimnasiomarcosweb.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class LoginController {
 @GetMapping("/login") public String login() { return "login"; }
 @GetMapping("/api-demo") public String apiDemo() { return "api-demo"; }
 @GetMapping("/acceso-denegado") public String accesoDenegado() { return "acceso-denegado"; }
}
