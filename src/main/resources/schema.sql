CREATE TABLE MEMBER (
                        ID INTEGER AUTO_INCREMENT PRIMARY KEY,
                        NAME VARCHAR(128) NOT NULL,
                        EMAIL VARCHAR(256) NOT NULL UNIQUE,
                        AGE INTEGER
);

--  CREATE TABLE article (
--      id          INTEGER AUTO_INCREMENT PRIMARY KEY,
--      title       VARCHAR(256),
--      description VARCHAR(4096),
--      created     DATETIME,
--      updated     DATETIME,
--      member_id   INTEGER,
--      FOREIGN KEY (member_id) REFERENCES member (id) ON DELETE CASCADE
--  );