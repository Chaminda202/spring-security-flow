-- create tables
CREATE TABLE role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE user_role (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES user(id) ON DELETE CASCADE,
    CONSTRAINT fk_role FOREIGN KEY (role_id) REFERENCES role(id) ON DELETE CASCADE
);

-- insert roles
INSERT INTO role (name) VALUES ('ROLE_USER'), ('ROLE_ADMIN');

-- inset admin user to user table
INSERT INTO user (username, password, email) VALUES ('admin',
'$2a$10$mRyi/QHRjYYIjN6fzyR4c.F4jQ0jPrURVyRPlsbkWXOORN.kA8M3e',
'admin@example.com'
);

-- insert admin meta data to user_role table
INSERT INTO user_role (user_id, role_id)
SELECT u.id, r.id FROM user u, role r WHERE u.username='admin' AND r.name='ROLE_ADMIN';