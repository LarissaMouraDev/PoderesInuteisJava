package poderes.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import poderes.demo.service.PoderService;

@Controller
public class PoderController {

    private final PoderService service;

    public PoderController(PoderService service){
        this.service = service;
    }

    @GetMapping
    public String mostrarPoderes(Model model) {
        model.addAttribute("poderes", service.listarPoderesOrdenados());
        return "poderes";
    }
}
