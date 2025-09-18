package icecream.icecream.controller;

import icecream.icecream.services.FirebaseServices;
import icecream.icecream.services.modul.ThymleafUIModul;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DetailedController {
    private FirebaseServices productFirebase = new FirebaseServices("ice_cream/products");
    private ThymleafUIModul thymleafUIModul;
    @GetMapping("/Detailed")
    public String home(@RequestParam("product") String productName, Model model) {
        thymleafUIModul = new ThymleafUIModul(model);
        thymleafUIModul.showProductByName(productFirebase, productName);
        return "Detailed";
    }
}
