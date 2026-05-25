package loggit.vti.dtn2509.controller;

import jakarta.validation.Valid;
import loggit.vti.dtn2509.dto.request.DTORequest;
import loggit.vti.dtn2509.dto.request.LoginRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tests")
public class TestController {

    @GetMapping()
    public List<DTORequest> getAll(){
        return List.of(new DTORequest());
    }

    @PostMapping()
    public ResponseEntity<DTORequest> create(@RequestBody @Valid DTORequest dto){

        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PostMapping
    public ResponseEntity<LoginRequest> login(@RequestBody @Valid LoginRequest loginRequest){
        return null;
    }
}
