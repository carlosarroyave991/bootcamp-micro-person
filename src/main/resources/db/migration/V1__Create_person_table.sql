CREATE TABLE IF NOT EXISTS public.person (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(90) UNIQUE NOT NULL,
    password VARCHAR(250) NOT NULL,
    user_role VARCHAR(50) NOT NULL,
    age INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS public.bootcamp_person(
    id BIGSERIAL PRIMARY KEY,
    id_person BIGINT NOT NULL,
    id_bootcamp BIGINT NOT NULL,
    FOREIGN KEY (id_person) REFERENCES public.person(id) ON DELETE CASCADE
);