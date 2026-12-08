<img width="404" height="745" alt="image" src="https://github.com/user-attachments/assets/4018d323-9e42-4e0d-b5f2-848f551bca48" />
<img width="1040" height="733" alt="image" src="https://github.com/user-attachments/assets/262318e3-4ad5-47e6-b110-f19fe314a938" />
<img width="1467" height="379" alt="image" src="https://github.com/user-attachments/assets/3aa8d0a2-05fd-4a66-afdf-c7852b83ece4" />

<img width="939" height="540" alt="image" src="https://github.com/user-attachments/assets/b964d4c3-50bf-4fec-9f22-62937c0223f1" />
<img width="939" height="540" alt="image" src="https://github.com/user-attachments/assets/645063c5-4117-48bf-8429-66e0d8b6c6b7" 
  <img width="1637" height="452" alt="image" src="https://github.com/user-attachments/assets/ad19cddf-ce1a-4eec-a8ae-28c433b5d94f" />
  <img width="1028" height="463" alt="image" src="https://github.com/user-attachments/assets/a94830d1-3592-40bb-9f3c-27397f4ac1ff" />
  
Conceitos de POO
Encapsulamento: Os atributos da classe Robo são privados, sendo acessados pelos getters e alterados por métodos específicos, respeitando as regras do sistema.

Herança: As três subclasses herdam os atributos e métodos da classe Robo, evitando a repetição de código.

Polimorfismo: Cada tipo de robô possui seu próprio comportamento durante o combate, utilizando os métodos calcularAtaque() e reduzirDano().

Abstração: A classe Robo é abstrata, pois serve como base para a criação dos três tipos de participantes.

Reconstrução das subclasses: O RoboDAO identifica o tipo do robô armazenado no banco, cria a subclasse correspondente e recupera seus atributos através do método restaurarEstado().

Consistência dos dados: Foi utilizado o commit() para confirmar as atualizações e o rollback() para desfazê-las caso ocorra algum erro. A cada operação do menu, os dados são consultados novamente no banco, evitando diferenças entre os objetos e os registros armazenados.

Foi realizada uma tentativa de cadastro utilizando o código 1010, que já pertencia a um participante. O sistema identificou a duplicidade e recusou o cadastro, evitando registros com o mesmo código
<img width="361" height="59" alt="Captura de tela 2026-12-07 210309" src="https://github.com/user-attachments/assets/1cbf43a2-30d3-40a8-aed6-920a907cf323" />


Foi realizado um combate entre Carlitos (Ofensivo) e gordao (Defensivo). Após cinco rodadas, o robô defensivo venceu com 80 de energia, enquanto o ofensivo terminou com 65. O vencedor recebeu três pontos e os indicadores dos participantes foram atualizados pelo sistema.
<img width="560" height="388" alt="Captura de tela 2026-12-07 210354" src="https://github.com/user-attachments/assets/5021b6eb-2ae6-49f6-8e6d-58a55baca7ca" />


Foi realizada a recuperação de 20 unidades de energia do robô de código 1212. A operação foi aceita, aumentando sua energia de 80 para 100 e reduzindo sua pontuação de 3 para 1
<img width="503" height="71" alt="Captura de tela 2026-12-07 210432" src="https://github.com/user-attachments/assets/13e72ac0-2b34-49de-8b46-cd3d9a464065" />

Após encerrar e reabrir o programa, foi realizada uma consulta dos participantes. Todos os robôs mantiveram seus atributos, tipos, energia, pontuação e histórico de resultados, comprovando a persistência dos dados entre execuções.
<img width="1212" height="66" alt="Captura de tela 2026-12-07 210532" src="https://github.com/user-attachments/assets/a0c36927-0160-4ff3-94d3-0d2b4b9aa9eb" />

Foi realizada uma rodada geral com três participantes. O sistema organizou os confrontos conforme a classificação, resultando na vitória do robô gordao. Como Carlitos ficou sem adversário, recebeu um ponto de folga após a conclusão do combate.
<img width="595" height="456" alt="Captura de tela 2026-12-07 210608" src="https://github.com/user-attachments/assets/b0ba0d1d-71c9-47ed-8c4e-a72895c51b22" />


Foi cadastrado um participante exclusivamente para testar a exclusão. Como o robô não possuía nenhum combate registrado, o sistema permitiu sua remoção do banco de dados.
<img width="489" height="96" alt="Captura de tela 2026-12-07 210704" src="https://github.com/user-attachments/assets/7cf51de1-3a3d-4879-8c88-5ed6ad5bd1ea" />

Foi realizada uma tentativa de exclusão do participante de código 1010. Como o robô já havia participado de um combate, o sistema recusou a operação, preservando seu histórico no banco de dados.
<img width="412" height="59" alt="Captura de tela 2026-12-07 210739" src="https://github.com/user-attachments/assets/8997e774-464f-4609-a68d-224d623fae28" />


Foi simulada uma falha durante a atualização de um combate, após a execução do primeiro UPDATE e antes da confirmação da transação. O sistema executou o rollback, desfazendo a alteração realizada. Ao consultar novamente o banco de dados, foi possível verificar que os atributos dos participantes permaneceram inalterados, garantindo a integridade dos dados.
<img width="573" height="395" alt="Captura de tela 2026-12-07 211633" src="https://github.com/user-attachments/assets/638ca7b0-f2b3-4dd6-876a-333681cc3e51" />

Inserir print do MySQL com os três participantes cadastrados.
<img width="851" height="93" alt="Captura de tela 2026-12-07 211543" src="https://github.com/user-attachments/assets/31e29cdc-f91b-4213-bfd1-1ad3544c1174" />


Encapsulamento: Mantive os atributos da classe Robo como privados, utilizando os getters para acessar as informações e métodos específicos para alterar seus valores, respeitando as regras do sistema.

Reconstrução das subclasses: O RoboDAO utiliza a coluna tipo do banco de dados para identificar qual subclasse deve ser criada. Após isso, o método restaurarEstado() recupera os valores armazenados, mantendo o histórico e o comportamento de cada robô.

Consistência dos dados: Utilizei transações para garantir que os dois participantes de um combate sejam atualizados em conjunto. O commit() confirma as alterações, enquanto o rollback() desfaz a atualização em caso de falha. A cada nova operação, os dados são consultados novamente no banco, evitando diferenças entre os objetos em memória e os registros armazenados.







