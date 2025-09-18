package icecream.icecream.controller;

import icecream.icecream.services.FirebaseServices;
import icecream.icecream.services.modul.ThymleafUIModul;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
    private FirebaseServices categoryFirebase = new FirebaseServices("ice_cream/categories");
    private ThymleafUIModul thymleafUIModul;

    @GetMapping("/index")
    public String home(Model model) {
        thymleafUIModul = new ThymleafUIModul(model);
        thymleafUIModul.showCategories(categoryFirebase);
        return "index"; // Возвращает index.html из папки templates
    }
}
