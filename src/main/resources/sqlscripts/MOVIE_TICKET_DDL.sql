CREATE TABLE public.movies (
  id bigint NOT NULL,
  certificate_rating character varying(4) NULL,
  description text NULL,
  duration_minutes integer NULL,
  genre character varying(255) NOT NULL,
  language character varying(255) NOT NULL,
  poster_url character varying(255) NULL,
  rating double precision NULL,
  release_date date NULL,
  title character varying(255) NOT NULL
);

ALTER TABLE public.movies ADD CONSTRAINT movies_pkey PRIMARY KEY (id);


CREATE TABLE public.shows (
  id bigint NOT NULL,
  available_seats integer NOT NULL,
  base_price double precision NOT NULL,
  end_time time(6) without time zone NOT NULL,
  screen_name character varying(255) NULL,
  show_date date NOT NULL,
  start_time time(6) without time zone NOT NULL,
  status character varying(255) NOT NULL,
  total_seats integer NOT NULL,
  movie_id bigint NOT NULL,
  theatre_id bigint NOT NULL
);

ALTER TABLE public.shows ADD CONSTRAINT shows_pkey PRIMARY KEY (id);

