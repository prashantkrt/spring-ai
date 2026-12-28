-- ==========================================================
-- IMPORTANT: Application Initialization Behaviour
-- ==========================================================
-- If below is not configured, Spring Boot will NOT execute schema.sql by default for external databases like PostgreSQL.
--   spring:
--     sql:
--       init:
--         mode: always
--  but we don't need it since we are using Spring AI PGVectorStore which initializes the required schema and vector_store table automatically when the application starts.
--  by using the following property in application.yml:
--  spring.ai.vectorstore.pgvector.initialize-schema: true
-- spring:
--   ai:
--     vectorstore:
--       pgvector:
--         initialize-schema: true
--         table-name: vector_store
--         dimensions: 1536
-- In our current application.yml configuration, we have:
-- spring.ai.vectorstore.pgvector.initialize-schema: true
--
-- This means Spring AI initializes the PGVector schema and
-- vector_store table when the application starts.
--
-- We have NOT configured:
--
-- spring.sql.init.mode: always
--
-- Therefore, since we are using PostgreSQL (an external database),
-- Spring Boot will NOT execute schema.sql by default.
--
-- If we add spring.sql.init.mode: always to application.yml,
-- Spring Boot will also execute schema.sql during application startup.
--
-- In that case, both initialization mechanisms will run:
--
-- 1. products table  -> Created by Spring Boot through schema.sql.
-- 2. vector_store    -> Initialized by Spring AI PGVector.
--
-- Both tables can exist independently in the same PostgreSQL database.

-- ==========================================================
-- 1. Enable PostgreSQL Vector Extension
-- ==========================================================

-- Spring AI PGVectorStore requires the PostgreSQL vector extension
-- to store embeddings and perform similarity searches.
--
-- We have configured the following property in application.yml:
--
-- spring.ai.vectorstore.pgvector.initialize-schema: true
--
-- Spring AI initializes the required PGVector schema, including
-- the vector_store table, when the application starts.
--
-- The PostgreSQL vector extension must also be available in the database.
-- Depending on the Spring AI version and database permissions,
-- the extension may be created during PGVector schema initialization.
--
-- Therefore, check whether the extension is already available before
-- executing this statement manually.
--
-- This statement is shown here as an example of manual initialization.

CREATE EXTENSION IF NOT EXISTS vector;


-- ==========================================================
-- 2. Sample Products Table
-- ==========================================================

-- This is an example of creating a normal PostgreSQL relational table.
--
-- Spring Boot automatically executes schema.sql during startup
-- when SQL script initialization is enabled using:
--
-- spring.sql.init.mode: always
--
-- This table is different from the vector_store table managed by Spring AI.
--
-- IF NOT EXISTS:
--   - If the products table does not exist, PostgreSQL creates it.
--   - If the products table already exists, creation is skipped.
--   - Existing table structure and data are not modified.

CREATE TABLE IF NOT EXISTS products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255),
    description TEXT,
    price DECIMAL(10, 2)
);


-- ==========================================================
-- 3. Related application.yml Configuration
-- ==========================================================

-- spring:
--   sql:
--     init:
--       mode: always
--       # Tells Spring Boot to execute schema.sql and data.sql
--       # during application startup.
--       # 'always' enables SQL initialization for external databases
--       # such as PostgreSQL, not just embedded databases.
--
--   ai:
--     vectorstore:
--       pgvector:
--         initialize-schema: true
--         # Tells Spring AI PGVectorStore to initialize the
--         # required PGVector schema, including the vector_store table.
--         # This is independent of Spring Boot's schema.sql initialization.
--
--         table-name: vector_store
--         # Defines the name of the table used by PGVectorStore.
--         # Default table name is vector_store.
--
--         dimensions: 1536
--         # Defines the number of dimensions in each embedding vector.
--         # Must match the dimensions returned by the embedding model.


-- ==========================================================
-- 4. Tables Created During Application Initialization
-- ==========================================================

-- Table       : products
-- Created by  : Spring Boot executes schema.sql
-- Purpose     : Stores normal relational product information.
-- Result      : Created if it does not already exist.
--
-- Table       : vector_store
-- Created by  : Spring AI PGVector initialization
-- Purpose     : Stores document content, embeddings and metadata
--               for semantic search.
-- Result      : Created if it does not already exist.


-- ==========================================================
-- 5. Important Distinctions
-- ==========================================================

-- 1. spring.sql.init.mode: always
--    Does not prevent Spring AI PGVector initialization.
--    It enables Spring Boot SQL script execution.
--
-- 2. spring.ai.vectorstore.pgvector.initialize-schema: true
--    Enables PGVector schema initialization.
--
-- 3. schema.sql does not create the vector_store table unless
--    you explicitly add SQL for that table.
--
-- 4. IF NOT EXISTS prevents duplicate table creation.
--    It does not update an existing table's structure.
--
-- 5. Both products and vector_store can exist in the same
--    PostgreSQL database as separate tables.
