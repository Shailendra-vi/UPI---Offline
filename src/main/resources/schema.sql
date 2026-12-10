Create table if not exists accounts (
    id serial primary key,
    vpa varchar(255) unique not null,
    account_holder_name varchar(255) not null,
    balance decimal(15, 2) not null
);

