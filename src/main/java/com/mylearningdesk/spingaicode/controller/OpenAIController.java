package com.mylearningdesk.spingaicode.controller;


import com.mylearningdesk.spingaicode.service.OpenAIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/openai")
public class OpenAIController {

    @Autowired
    private OpenAIService openAIService;

    @GetMapping("/response/{prompt}")
    public String getResponse(@PathVariable("prompt") String prompt) {
        return openAIService.getResponseFromOpenAI(prompt);
    }

    @GetMapping("/response/{model}/{prompt}")
    public String getResponse(@PathVariable(name="model",required = true) String model, @PathVariable(name = "prompt",required = true) String prompt) {
        return openAIService.getResponseFromOpenAI(prompt);
    }

}
