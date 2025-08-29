package com.gyanvi.bajaj;


import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    private final Service service = new Service();

    // TODO: replace these with your real values after you answer my questions
    private String fullNameLower = "john_doe";
    private String dobDDMMYYYY = "17091999";
    private String email = "john@xyz.com";
    private String roll = "ABCD123";

    @PostMapping("/bfhl")
    public ResponseEntity<Response> bfhl(@Valid @RequestBody Request req) {
        var res = new Response();
        try {
            var r = service.process(req.getData());
            res.setIs_success(true);
            res.setUser_id(fullNameLower + "_" + dobDDMMYYYY);
            res.setEmail(email);
            res.setRoll_number(roll);
            res.setOdd_numbers(r.odds);
            res.setEven_numbers(r.evens);
            res.setAlphabets(r.alphas);
            res.setSpecial_characters(r.specials);
            res.setSum(r.sum);
            res.setConcat_string(r.concat);
            return ResponseEntity.ok(res);
        } catch (Exception e) {
            res.setIs_success(false);
            res.setUser_id(fullNameLower + "_" + dobDDMMYYYY);
            res.setEmail(email);
            res.setRoll_number(roll);
            return ResponseEntity.ok(res);
        }
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }

}
