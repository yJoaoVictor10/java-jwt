package br.com.fiap.mypass.pass;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("pass")
public class PassController {

    private final PassRepository passRepository;

    public PassController(PassRepository passRepository) {
        this.passRepository = passRepository;
    }

    @GetMapping
    List<Pass> getAllPass(){
        return passRepository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    Pass createPass(@RequestBody Pass pass){
        return passRepository.save(pass);
    }
}
