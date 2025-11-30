package api_development;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class ArthematicController {
    @GetMapping("/add")
    public int add(@RequestParam int a, @RequestParam int b) {
        return a + b;
    }

    @GetMapping("/sub")
    public String sub(@RequestParam int a, @RequestParam int b) {
        if (a >= b) {
            return String.valueOf(a - b);
        }
        else {
            return "B should not be greater than A";
        }
    }

    @GetMapping("/multi")
    public int multi(@RequestParam int a, @RequestParam int b) {
        return a * b;
    }
}
