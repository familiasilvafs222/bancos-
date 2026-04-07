CREATE DATABASE seguradora;

USE seguradora;

CREATE TABLE clientes
(
	cd_cliente INT NOT NULL PRIMARY KEY AUTO_INCREMENT,
    nm_cliente VARCHAR(60) NOT NULL,
    ds_endereco VARCHAR(120),
    cd_cep CHAR(8)

--POSICIONAL.
INSERT INTO clientes VALUES ("João Silva", "Rua A, 100", 12345678),
INSERT INTO clientes VALUES ("Maria Oliveira", "Av B, 200", 87654321),
INSERT INTO clientes VALUES ("Pedro Santos", "Rua C, 300", 11223344),
INSERT INTO clientes VALUES ("Ana Costa", "Rua D, 400", 55667788),
INSERT INTO clientes VALUES ("Lucas Lima", "Av E, 500", 99001122);

--DECLARATIVA.
INSERT INTO clientes (nm_cliente, ds_endereco, cd_cep) VALUES 
("Carlos Reis", "Rua F, 600", 22334455),
("Julia Mendes", "Av G, 700", 66778899),
("Bruno Vaz", "Rua H, 800", 33445566),
("Carla Dias", "Rua I, 900", 77889900),
("Fernando Alvez", "Av J, 1000", 44556677);

--UPDATE.
UPDATE clientes SET nm_cliente = "João Silva Jr" WHERE cd_cliente = 1,
UPDATE clientes SET ds_endereco = "Nova Av B, 999" WHERE cd_cliente = 2,
UPDATE clientes SET cd_cep = "00000000" WHERE cd_cliente = 3;

);

CREATE TABLE carros
(
	cd_placa CHAR(7) PRIMARY KEY NOT NULL,
    ds_carro VARCHAR(30) NOT NULL,
    ds_cor VARCHAR(20) NOT NULL,
    ds_modelo VARCHAR(30) NOT NULL

--POSICIONAL.
INSERT INTO carros VALUES ("ABC1234", "Fusca", "Azul", "VW"),
INSERT INTO carros VALUES ("DEF5678", "Civic", "Preto", "Honda"),
INSERT INTO carros VALUES ("GHI9012", "Onix", "Branco", "Chevrolet"),
INSERT INTO carros VALUES ("JKL3456", "Corolla", "Prata", "Toyota"),
INSERT INTO carros VALUES ("MNO7890", "Gol", "Vermelho", "VW");

--DECLARATIVA.
INSERT INTO carros (cd_placa, ds_carro, ds_cor, ds_modelo) VALUES 
("PQR1111", "HB20", "Branco", "Hyundai"),
("STU2222", "Argo", "Cinza", "Fiat"),
("VWX3333", "Kicks", "Preto", "Nissan"),
("YZA4444", "Renegade", "Verde", "Jeep"),
("BCD5555", "Compass", "Azul", "Jeep");

--UPDATE.
UPDATE carros SET ds_cor = "Dourado" WHERE cd_placa = "ABC1234",
UPDATE carros SET ds_carro = "Civic G10" WHERE cd_placa = "DEF5678",
UPDATE carros SET ds_modelo = "Chevrolet/GM" WHERE cd_placa = "GHI9012";

);

