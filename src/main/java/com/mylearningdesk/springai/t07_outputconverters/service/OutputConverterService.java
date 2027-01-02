package com.mylearningdesk.springai.t07_outputconverters.service;

import com.mylearningdesk.springai.t07_outputconverters.model.MovieRecommendation;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.ai.converter.MapOutputConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

@Service
public class OutputConverterService {

    private final ChatClient chatClient;

    public OutputConverterService(@Qualifier("outputChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    //- BeanOutputConverter: Generates structured JSON based on your Java class and converts it into a Java object.
    //- MapOutputConverter: Converts JSON output into a Java Map.
    //- ListOutputConverter: Converts comma-separated model output into a Java List of strings.


    // 1. BeanOutputConverter
    // Purpose: Converts the LLM response into a Java object (POJO or record).
    // Suppose we want the LLM to generate course details.
    public CourseDetails generateBeanOutput(String topic) {
        BeanOutputConverter<CourseDetails> converter = new BeanOutputConverter<>(CourseDetails.class);
        String format = converter.getFormat();

        String response = chatClient.prompt()
                .user(u -> u.text("""
                                Generate detailed course information about {topic}.
                                {format}
                                """)
                        .param("topic", topic)
                        .param("format", format))
                .call()
                .content();

        return converter.convert(response);
    }

    // 2. MapOutputConverter
    // Purpose: Converts the LLM response into a Java Map<String, Object>.
    // Useful when the response structure is dynamic and we don't want to create a separate POJO or record.
    // Suppose we want the LLM to generate general information about a course.
    public Map<String, Object> generateMapOutput(String topic) {

        MapOutputConverter converter = new MapOutputConverter();
        String format = converter.getFormat();
        // Creating Consumer object for user prompt
        Consumer<ChatClient.PromptUserSpec> userPrompt = u -> u.text("""
                        Provide detailed information about {topic}.
                        {format}
                        """)
                .param("topic", topic)
                .param("format", format);

        String response = chatClient.prompt()
                .user(userPrompt)
                .call()
                .content();

        return converter.convert(response);
    }

    // 3. ListOutputConverter
    // Purpose: Converts the LLM response into a Java List<String>.
    // Useful when we only need a list of values without creating a separate POJO or Map.
    // Suppose we want the LLM to generate five important points about a given topic.
    public List<String> generateListOutput(String topic) {

        ListOutputConverter converter = new ListOutputConverter(new DefaultConversionService());
        String format = converter.getFormat();

        Consumer<ChatClient.PromptUserSpec> userPrompt =
                new Consumer<ChatClient.PromptUserSpec>() {
                    @Override
                    public void accept(ChatClient.PromptUserSpec u) {
                        u.text("""
                                Generate five important points about {topic}.
                                {format}
                                """);
                        u.param("topic", topic);
                        u.param("format", format);
                    }
                };
//        String response = chatClient.prompt()
//                .user(u -> u.text("""
//                                Generate five important points about {topic}.
//                                {format}
//                                """)
//                        .param("topic", topic)
//                        .param("format", format))
        String response = chatClient.prompt()
                .user(userPrompt)
                .call()
                .content();

        return converter.convert(response);
    }

    // Java Record for BeanOutputConverter
    public record CourseDetails(
            String courseName,
            String duration,
            String level,
            List<String> skills
    ) {
    }

    // EXPECTED OUTPUT:
    //
    // LLM Response (JSON):
    // {
    //     "courseName": "Spring Boot Development",
    //     "duration": "3 Months",
    //     "level": "Intermediate",
    //     "skills": [
    //         "Spring Core",
    //         "Spring Boot",
    //         "Spring Data JPA",
    //         "REST API Development",
    //         "Microservices"
    //     ]
    // }
    //
    // FINAL JAVA OUTPUT:
    // CourseDetails(
    //     courseName=Spring Boot Development,
    //     duration=3 Months,
    //     level=Intermediate,
    //     skills=[Spring Core, Spring Boot, Spring Data JPA,
    //             REST API Development, Microservices]
    // )

    // EXPECTED OUTPUT:
    //
    // LLM Response (JSON):
    // {
    //     "courseName": "Spring Boot Development",
    //     "duration": "3 Months",
    //     "level": "Intermediate",
    //     "students": 500,
    //     "popular": true
    // }
    //
    // FINAL JAVA OUTPUT (Map<String, Object>):
    // {
    //     courseName=Spring Boot Development,
    //     duration=3 Months,
    //     level=Intermediate,
    //     students=500,
    //     popular=true
    // }

    // EXPECTED OUTPUT:
    //
    // LLM Response (Comma-separated text):
    // Auto Configuration, Starter Dependencies,
    // Embedded Servers, Spring Boot Actuator,
    // Externalized Configuration
    //
    // FINAL JAVA OUTPUT (List<String>):
    // [
    //     Auto Configuration,
    //     Starter Dependencies,
    //     Embedded Servers,
    //     Spring Boot Actuator,
    //     Externalized Configuration
    // ]
    //=====================================================================================//

    public List<String> getMovies(String movieName) {

        ListOutputConverter converter =
                new ListOutputConverter(new DefaultConversionService());

        String message = """
                Generate a list of 5 movies similar to {movieName}.
                {format}
                """;

        // Create PromptTemplate
        PromptTemplate promptTemplate = new PromptTemplate(message);

        // Create parameter map
        Map<String, Object> params = new HashMap<>();
        params.put("movieName", movieName);
        params.put("format", converter.getFormat());

        // Create Prompt using template and parameters
        Prompt prompt = promptTemplate.create(params);

        // Send prompt to LLM
        String response = chatClient.prompt(prompt)
                .call()
                .content();

        // Convert LLM response into List<String>
        return converter.convert(response);
    }
    //=====================================================================================//

    // BeanOutputConverter using PromptTemplate
    // Purpose: Converts the LLM response into a MovieRecommendation Java object.
    // Suppose we want movie recommendations based on a given movie name.

    public MovieRecommendation getMovieRecommendation(String movieName) {

        BeanOutputConverter<MovieRecommendation> converter =
                new BeanOutputConverter<>(MovieRecommendation.class);

        String promptTemplateString = """
                Recommend one movie similar to {movieName}.
                Provide the movie name, release year, genre, duration
                and a brief description.
                {format}
                """;

        // Create PromptTemplate
        PromptTemplate promptTemplate =
                new PromptTemplate(promptTemplateString);

        // Create parameter map
        Map<String, Object> params = new HashMap<>();
        params.put("movieName", movieName);
        params.put("format", converter.getFormat());

        // Create Prompt using template and parameters
        Prompt prompt = promptTemplate.create(params);

        // Send prompt to LLM
        String response = chatClient.prompt(prompt)
                .call()
                .content();

        // Convert LLM response into MovieRecommendation object
        return converter.convert(response);
    }
    //=====================================================================================//

    // MapOutputConverter using PromptTemplate
    // Purpose: Converts the LLM response into a Java Map<String, Object>.
    // Useful when we want dynamic key-value data without creating a separate POJO or record.
    // Suppose we want the LLM to generate movie details based on a given movie name.

    public Map<String, Object> getMovieDetails(String movieName) {

        MapOutputConverter converter = new MapOutputConverter();

        String promptTemplateString = """
                Provide detailed information about the movie {movieName}.
                Include the movie name, release year, genre, duration,
                IMDb rating, director and a brief description.
                {format}
                """;

        // Create PromptTemplate
        PromptTemplate promptTemplate =
                new PromptTemplate(promptTemplateString);

        // Create parameter map
        Map<String, Object> params = new HashMap<>();
        params.put("movieName", movieName);
        params.put("format", converter.getFormat());

        // Create Prompt using template and parameters
        Prompt prompt = promptTemplate.create(params);

        // Send prompt to LLM
        String response = chatClient.prompt(prompt)
                .call()
                .content();

        // Convert LLM response into Map<String, Object>
        return converter.convert(response);
    }
    //=====================================================================================//
    // BeanOutputConverter with List<MovieRecommendation>
   // Converts the LLM JSON array into a List<MovieRecommendation>.
    public List<MovieRecommendation> getMovieRecommendations(String movieName) {

        // Define the expected response type as a list of MovieRecommendation objects.
        BeanOutputConverter<List<MovieRecommendation>> converter =
                new BeanOutputConverter<>(
                        new ParameterizedTypeReference<List<MovieRecommendation>>() {}
                );

        // Define the prompt template.
        String promptTemplateString = """
            Recommend 5 movies similar to {movieName}.

            For each movie, provide:
            1. Movie name
            2. Release year
            3. Genre
            4. Duration
            5. Brief description

            {format}
            """;

        // Create PromptTemplate.
        PromptTemplate promptTemplate = new PromptTemplate(promptTemplateString);

        // Pass dynamic values to the prompt template.
        Map<String, Object> params = new HashMap<>();
        params.put("movieName", movieName);
        params.put("format", converter.getFormat());

        // Create the final Prompt.
        Prompt prompt = promptTemplate.create(params);

        // Send prompt to LLM and get the response.
        String response = chatClient.prompt(prompt)
                .call()
                .content();

        // Convert JSON response into List<MovieRecommendation>.
        return converter.convert(response);
    }
}
