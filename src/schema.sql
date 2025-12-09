create table Product (
    id serial primary key,
    name varchar(255) not null,
    price float not null,
    creation_datetime timestamp
);

create table Product_category (
    id serial primary key,
    name varchar(100),
    product_id int,
    foreign key (product_id) references Product(id)
);



