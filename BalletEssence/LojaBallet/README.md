Ballet Essence - Loja Virtual 🩰
Este é um projeto de aplicação web full-stack desenvolvido como parte de um trabalho prático, simulando um sistema de gestão de produtos (CRUD) para uma loja de ballet fictícia, a "Ballet Essence".

A aplicação foi construída utilizando Spring Boot para o backend, Thymeleaf para o frontend (views), Spring Data JPA para a persistência de dados e Bootstrap para o design responsivo.

Funcionalidades Principais
Gestão de Produtos (CRUD):

Create: Cadastrar novos produtos no estoque.

Read: Listar todos os produtos cadastrados em uma tabela.

Update: Editar as informações (preço, quantidade) de um produto existente.

Delete: Excluir um produto do banco de dados.

Formulário Inteligente de Cadastro:

Um dropdown pesquisável (com Select2) para selecionar um produto de uma lista pré-definida.

Preenchimento automático do campo "Descrição (Material)" com base no produto selecionado.

Campo de descrição "somente leitura" (readonly) para evitar alterações manuais.

Simulação de Pedido:

Integração com API Externa (ViaCEP): O usuário pode digitar um CEP para simular uma entrega.

Cálculo de Frete (Simulado): Com base no estado (UF) retornado pelo ViaCEP, o sistema aplica uma regra de negócio simples para calcular o valor do frete.

Cálculo de Valor Total: A página soma o valor total de todos os produtos em estoque (Preço * Quantidade) e adiciona o valor do frete simulado, exibindo o "Valor Total do Pedido".

Finalização de Pedido (Simulada):

Um botão "Finalizar Pedido" que exibe um alerta (JavaScript) com uma mensagem de agradecimento e o valor final da compra.

Ao confirmar, a página é "limpa" (recarregada), ficando pronta para um novo pedido.

Design Personalizado:

Uso de Bootstrap 5 para um layout limpo e responsivo.

Uma paleta de cores customizada em tons de rosa para combinar com a identidade visual da "Ballet Essence".

Tecnologias Utilizadas
Backend:

Java 17

Spring Boot 3 (com spring-boot-starter-web)

Spring Data JPA (com spring-boot-starter-data-jpa)

Maven (Gerenciador de dependências)

Frontend:

Thymeleaf (com spring-boot-starter-thymeleaf)

HTML 5

Bootstrap 5 (para layout e componentes)

CSS 3 (para personalização de cores)

JavaScript (ES6) (para alertas e preenchimento automático)

jQuery (dependência para o Select2)

Select2 (para o dropdown pesquisável)

Banco de Dados:

H2 Database (Banco de dados em memória para desenvolvimento)

APIs:

ViaCEP (API pública para consulta de CEP)