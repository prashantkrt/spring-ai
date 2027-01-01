package com.mylearningdesk.springai.t06_multimodality.controller.image;

import com.mylearningdesk.springai.t06_multimodality.service.image.ImageGenerationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/multimodality")
public class ImageGenerationController {

    @Autowired
    private ImageGenerationService multimodalityService;

    @GetMapping("/generate-image")
    public ResponseEntity<byte[]> generateImage(@RequestParam(name = "describeImage", required = true, defaultValue = "smiling face") String describeImage) {
        byte[] image = multimodalityService.generateImage(describeImage);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(image);
    }

}
