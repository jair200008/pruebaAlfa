create database alfa;
use alfa;

create table usuarios(
id bigint not null auto_increment  primary key,
nombre varchar(50),
email varchar(150),
password_user varchar(50)
);
create table membresias(
id bigint not null auto_increment primary key,
user_id bigint,
tipo varchar(20),
estado boolean,
fecha_inicio datetime,
constraint fk_membresia_usuario
	foreign key (user_id) references usuarios(id)
);