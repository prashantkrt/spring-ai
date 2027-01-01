package com.mylearningdesk.springai.t06_multimodality.service.audio;

import org.springframework.ai.audio.tts.TextToSpeechPrompt;
import org.springframework.ai.audio.tts.TextToSpeechResponse;
import org.springframework.ai.openai.OpenAiAudioSpeechModel;
import org.springframework.ai.openai.OpenAiAudioSpeechOptions;
import org.springframework.ai.openai.api.OpenAiAudioApi;
import org.springframework.stereotype.Service;

@Service
public class AudioGenerationService {

    private final OpenAiAudioSpeechModel openAiAudioSpeechModel;

    public AudioGenerationService(OpenAiAudioSpeechModel openAiAudioSpeechModel) {
        this.openAiAudioSpeechModel = openAiAudioSpeechModel;
    }

    public byte[] generateAudio(String text) {
        OpenAiAudioSpeechOptions options =
                OpenAiAudioSpeechOptions.builder()
                        .model("tts-1")
                        .voice(OpenAiAudioApi.SpeechRequest.Voice.NOVA)
                        .speed(1.0)
                        .build();

        TextToSpeechPrompt prompt = new TextToSpeechPrompt(text, options);
        TextToSpeechResponse response = openAiAudioSpeechModel.call(prompt);
        return response.getResult().getOutput();
    }
}