CREATE TABLE apolices 
(
	cd_apolice INT PRIMARY KEY NOT NULL,
    ds_apolice VARCHAR(60) NOT NULL,
    dt_vigencia DATE NOT NULL,
    dt_emissao DATE NOT NULL,
    vl_apolice DECIMAL(6,2),
    fk_cd_cliente INT NOT NULL,
    fk_cd_placa CHAR(7) NOT NULL,
    CONSTRAINT FK_TB_CLIENTES FOREIGN KEY (fk_cd_cliente) REFERENCES clientes(cd_cliente),
    CONSTRAINT FK_TB_CARROS FOREIGN KEY (fk_cd_placa) REFERENCES carros(cd_placa)

--POSICIONAL.
INSERT INTO apolices VALUES (101, "Seguro Total A", 2025-12-31, 2024-01-01, 1500.00, 1, "ABC1234"),
INSERT INTO apolices VALUES (102, "Seguro Roubo B", 2025-06-30, 2024-02-15, 800.00, 2, "DEF5678"),
INSERT INTO apolices VALUES (103, "Seguro Terceiros", 2025-08-20, 2024-03-10, 500.00, 3, "GHI9012"),
INSERT INTO apolices VALUES (104, "Seguro Completo", 2025-11-15, 2024-04-05, 2000.00, 4, "JKL3456"),
INSERT INTO apolices VALUES (105, "Seguro Básico", 2025-05-10, 2024-05-01, 400.00, 5, "MNO7890");

--DECLARATIVA.
INSERT INTO apolices (cd_apolice, ds_apolice, dt_vigencia, dt_emissao, vl_apolice, fk_cd_cliente, fk_cd_placa) VALUES 
(106, "Seguro Platinum", 2026-01-01, 2024-06-01, 3000.00, 6, "PQR1111"),
(107, "Seguro Gold", 2026-02-01, 2024-07-01, 2500.00, 7, "STU2222"),
(108, "Seguro Silver", 2026-03-01, 2024-08-01, 1800.00, 8, "VWX3333"),
(109, "Seguro Bronze", 2026-04-01, 2024-09-01, 1200.00, 9, "YZA4444"),
(110, "Seguro VIP", 2026-05-01, 2024-10-01, 5000.00, 10, "BCD5555");

--UPDATE.
UPDATE apolices SET vl_apolice = 1650.00 WHERE cd_apolice = 101,
UPDATE apolices SET ds_apolice = "Seguro Renovado" WHERE cd_apolice = 102,
UPDATE apolices SET dt_vigencia = 2027-01-01 WHERE cd_apolice = 103;
);


CREATE TABLE acidentes
(
	cd_acidente INT PRIMARY KEY NOT NULL,
    ds_local VARCHAR(120) NOT NULL,
    ds_acidente VARCHAR(255) NOT NULL,
    dt_aciente DATE NOT NULL,
    hr_acidente TIME,
    fk_cd_placa CHAR(7) NOT NULL,
    CONSTRAINT FK_TB_CARROS_ACIDENTES FOREIGN KEY (fk_cd_placa) REFERENCES carros(cd_placa)

--POSICIONAL.
INSERT INTO acidentes VALUES (1, "Rua Central", "Colisão Traseira", 2024-06-01, 14:30:00, "ABC1234"),
INSERT INTO acidentes VALUES (2, "Av. Brasil", "Engavetamento", 2024-07-15, 18:15:00, "DEF5678"),
INSERT INTO acidentes VALUES (3, "Rodovia KM 10", "Saída de pista", 2024-08-20, 08:00:00, "GHI9012"),
INSERT INTO acidentes VALUES (4, "Rua das Flores", "Batida em poste", 2024-09-10, 22:45:00, "JKL3456"),
INSERT INTO acidentes VALUES (5, "Cruzamento X", "Avanço de sinal", 2024-10-05, 11:20:00, "MNO7890");

--DECLARATIVA.
INSERT INTO acidentes (cd_acidente, ds_local, ds_acidente, dt_aciente, hr_acidente, fk_cd_placa) VALUES 
(6, "Rua Norte", "Avaria leve", 2024-11-01, 09:00:00, "PQR1111"),
(7, "Av. Sul", "Queda de objeto", 2024-11-15, 13:00:00, "STU2222"),
(8, "Estacionamento Shop", "Riscado", 2024-12-01, 15:30:00, "VWX3333"),
(9, "Garagem Própria", "Batida em pilar", 2024-12-20, 19:00:00, "YZA4444"),
(10, "Rodovia Anchieta", "Pneu furado/Dano", 2025-01-05, 06:00:00, "BCD5555");

--UPDATE.
UPDATE acidentes SET ds_local = "Rua Principal", WHERE cd_acidente = 1,
UPDATE acidentes SET hr_acidente = 12:00:00, WHERE cd_acidente = 2,
UPDATE acidentes SET ds_acidente = "Sinistro Grave", WHERE cd_acidente = 3;
);

