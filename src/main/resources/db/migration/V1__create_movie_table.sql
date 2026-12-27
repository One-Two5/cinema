CREATE TABLE movie (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    title VARCHAR(255) NOT NULL ,
    description TEXT,
    duration INTEGER NOT NULL CHECK ( duration > 0 )
);