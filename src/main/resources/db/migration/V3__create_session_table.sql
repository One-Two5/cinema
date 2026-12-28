CREATE TABLE session (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    movie_id uuid NOT NULL REFERENCES movie(id),
    hall_id uuid NOT NULL REFERENCES hall(id),
    start_time TIMESTAMP NOT NULL
);
