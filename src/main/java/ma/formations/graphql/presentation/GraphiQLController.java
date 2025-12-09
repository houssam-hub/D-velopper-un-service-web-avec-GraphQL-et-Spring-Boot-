package ma.formations.graphql.presentation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GraphiQLController {

    @GetMapping("/")
    public String redirectToGraphiQL() {
        return "redirect:/graphiql.html";
    }

    @GetMapping("/graphiql")
    public String graphiql() {
        return "redirect:/graphiql.html";
    }
}