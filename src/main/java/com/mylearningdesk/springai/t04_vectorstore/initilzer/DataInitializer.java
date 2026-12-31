package com.mylearningdesk.springai.t04_vectorstore.initilzer;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer {

    @Autowired
    // @Qualifier("simpleVectorStore")
    // @Qualifier("vectorStore") // Injects the auto-configured PGVectorStore bean.
    // Spring AI automatically creates this VectorStore bean when the
    // spring-ai-pgvector-store dependency is included and PGVector is configured.
    // PGVectorStore uses PostgreSQL to persist documents, embeddings and metadata.
    // We use the same VectorStore bean for both inserting documents and performing
    // similarity searches, ensuring data is stored and retrieved from PostgreSQL.

    //@Configuration
    //public class VectorStoreConfig {
    //
    //    @Bean("pgVectorStore")
    //    public VectorStore pgVectorStore(...) {
    //        return ...;
    //    }
    //
    //    @Bean("redisVectorStore")
    //    public VectorStore redisVectorStore(...) {
    //        return ...;
    //    }
    //
    //    @Bean("simpleVectorStore")
    //    public VectorStore simpleVectorStore(...) {
    //        return ...;
    //    }
    //}

    @Qualifier("redisVectorStore") // Injects the RedisVectorStore bean.
    // Spring AI automatically creates this VectorStore bean when the
    // spring-ai-redis-store dependency is included and Redis is configured.
    // RedisVectorStore uses Redis to persist documents, embeddings and metadata.
    private VectorStore vectorStore;



    @PostConstruct
    public void initializeData() {

        // Read product information from the text file
        TextReader reader = new TextReader(
                new ClassPathResource("data/product_details_semantic_search_100.txt")
        );

        // Split the loaded text into smaller chunks
        // Suppose your product catalogue contains 100 products and thousands of words.
        // Instead of processing all the text as one large piece,
        // we divide it into smaller chunks.
        // This process is called chunking.

        // If we wanted default chunk size, we can use the default constructor:
        // default values will be

        // TokenTextSplitter splitter = new TokenTextSplitter();

        // Parameter	            Default	         Meaning
        // chunkSize	            800 tokens	     Target maximum size of each chunk
        // minChunkSizeChars	    350 characters   Minimum character length used when looking for a suitable punctuation boundary
        // minChunkLengthToEmbed	5 characters	 Minimum chunk length to include in output
        // maxNumChunks	            10,000	         Maximum number of chunks generated
        // keepSeparator	        true	         Whether to retain separators such as newlines
        // punctuationMarks	        ., ?, !, \n	     Characters used to find suitable splitting points

        //- 100 – Target chunk size of 100 tokens.
        //- 50 – Minimum chunk size in characters used for finding split boundaries.
        //- 15 – Minimum chunk length in characters for embedding.
        //- 1000 – Maximum number of chunks (and therefore output Documents).
        //- false – Do not retain the separator when splitting.
        TokenTextSplitter splitter = new TokenTextSplitter(100, 50, 15, 1000, false);

        //These are punctuation marks used as splitting separators, not just punctuation being added to the text. .withPunctuationMarks(List.of('.', '?', '!', '\n'))
        // If we want to customize the punctuation marks used for splitting,
        // we can use the builder pattern to create a TokenTextSplitter instance.
        //        TokenTextSplitter splitter = TokenTextSplitter.builder()
        //        .withChunkSize(500)
        //        .withMinChunkSizeChars(30)
        //        .withMinChunkLengthToEmbed(5)
        //        .withMaxNumChunks(500)
        //        .withKeepSeparator(true)
        //        .withPunctuationMarks(List.of('.', '?', '!', '\n'))
        //        .build();

        // Convert the text chunks into Spring AI Document objects
        // Instead of creating and adding each Document one by one,
        // we load the data from the resource file and split it automatically.

        // Example of creating Documents manually:
        // Document document1 = new Document("Wireless headphones...");
        // Document document2 = new Document("Smart watch...");
        // Document document3 = new Document("Bluetooth speaker...");

        // To add a single Document:
        // Document document = new Document("Wireless headphones...");
        // vectorStore.add(List.of(document));

        // Split the loaded text into multiple Document objects
        List<Document> documents = splitter.split(reader.get());

        // Generate embeddings and store all Documents in the Vector Store
        vectorStore.add(documents);

        // Example of how text is converted into a numerical vector:
        // Wireless Bluetooth headphones
        //             |
        //             v
        // [0.23, 0.45, 0.12, 0.87, ...]
        //             |
        //             v
        //        Vector Store
        //===================================================================
    }
}
