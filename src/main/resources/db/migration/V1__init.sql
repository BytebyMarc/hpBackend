create table users (
                       id uuid primary key,
                       email varchar(255) not null unique,
                       password_hash varchar(100),
                       email_verified boolean not null default false,
                       created_at timestamptz not null,
                       updated_at timestamptz not null
);

create type auth_provider as enum ('GOOGLE', 'APPLE', 'FACEBOOK');

create table external_identities (
                                     id uuid primary key,
                                     user_id uuid not null references users(id) on delete cascade,
                                     provider auth_provider not null,
                                     provider_user_id varchar(255) not null,
                                     created_at timestamptz not null,
                                     unique (provider, provider_user_id)
);
