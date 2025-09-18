package icecream.icecream.controller;

import icecream.icecream.model.DegreeEntity;
import icecream.icecream.services.FirebaseServices;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;

@Controller
public class DegreeController {
    private FirebaseServices firebaseServices = new FirebaseServices("ice_cream");
    @GetMapping("/degree")
    public String degree() {
        System.out.println("get request");
        return "degreeOfAngle";
    }

    @PostMapping("/degree")
    public String postDegree(
            @RequestParam("angle") Integer angle)
            throws IOException {
        DegreeEntity degreeEntity = new DegreeEntity(angle);
        firebaseServices.saveDegree(degreeEntity);
        System.out.println("post request");
        return "degreeOfAngle";
    }
}
