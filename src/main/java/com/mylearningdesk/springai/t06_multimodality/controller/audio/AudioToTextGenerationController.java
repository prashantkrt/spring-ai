package com.mylearningdesk.springai.t06_multimodality.controller.audio;

import com.mylearningdesk.springai.t06_multimodality.service.audio.AudioToTextGenerationService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/multimodality")
public class AudioToTextGenerationController {

    private final AudioToTextGenerationService audioToTextService;

    public AudioToTextGenerationController(AudioToTextGenerationService audioToTextService) {
        this.audioToTextService = audioToTextService;
    }

    @PostMapping(
            value = "/audio-to-text",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = MediaType.TEXT_PLAIN_VALUE
    )
    public String convertAudioToText(@RequestPart("audio") MultipartFile audioFile) throws Exception {
        return audioToTextService.convertAudioToText(audioFile);
    }
}
