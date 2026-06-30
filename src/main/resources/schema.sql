DROP TABLE IF EXISTS novels, details, emotes, emote_data;
DROP TABLE IF EXISTS authentications;
DROP TYPE IF EXISTS role;

CREATE TABLE novels(
	id serial PRIMARY KEY,
	title varchar(20) NOT NULL,
	named varchar(10),
	main varchar(255) NOT NULL,
	create_date timestamp without time zone,
	updated timestamp without time zone,
	pass varchar(10),
	monopory boolean
	
);

CREATE TABLE details(
	id serial PRIMARY KEY,
	novels_id serial,
	named varchar(10),
	txt text,
	create_date timestamp without time zone,
	updated timestamp without time zone,
	pass varchar(10),
	FOREIGN KEY(novels_id) REFERENCES novels(id) ON DELETE CASCADE
);

CREATE TABLE emotes(
	id serial NOT NULL,
	emote serial  NOT NULL,
	cnt serial NOT NULL,
	FOREIGN KEY(id) REFERENCES details(id) ON DELETE CASCADE
);

CREATE TABLE emote_data(
	id serial PRIMARY KEY,
	name varchar(10) NOT NULL
--	FOREIGN KEY(id) REFERENCES emotes(emote)
);


-- 権限用 ENUM
CREATE TYPE role AS ENUM ('ADMIN','USER');

-- 認証用テーブル
CREATE TABLE authentications (
	username VARCHAR(50) PRIMARY KEY,
	password VARCHAR(255) NOT NULL,
	authority role NOT NULL
);