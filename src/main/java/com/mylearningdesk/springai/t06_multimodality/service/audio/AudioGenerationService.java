package com.mylearningdesk.springai.t06_multimodality.service.audio;

import org.springframework.ai.audio.tts.TextToSpeechModel;
import org.springframework.ai.audio.tts.TextToSpeechPrompt;
import org.springframework.ai.audio.tts.TextToSpeechResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class AudioGenerationService {

    private final TextToSpeechModel textToSpeechModel;

    public AudioGenerationService(TextToSpeechModel textToSpeechModel) {
        this.textToSpeechModel = textToSpeechModel;
    }

    public byte[] generateAudio(String text) {
        // Convert text into speech and return audio bytes
        TextToSpeechResponse response =
                textToSpeechModel.call(new TextToSpeechPrompt(text));
        return response.getResult().getOutput();
    }
}
