-- SQL Initialization Script for API Test Database
-- This script creates tables for the dummy API tests

-- Create database
CREATE DATABASE IF NOT EXISTS api_test_db;
USE api_test_db;

-- Drop existing tables if they exist
DROP TABLE IF EXISTS comments;
DROP TABLE IF EXISTS posts;
DROP TABLE IF EXISTS users;

-- Create users table
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone VARCHAR(20),
    website VARCHAR(100),
    company VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create posts table
CREATE TABLE posts (
    id INT PRIMARY KEY AUTO_INCREMENT,
    userId INT NOT NULL,
    title VARCHAR(255) NOT NULL,
    body LONGTEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (userId) REFERENCES users(id) ON DELETE CASCADE
);

-- Create comments table
CREATE TABLE comments (
    id INT PRIMARY KEY AUTO_INCREMENT,
    postId INT NOT NULL,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(100) NOT NULL,
    body LONGTEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (postId) REFERENCES posts(id) ON DELETE CASCADE
);

-- Insert sample users
INSERT INTO users (name, email, phone, website, company) VALUES
('Leanne Graham', 'Bret@april.biz', '1-770-736-8031', 'hildegard.org', 'Romaguera-Crona'),
('Ervin Howell', 'Shanna@melissa.tv', '010-692-6593', 'anastasia.net', 'Deckow-Crist'),
('Clementine Bauch', 'Nathan@yesenia.net', '1-463-123-4447', 'ramiro.info', 'Romaguera-Jacobson'),
('Patricia Lebsack', 'Juliette@kory.org', '493-170-9800', 'kyla.biz', 'Robel-Corkery'),
('Chelsey Dietrich', 'Lucio_Hettinger@annie.ca', '(254)954-1289', 'demarco.info', 'Keebler LLC');

-- Insert sample posts
INSERT INTO posts (userId, title, body) VALUES
(1, 'sunt aut facere repellat provident occaecati excepturi optio reprehenderit', 'quia et suscipit suscipit recusandae consequuntur expedita et cum reprehenderit molestiae ut ut quas totam nostrum rerum est autem sunt rem eveniet architecto'),
(1, 'qui est esse', 'est rerum tempore vitae sequi sint nihil reprehenderit dolor beatae ea sequi at. Et harum qui dignissimos facilis neque quam.'),
(1, 'quia et suscipit suscipit recusandae consequuntur expedita et cum reprehenderit molestiae ut ut quas totam nostrum rerum est autem sunt rem eveniet architecto'},
(2, 'et tempora molestiae est optio neque consequatur', 'et rerum necessitatibus minus quia ex et excepturi eveniet assumenda sunt aut incidunt ut in dicta sed ut perspiciatis enim esse'},
(2, 'nesciunt iusto vel asperiores et', 'quia expedita modi sunt neque voluptates eos odit minima sit modi inventore sed cumque quasi in quas a est et quia sunt'),
(3, 'sit asperiores ipsam voluptatem quisquam est', 'deleniti praesentium facilis facere quam dolores sed et quasi maiores officiis miraculous praesentium facere a sed omnis mollitia est beatae rem sequi'),
(3, 'dicta sunt vero', 'quidem ut rerum expedita vel esse maiores officiis miraculous praesentium qui et rerum neque'),
(4, 'iure et distinctio ut aut officiis', 'et rerum necessitatibus minus quia ex et excepturi eveniet assumenda sunt aut incidunt ut'),
(4, 'ipsa repellendus fugit nihil sit', 'et praesentium facile facere quam dolores sed et quasi maiores officiis miraculous'),
(5, 'dolorem eum quae aliqua sunt aut fuga sunt in in', 'sed ut perspiciatis unde omnis iste natus error sit voluptatem accusantium doloremque laudantium');

-- Insert sample comments
INSERT INTO comments (postId, name, email, body) VALUES
(1, 'id labore ex et quam laborum', 'Eliseo@example.com', 'laudantium enim quasi est quidem magnam voluptate ipsam eos tempora quo necessitatibus dolor quam autem quasi reiciendis et nam sapiente accusantium'),
(1, 'quo vero reiciendis velit similique earum', 'Jayne_Kuhic@example.com', 'est natus enim nihil est dolore omnis voluptatem numquam et enim officiis id'),
(2, 'odio dignissimos ducimus qui blanditiis praesentium voluptatum', 'Nikita@example.com', 'quia molestiae reprehenderit quasi aspernatur aut expedita occaecati accusantium doloremque'),
(2, 'alias odio et aut natus error ut', 'Lew@example.com', 'optio ab nihil neque quia ut cc ut sunt');

-- Create indexes for performance
CREATE INDEX idx_user_email ON users(email);
CREATE INDEX idx_post_userId ON posts(userId);
CREATE INDEX idx_comment_postId ON comments(postId);
CREATE INDEX idx_comment_email ON comments(email);

-- Grant privileges
GRANT ALL PRIVILEGES ON api_test_db.* TO 'test_user'@'%' IDENTIFIED BY 'test_password';
FLUSH PRIVILEGES;

-- Verify tables were created successfully
SELECT TABLE_NAME FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_SCHEMA = 'api_test_db';

-- Show table structure
DESCRIBE users;
DESCRIBE posts;
DESCRIBE comments;

-- Show inserted data
SELECT COUNT(*) as user_count FROM users;
SELECT COUNT(*) as post_count FROM posts;
SELECT COUNT(*) as comment_count FROM comments;

