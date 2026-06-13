create database temp;

CREATE DATABASE TEM2 ;

DROP DATABASE temp;

DROP DATABASE AWS;

DROP DATABASE temp1;

DROP DATABASE if exists temp2;

create database college;

create database if not exists college ;

USE college ;

CREATE TABLE student(
	id int primary key , 
    name varchar (50) , 
    age int not null
);

insert into student 
values
(1 , "Aman" , 26),
(2 , "Sradha" , 26);

select * from student ;

SHOW DATABASES;

SHOW TABLES ;










