# Sistema de Gestão de Estoque - Eletrônica

Este é um sistema desktop full-stack desenvolvido em Java para o gerenciamento de componentes eletrônicos de uma bancada de engenharia (Resistores e Capacitores). O projeto foi construído para aplicar conceitos avançados de Programação Orientada a Objetos (POO), arquitetura MVC e persistência de dados.

## 🛠️ Tecnologias Utilizadas
* **Java SE:** Lógica de negócio, herança e polimorfismo.
* **Java Swing:** Interface Gráfica de Usuário (GUI) customizada.
* **Banco de Dados H2:** Banco de dados relacional embutido (SQL).
* **Padrão DAO (Data Access Object):** Separação limpa da lógica de acesso a dados.

## ✨ Funcionalidades Principais
* **Cadastro Dinâmico:** A interface se adapta automaticamente aos atributos específicos de cada tipo de componente (ex: Ohms para resistores, Farads para capacitores).
* **Controle de Estoque e Patrimônio:** Entrada e saída de itens com cálculo financeiro automático do valor total em estoque.
* **Rastreabilidade (Audit Log):** Histórico completo de movimentações no banco de dados, com registro de data, quantidade e motivo da baixa/entrada.
* **Busca Inteligente:** Filtragem em tempo real utilizando SQL dinâmico (`LIKE`).
* **Alertas Visuais:** Tabela com renderização condicional, destacando itens com estoque crítico (vermelho) ou em nível de atenção (amarelo).

## 🤖 Nota sobre o Desenvolvimento
Este projeto foi desenvolvido como um laboratório prático. Atuei como arquiteto do sistema e utilizei IA (Gemini) como assistente de codificação (Pair Programming). A IA foi utilizada para acelerar a digitação da interface gráfica (Swing) e do boilerplate SQL, enquanto foquei na definição de requisitos, arquitetura de classes, modelagem relacional de dados e integração das regras de negócio.
