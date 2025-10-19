☕ Gerenciamento Bancário em Java (gerenciaBanco)
Este é um projeto acadêmico desenvolvido para a disciplina de Linguagem de Programação, com o objetivo de aplicar e consolidar os conceitos fundamentais da Programação Orientada a Objetos (POO).

A aplicação consiste em um sistema de gerenciamento bancário simples, executado via linha de comando, que permite a um usuário criar uma conta e realizar operações básicas.

✨ Funcionalidades
Cadastro Inicial do Cliente: Coleta de Nome, Sobrenome e CPF para a criação da conta.

Menu de Operações Interativo: Um menu claro que guia o usuário através das funcionalidades disponíveis.

Consulta de Saldo: Exibe o saldo atual da conta a qualquer momento.

Realização de Depósitos: Permite ao usuário adicionar fundos à sua conta, com validação de valores positivos.

Realização de Saques: Permite ao usuário retirar fundos, com validação de saldo suficiente.

Loop de Execução: O sistema permanece ativo, permitindo múltiplas operações até que o usuário escolha a opção de sair.

🛠️ Tecnologias Utilizadas
Linguagem: Java (JDK 11 ou superior)

IDE: Apache NetBeans

Build Tool: Apache Maven

🚀 Como Executar o Projeto
Para executar esta aplicação, você precisará ter o Java JDK e a IDE NetBeans devidamente instalados e configurados.

Clonar o Repositório (ou descompactar o projeto em uma pasta).

Bash
git clone git@github.com:Levi-Lima-Dev/Portifolio-Orientado-Objetos-Java.git
Abrir o Projeto no NetBeans:

Abra a IDE NetBeans.

Vá em File > Open Project...

Navegue até a pasta onde o projeto foi clonado/descompactado e selecione-a. O NetBeans reconhecerá a estrutura do projeto Maven.

Executar a Aplicação:

No painel de projetos à esquerda, navegue até Source Packages > com.meuprojetobanco.

Clique com o botão direito no arquivo GerenciaBanco.java.

Selecione a opção Run File.

A aplicação será iniciada no console de saída (Output) do NetBeans.

🏗️ Estrutura do Projeto e Lógica OO
O projeto foi estruturado seguindo os princípios da Programação Orientada a Objetos para separar responsabilidades e organizar o código de forma clara.

src/main/java/com/meuprojetobanco/
├── GerenciaBanco.java    // Classe Principal (Controladora)
└── ContaBancaria.java    // Classe-Modelo (Objeto de Negócio)
GerenciaBanco.java: É a classe principal que contém o método main(). Ela é responsável por toda a interação com o usuário, como a exibição do menu, a captura de entradas (via Scanner) e o controle do fluxo da aplicação (usando do...while e switch...case).

ContaBancaria.java: É a classe que representa o objeto de negócio. Ela contém os atributos (dados da conta) e os métodos (operações bancárias). Toda a lógica de negócio, como validar um saque ou atualizar o saldo, está encapsulada nesta classe.

🎓 Conceitos de POO Aplicados
Classe e Objeto:

ContaBancaria é a classe (o molde).

minhaConta (criado dentro do main) é o objeto (a instância concreta da classe).

Encapsulamento:

Os atributos da classe ContaBancaria (nome, cpf, saldo) são declarados como private. Isso garante que eles só possam ser acessados e modificados pelos métodos públicos da própria classe (depositar(), sacar()), protegendo a integridade dos dados.

Atributos:

Representam o estado do objeto: nome, sobrenome, cpf, saldo.

Métodos:

Representam o comportamento do objeto: consultarSaldo(), depositar(), sacar().

Construtor:

O método public ContaBancaria(String nome, ...) é o construtor, responsável por inicializar o objeto com os dados fornecidos pelo usuário no momento da sua criação.

