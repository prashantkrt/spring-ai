package com.mylearningdesk.springai.t06_multimodality.controller.image;

import com.mylearningdesk.springai.t06_multimodality.service.image.ImageUnderstandingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/multimodality")
public class ImageUnderstandingController {
    Logger logger = LoggerFactory.getLogger(ImageUnderstandingController.class);

    @Autowired
    private ImageUnderstandingService imageUnderstandingService;


    // Without custom query
    @PostMapping(
            value = "/describe-image",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public String describeImage(
            @RequestPart("image") MultipartFile image) {
        return imageUnderstandingService.describeImage(image);
    }

    // With custom query
    @PostMapping(
            value = "/describe-image-with-query",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public String describeImage(
            @RequestPart("image") MultipartFile image,
            @RequestParam("query") String query) {

        logger.info("Processing image description request with query: {}", query);
        logger.info("Image Name: {}", image.getOriginalFilename());
        return imageUnderstandingService.describeImage(image, query);
    }

}
