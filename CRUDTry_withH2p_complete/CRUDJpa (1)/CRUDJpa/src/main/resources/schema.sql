create table product(
id bigint not null,
name varchar(255) not null,
description varchar(255) not null,
quantity int not null,
primary key(id)
);

insert into product(id, name, description,quantity) values(1,'Mobile','New Oppo Mobiles',300);
insert into product(id, name, description,quantity) values(2,'AC','Samsung ACs',100);
insert into product(id, name, description,quantity) values(3,'Lappy','Gaming Laptop',50);