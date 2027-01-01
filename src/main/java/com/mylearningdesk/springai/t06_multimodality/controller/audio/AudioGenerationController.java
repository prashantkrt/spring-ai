package com.mylearningdesk.springai.t06_multimodality.controller.audio;

import com.mylearningdesk.springai.t06_multimodality.service.audio.AudioGenerationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/multimodality")
public class AudioGenerationController {

    @Autowired
    private AudioGenerationService audioGenerationService;

    @PostMapping(
            value = "/generate-audio",
            produces = "audio/mpeg"
    )
    public ResponseEntity<byte[]> generateAudio(
            @RequestParam("question") String question) {

        byte[] audio = audioGenerationService.generateAudio(question);

        return ResponseEntity.ok()
                // Content-Disposition tells the browser how to handle the file (download or display).
                // "inline" allows the browser to display/play the audio instead of forcing a download.
                // "attachment" forces the browser to download the file with the specified filename.
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=generated-audio.mp3")

                // Specifies the response content type as MP3 audio.
                // MediaType.parseMediaType("audio/mpeg") or MediaType.valueOf("audio/mpeg") can be used.
                // Spring does not provide a predefined MediaType.AUDIO_MPEG constant.
                .contentType(MediaType.parseMediaType("audio/mpeg"))

                // Returns the generated MP3 audio bytes in the response body.
                .body(audio);
    }

}

//.contentType(MediaType.parseMediaType("audio/mpeg"))
// or .contentType(MediaType.valueOf("audio/mpeg"))

//However, Spring's MediaType does not provide a standard predefined AUDIO_MPEG constant.
//Other common predefined MediaType constants
//Constant	                         Content type
//MediaType.APPLICATION_JSON	     application/json
//MediaType.TEXT_PLAIN	             text/plain
//MediaType.TEXT_HTML	             text/html
//MediaType.APPLICATION_XML	         application/xml
//MediaType.MULTIPART_FORM_DATA  	 multipart/form-data
//MediaType.IMAGE_PNG	             image/png
//MediaType.IMAGE_JPEG	             image/jpeg

