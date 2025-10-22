# Projeto-Colecoes-POO
Trabalho de POO: Projeto de Coleções 
- Luna Mendes 
- Marina Fonseca


//Descrição do Projeto

- O programa gerencia estudantes, disciplinas e notas usando os conceitos de Programação Orientada a Objetos (POO) e coleções Java. 
- Ele permite cadastrar alunos, evitar duplicatas de disciplinas, associar notas a cada matrícula e gerar relatórios com médias e ranking de desempenho. 
- No final da execução, todas as informações são salvas automaticamente no arquivo output.txt.

//Justificativa das escolhas de coleções

- List (ArrayList) → Foi utilizada para armazenar e ordenar estudantes, pois mantém a ordem de inserção e permite acesso por índice.
- Set (LinkedHashSet) → Foi usada para gerenciar disciplinas, garantindo que não haja duplicatas e mantendo a ordem de inserção. 
- Map (HashMap) → Foi utilizada para associar cada estudante às suas notas e disciplinas, permitindo busca rápida por chave individual (id do aluno).

//Como executar o programa

- Abra o projeto no IntelliJ IDEA ou em outro ambiente Java. 
- Compile todos os arquivos dentro da pasta src. 
- Execute a classe Main.
- O programa exibirá os resultados no console e criará o arquivo output.txt na pasta raiz do projeto, contendo o mesmo conteúdo formatado.

//Desafios encontrados

- Implementação das coleções de forma correta e legível.
- Implementação dos métodos equals() e hashCode(), de forma que evitasse a repetição e garantisse a comparação entre objetos.
- Implementação de ArrayList.