# Biblioteca API — mini-projeto Spring Boot

Mini-projeto para o trabalho de Fundamentos de Spring Boot. Uma API REST simples
de biblioteca, com as entidades `Autor`, `Livro`, `Categoria` e `FichaTecnica`,
ilustrando os 4 tipos de relacionamento JPA (`@ManyToOne`/`@OneToMany`,
`@ManyToMany`, `@OneToOne`).

## Como rodar no IntelliJ IDEA

1. **Abrir o projeto**: `File > Open...` e selecione a pasta `biblioteca-api`
   (a que contém o `pom.xml`). O IntelliJ reconhece o Maven automaticamente e
   baixa as dependências (ícone do Maven na lateral direita, ou aguarde o
   indexador terminar).
2. **Criar o banco no MySQL**: abra o DBeaver, conecte no seu servidor MySQL
   local e rode:
   ```sql
   CREATE DATABASE biblioteca_db CHARACTER SET utf8mb4;
   ```
   Não é necessário criar as tabelas manualmente: com
   `spring.jpa.hibernate.ddl-auto=update` (perfil `dev`), o Hibernate cria as
   tabelas sozinho na primeira vez que a aplicação sobe, a partir das
   entidades `@Entity`.
3. **Ajustar as credenciais**: edite
   `src/main/resources/application-dev.properties` com o usuário/senha do seu
   MySQL local.
4. **Rodar**: clique com o botão direito em `BibliotecaApiApplication.java` >
   `Run`. A aplicação sobe em `http://localhost:8080`.
5. **Conferir no DBeaver**: atualize a conexão — as tabelas `autores`,
   `livros`, `categorias`, `fichas_tecnicas` e `livro_categoria` (tabela de
   junção do `@ManyToMany`) devem aparecer.

## Como testar no Bruno

A pasta `bruno-collection/` já vem com uma coleção pronta (`Open Collection`
no Bruno, apontando para essa pasta). Ordem sugerida:

1. `Criar Autor` → copie o `id` retornado.
2. `Criar Categoria` → copie o `id` retornado.
3. `Criar Livro` → ajuste `autorId` e `categoriaIds` com os ids anteriores.
4. `Listar Livros`.

## Subir para o GitHub (para o link exigido no trabalho)

```bash
cd biblioteca-api
git init
git add .
git commit -m "Mini-projeto Spring Boot - trabalho"
git branch -M main
git remote add origin https://github.com/SEU_USUARIO/biblioteca-api.git
git push -u origin main
```

(Crie o repositório vazio no site do GitHub antes do `git remote add`.)

## Estrutura do projeto

```
src/main/java/com/biblioteca/api/
├── BibliotecaApiApplication.java
├── model/        (entidades JPA: Autor, Livro, Categoria, FichaTecnica)
├── repository/   (interfaces JpaRepository)
├── service/      (regras de negócio, @Transactional)
├── controller/   (endpoints REST)
├── dto/          (objetos de entrada/saída da API)
├── exception/    (exceção própria + @RestControllerAdvice)
└── config/       (bean manual com @Bean/@Configuration)
```
