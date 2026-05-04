// com.Controller = controller classes ka package
package com.Controller;
import org.springframework.stereotype.Controller;

// @RequestMapping annotation import
// ye URL ko method se connect karta hai
import org.springframework.web.bind.annotation.RequestMapping;

// @Controller ka matlab:
// Spring ko batana ki ye class request handle karegi
@Controller
public class HomeController {

    // @RequestMapping("/") ka matlab:
    // jab user browser me "/" (root URL) open kare
    // tab ye method call ho
    // Example: http://localhost:8080/
    @RequestMapping("/")
    public String index() {

        // yaha hum "index" return kar rahe hai
        // iska matlab:
        // ViewResolver "index" naam ka page dhundhega
        // jaise: index.jsp ya index.html
        return "index";
        
        // final output browser ko dikhega
     
    }
    
    
}
