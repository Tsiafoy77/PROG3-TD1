create database product_management_db;
create user product_manager_user with password '123456';
grant all privileges on DATABASE product_management_db to product_manager_user;
