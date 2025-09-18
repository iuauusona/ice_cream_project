package icecream.icecream.controller;

import icecream.icecream.model.ProductEntity;
import icecream.icecream.services.FirebaseServices;
import icecream.icecream.services.modul.ThymleafUIModul;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class TastesController {
    private FirebaseServices productFirebase = new FirebaseServices("ice_cream/products");
    private ThymleafUIModul thymleafUIModul;
    @GetMapping("/Tastes")
    public String home(@RequestParam("category") String category, Model model) {
        thymleafUIModul = new ThymleafUIModul(model);
        thymleafUIModul.showProductsByCategory(productFirebase, category);
        return "Tastes";
    }
}