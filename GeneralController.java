package ro.tema;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class GeneralController {

   
    @GetMapping("/salut.html")
    public ModelAndView salut(@RequestParam(name="name", required=false) String name) {
        if (name == null || name.trim().isEmpty()) {
            name = "Prietene";
        }

        ModelMap map = new ModelMap();
        map.put("mesaj", "Salut, " + name + "! Bine ai venit!");
        return new ModelAndView("salut", map);
    }

    
    @GetMapping("/parimpar.html")
    public ModelAndView parImpar(@RequestParam(name="numar", required=false) String numar) {
        String mesaj;
        try {
            long n = Long.parseLong(numar);
            mesaj = (n % 2 == 0) ? "Numarul " + n + " este par." : "Numarul " + n + " este impar.";
        } catch (Exception e) {
            mesaj = "Parametrul 'numar' nu este valid.";
        }
        ModelMap map = new ModelMap();
        map.put("mesaj", mesaj);
        return new ModelAndView("parimpar", map);
    }

   
    @GetMapping("/invers.html")
    public ModelAndView invers(@RequestParam(name="text", required=false) String text) {
        if (text == null) text = "";
        String inversat = new StringBuilder(text).reverse().toString();
        ModelMap map = new ModelMap();
        map.put("mesaj", "Text inversat: " + inversat);
        return new ModelAndView("invers", map);
    }


    @GetMapping("/mate.html")
    public ModelAndView mate(@RequestParam(name="a", required=false) String a,
                             @RequestParam(name="b", required=false) String b,
                             @RequestParam(name="operatie", required=false) String operatie) {

        String mesaj;
        try {
            double x = Double.parseDouble(a);
            double y = Double.parseDouble(b);
            switch (operatie.toLowerCase()) {
                case "adunare":
                    mesaj = "Suma este " + (x + y) + ".";
                    break;
                case "scadere":
                    mesaj = "Rezultatul scăderii este " + (x - y) + ".";
                    break;
                case "inmultire":
                    mesaj = "Produsul este " + (x * y) + ".";
                    break;
                case "impartire":
                    mesaj = (y == 0) ? "Eroare: împărțire la zero." : "Rezultatul împărțirii este " + (x / y) + ".";
                    break;
                default:
                    mesaj = "Operație necunoscută: " + operatie;
            }
        } catch (Exception e) {
            mesaj = "Parametrii a, b sau operatie nu sunt validați corect.";
        }

        ModelMap map = new ModelMap();
        map.put("mesaj", mesaj);
        return new ModelAndView("mate", map);
    }
}
