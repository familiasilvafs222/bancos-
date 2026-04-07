create database game;

use game;

create table classes (
	id_classe int primary key auto_increment not null,
    nome varchar(60) not null,
    descricao varchar(100) not null
INSERT INTO classes VALUES DEFAULT, ("Guerreiro", "Especialista em combate corpo a corpo e alta resistência."),
INSERT INTO classes VALUES DEFAULT, ("Mago", "Mestre das artes arcanas e dano à distância."),
INSERT INTO classes VALUES DEFAULT, ("Arqueiro", "Atirador de elite com grande agilidade."),
INSERT INTO classes VALUES DEFAULT, ("Clérigo", "Suporte focado em cura e magias de proteção."),
INSERT INTO classes VALUES DEFAULT, ("Assassino", "Especialista em furtividade e ataques críticos.");

--DECLARATIVA.
INSERT INTO classes (nome, descricao) VALUES 
("Paladino", "Guerreiro sagrado com defesa impenetrável."),
("Necromante", "Invocador que manipula as forças da morte."),
("Druida", "Transforma-se em feras e usa o poder da natureza."),
("Monge", "Lutador ágil que utiliza energia espiritual."),
("Bardo", "Suporte que bufa aliados através da música.");

UPDATE classes SET nome = "Cavaleiro" WHERE id_classe = 1,
UPDATE classes SET descricao = "Mestre de magias explosivas." WHERE id_classe = 2,
UPDATE classes SET nome = "Ranger" WHERE id_classe = 3;

);

create table usuarios (
	id_usuario int primary key auto_increment not null,
    email varchar(255) not null unique,
    senha varchar(255) not null
INSERT INTO usuarios VALUES DEFAULT, ("admin@game.com", "senha123"),
INSERT INTO usuarios VALUES DEFAULT, ("player_um@gmail.com", "p@ssword"),
INSERT INTO usuarios VALUES DEFAULT, ("lenda_viva@outlook.com", "123456"),
INSERT INTO usuarios VALUES DEFAULT, ("pro_gamer@yahoo.com", "pro99"),
INSERT INTO usuarios VALUES DEFAULT, ("novato_01@bol.com", "abcde");

--DECLARATIVA.
INSERT INTO usuarios (email, senha) VALUES 
("leo_rpg@uol.com.br", "senha456"),
("ana_gamer@gmail.com", "ana123"),
("caçador_das_sombras@ig.com.br", "hunter77"),
("mestre_dos_magos@terra.com.br", "fireball"),
("warrior_queen@live.com", "queen1");

UPDATE usuarios SET email = "arthas_rei@game.com" WHERE id_usuario = 1,
UPDATE usuarios SET senha = "nova_senha_321" WHERE id_usuario = 2,
UPDATE usuarios SET email = "legolas_elfo@gmail.com" WHERE id_usuario = 3;

);

create table personagens (
	id_personagem int primary key auto_increment not null,
    nome_personagem varchar(60),
    fk_id_usuario int not null,
    fk_id_classe int not null,
    foreign key(fk_id_usuario) references usuarios (id_usuario),
    foreign key(fk_id_classe) references classes (id_classe)
INSERT INTO personagens VALUES DEFAULT, ("Arthas", 1, 1),
INSERT INTO personagens VALUES DEFAULT, ("Gandalf", 2, 2),
INSERT INTO personagens VALUES DEFAULT, ("Legolas", 3, 3),
INSERT INTO personagens VALUES DEFAULT, ("Mercy", 4, 4),
INSERT INTO personagens VALUES DEFAULT, ("Ezio", 5, 5);

--DECLARATIVA.
INSERT INTO personagens (nome_personagem, fk_id_usuario, fk_id_classe) VALUES 
("Uther", 6, 6),
("KelThuzad", 7, 7),
("Malfurion", 8, 8),
("Chen", 9, 9),
("Jaskier", 10, 10);

UPDATE personagens SET nome_personagem = "Rei Arthas" WHERE id_personagem = 1,
UPDATE personagens SET nome_personagem = "Gandalf Cinzento" WHERE id_personagem = 2,
UPDATE personagens SET nome_personagem = "Legolas Verdefolha" WHERE id_personagem = 3;

);


create table habilidades (
	id_habilidade int primary key auto_increment not null,
    nome_habilidade varchar(20) unique
INSERT INTO habilidades VALUES DEFAULT, ("Corte Rápido"),
INSERT INTO habilidades VALUES DEFAULT, ("Bola de Fogo"),
INSERT INTO habilidades VALUES DEFAULT, ("Chuva de Flechas"),
INSERT INTO habilidades VALUES DEFAULT, ("Luz Sagrada"),
INSERT INTO habilidades VALUES DEFAULT, ("Passo Furtivo");

--DECLARATIVA.
INSERT INTO habilidades (nome_habilidade) VALUES 
("Escudo Divino"),
("Levantar Mortos"),
("Forma de Urso"),
("Punho de Ferro"),
("Canção de Ninar");

UPDATE habilidades SET nome_habilidade = "Corte Mortal" WHERE id_habilidade = 1,
UPDATE habilidades SET nome_habilidade = "Explosão Arcana" WHERE id_habilidade = 2,
UPDATE habilidades SET nome_habilidade = "Tiro Preciso" WHERE id_habilidade = 3;

);

-- forma que os ORM's resolvem
create table ClassesHabilidades (
	id_classesHabilidades int primary key auto_increment not null,
	fk_id_classe int not null,
    fk_id_habilidade int not null,
	foreign key(fk_id_classe) references classes (id_classe),
	foreign key(fk_id_habilidade) references habilidades (id_habilidade)
);

-- forma que os DBA's resolvem
create table ClassesHabilidades (
	fk_id_classe int not null,
    fk_id_habilidade int not null,
    CONSTRAINT PK_TB_CLASSES_HABILIDADES PRIMARY KEY(fk_id_classe, fk_id_habilidade),
	foreign key(fk_id_classe) references classes (id_classe),
	foreign key(fk_id_habilidade) references habilidades (id_habilidade)
INSERT INTO ClassesHabilidades VALUES (1, 1),
INSERT INTO ClassesHabilidades VALUES (2, 2),
INSERT INTO ClassesHabilidades VALUES (3, 3),
INSERT INTO ClassesHabilidades VALUES (4, 4),
INSERT INTO ClassesHabilidades VALUES (5, 5);

--DECLARATIVA.
INSERT INTO ClassesHabilidades (fk_id_classe, fk_id_habilidade) VALUES 
(6, 6), (7, 7), (8, 8), (9, 9), (10, 10);

UPDATE ClassesHabilidades SET fk_id_habilidade = 2 WHERE fk_id_classe = 1 AND fk_id_habilidade = 1,
UPDATE ClassesHabilidades SET fk_id_habilidade = 1 WHERE fk_id_classe = 2 AND fk_id_habilidade = 2,
UPDATE ClassesHabilidades SET fk_id_habilidade = 4 WHERE fk_id_classe = 3 AND fk_id_habilidade = 3;


DELETE FROM ClassesHabilidades WHERE fk_id_classe IN (8, 9, 10),
DELETE FROM personagens WHERE id_personagem IN (8, 9, 10);


DELETE FROM classes WHERE id_classe IN (8, 9, 10),
DELETE FROM usuarios WHERE id_usuario IN (8, 9, 10),
DELETE FROM habilidades WHERE id_habilidade IN (8, 9, 10);

);
















