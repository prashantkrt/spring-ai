package com.mylearningdesk.springai.t07_outputconverters.controller;

import com.mylearningdesk.springai.t07_outputconverters.service.OutputConverterService;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/output-converter")
public class OutputConverterController {

    private final OutputConverterService outputConverterService;

    public OutputConverterController(OutputConverterService outputConverterService) {
        this.outputConverterService = outputConverterService;
    }
    // 1. BeanOutputConverter
    // Converts the LLM response into a Java object (CourseDetails).
    @GetMapping("/bean")
    public OutputConverterService.CourseDetails generateBeanOutput(@RequestParam String topic) {
        return outputConverterService.generateBeanOutput(topic);
    }

    // 2. MapOutputConverter
    // Converts the LLM response into a Java Map<String, Object>.
    @GetMapping("/map")
    public Map<String, Object> generateMapOutput(@RequestParam String topic) {
        return outputConverterService.generateMapOutput(topic);
    }

    // 3. ListOutputConverter
    // Converts the LLM response into a Java List<String>.
    @GetMapping("/list")
    public List<String> generateListOutput(@RequestParam String topic) {
        return outputConverterService.generateListOutput(topic);
    }

}
