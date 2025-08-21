-- Migração inicial / exemplo (ajuste para seu domínio real)
create table if not exists account (
  id bigserial primary key,
  number varchar(32) not null,
  agency varchar(16) not null,
  balance numeric(18,2) not null default 0,
  limit_value numeric(18,2) not null default 0
);

create table if not exists card (
  id bigserial primary key,
  number varchar(32) not null,
  limit_value numeric(18,2) not null default 0
);

create table if not exists app_user (
  id bigserial primary key,
  name varchar(150) not null,
  account_id bigint references account(id),
  card_id bigint references card(id)
);

create table if not exists feature (
  id bigserial primary key,
  icon varchar(128) not null,
  description varchar(255) not null,
  user_id bigint references app_user(id)
);

create table if not exists news (
  id bigserial primary key,
  icon varchar(128) not null,
  description varchar(255) not null,
  user_id bigint references app_user(id)
);
