package com.mylearningdesk.springai.t06_multimodality.service.audio;

import org.springframework.ai.audio.transcription.AudioTranscriptionPrompt;
import org.springframework.ai.openai.OpenAiAudioTranscriptionModel;
import org.springframework.ai.openai.OpenAiAudioTranscriptionOptions;
import org.springframework.ai.openai.api.OpenAiAudioApi;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class AudioToTextGenerationService {

    private final OpenAiAudioTranscriptionModel transcriptionModel;

    public AudioToTextGenerationService(OpenAiAudioTranscriptionModel transcriptionModel) {
        this.transcriptionModel = transcriptionModel;
    }

    public String convertAudioToText(MultipartFile audioFile) throws Exception {

        OpenAiAudioTranscriptionOptions options =
                OpenAiAudioTranscriptionOptions.builder()
                        .language("en")                  // English audio
                        .model("whisper-1")              // Transcription model
                        .prompt(
                                "Transcribe the audio accurately. " +
                                        "Preserve technical terms, names, and complete sentences. " +
                                        "Use proper punctuation, including commas and full stops. " +
                                        "Organize the transcription into readable paragraphs. " +
                                        "Maintain proper capitalization. " +
                                        "Avoid unnecessary filler words and repetitions."
                        )
                        .temperature(0.0f)               // More consistent transcription
                        .responseFormat(
                                OpenAiAudioApi.TranscriptResponseFormat.TEXT
                        )
                        .build();
        AudioTranscriptionPrompt prompt = new AudioTranscriptionPrompt(audioFile.getResource(), options);
        return transcriptionModel.call(prompt).getResult().getOutput();
    }
}
