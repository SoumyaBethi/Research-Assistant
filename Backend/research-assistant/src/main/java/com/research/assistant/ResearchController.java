package com.research.assistant;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/research")
@CrossOrigin("*")
@AllArgsConstructor
public class ResearchController {

    private ResearchService researchService; //final

    @PostMapping("/process")
    public ResponseEntity<String> processContent(@RequestBody ResearchRequest request){

        String result = researchService.processContent(request);

        return ResponseEntity.ok(result);
    }
}
