

# Product Backlog — Batalha Naval Online (PaperGames.io)

## Link do vídeo de demonstração: https://youtu.be/mGVJnXoR8sI

## Membros do Grupo

| Nome | Número de Aluno | GitHub |
| :--- | :---: | :--- |
| Dragos Ariton | 113183 | LETI-113183 |
| Jorge Fernandes | 122626 | LETI122626 |
| Tiago Vaz | 123856 | LETI-123856 |
| Inês Aleixo | 129818 | LETI-129818 |

## 1. Jogo Principal (Batalha Naval)

1. **Aceder ao jogo de Batalha Naval** (`/en/`, `/en/battleship`)
* **User Story:** Como utilizador, quero navegar da página inicial até à página da Batalha Naval, para poder iniciar uma sessão de jogo.
* **Critérios de aceitação:** A página da Batalha Naval carrega corretamente e apresenta as opções para iniciar partida.


2. **Definir nickname de jogador** (`/en/battleship`)
* **User Story:** Como utilizador visitante, quero definir um *nickname* antes de entrar numa partida, para ser identificado pelo meu adversário durante o jogo.
* **Critérios de aceitação:** O sistema aceita o nome introduzido e associa-o à sessão atual do jogador.


3. **Jogar Batalha Naval contra o robô** (`/en/battleship`)
* **User Story:** Como jogador, quero iniciar uma partida de Batalha Naval contra um robô, para poder jogar e praticar sem depender de outro utilizador online.
* **Critérios de aceitação:** Ao selecionar a opção de jogar contra o robô, o tabuleiro de preparação de frota é apresentado de imediato.


4. **Criar partida privada com link de convite** (`/en/battleship`)
* **User Story:** Como jogador, quero criar uma sala privada de Batalha Naval e obter uma ligação de convite, para jogar diretamente contra um amigo.
* **Critérios de aceitação:** É gerado um URL único da sala que pode ser copiado e partilhado com outro jogador.


5. **Posicionar navios no tabuleiro** (`/en/battleship`)
* **User Story:** Como jogador, quero posicionar, rodar ou distribuir aleatoriamente os meus navios na grelha antes de começar a partida, para definir a minha estratégia defensiva.
* **Critérios de aceitação:** Os navios são colocados sem sobreposição dentro dos limites da grelha e o botão de confirmação permite avançar para o combate.


6. **Efetuar disparos e acompanhar turnos** (`/en/battleship`)
* **User Story:** Como jogador, quero clicar nas células do tabuleiro adversário durante o meu turno, para atacar a frota inimiga e verificar visualmente se acertei ou falhei.
* **Critérios de aceitação:** Cada disparo marca a célula como água ou acerto e atualiza o estado do turno entre os jogadores.


7. **Consultar guias e regras de jogo** (`/docs/game-guides/`)
* **User Story:** Como novo jogador, quero aceder à secção de guias de jogos, para consultar as regras e instruções da Batalha Naval na plataforma.
* **Critérios de aceitação:** A página de documentação abre corretamente e apresenta a lista de guias disponíveis.



---

## 2. Torneios

8. **Aceder à criação de torneios de Batalha Naval** (`/en/t/create-tournament?game=Battleships`)
* **User Story:** Como utilizador, quero abrir a página de criação de torneios com o jogo Batalha Naval pré-selecionado, para configurar e organizar uma competição.
* **Critérios de aceitação:** O formulário de criação de torneio apresenta a opção *Battleships* selecionada e permite configurar os parâmetros do torneio.


9. **Consultar a página "Os Meus Torneios"** (`/en/t/my-tournaments`)
* **User Story:** Como utilizador, quero aceder à página dos meus torneios, para visualizar e gerir os campeonatos que criei ou em que estou inscrito.
* **Critérios de aceitação:** A página carrega a lista de torneios associados à conta ou apresenta a indicação de acesso/registo necessária.


10. **Aceder a um torneio através de link direto** (`/en/t/yM-fLJtN8`)
* **User Story:** Como jogador convidado, quero aceder diretamente à página de um torneio específico através do seu URL, para consultar os detalhes da competição ou participar.
* **Critérios de aceitação:** A página do torneio carrega e mostra a respetiva informação de estado, participantes ou encerramento.



---

## 3. Histórico, Social e Classificação

11. **Consultar o histórico geral de partidas** (`/en/match-history`)
* **User Story:** Como jogador, quero aceder ao histórico geral de partidas, para rever os jogos que disputei na plataforma.
* **Critérios de aceitação:** A página de histórico é apresentada com os registos de partidas ou opção de autenticação.


12. **Filtrar o histórico por Batalha Naval** (`/en/match-history?gameType=Battleships`)
* **User Story:** Como jogador, quero filtrar o histórico de partidas pelo tipo de jogo Batalha Naval, para analisar o meu desempenho exclusivamente neste jogo.
* **Critérios de aceitação:** O filtro *Battleships* aparece ativo e a listagem reflete apenas partidas de Batalha Naval.


13. **Gerir lista de amigos** (`/en/friends`)
* **User Story:** Como utilizador, quero aceder à secção de amigos, para consultar a minha lista de contactos e convidar pessoas conhecidas para jogar.
* **Critérios de aceitação:** A página de amigos abre corretamente e exibe as opções de gestão de amizades ou início de sessão.


14. **Aceder ao chat da plataforma** (`/en/chat`)
* **User Story:** Como utilizador, quero aceder à página de chat, para trocar mensagens com outros jogadores da comunidade.
* **Critérios de aceitação:** A interface de chat carrega sem erros e mostra as conversas ou o pedido de autenticação.


15. **Consultar o sistema de ranking (Ranka)** (`/en/blog/ranka`)
* **User Story:** Como jogador competitivo, quero consultar a página explicativa do sistema de classificação *Ranka*, para compreender como evoluir no ranking da plataforma.
* **Critérios de aceitação:** O artigo sobre o sistema *Ranka* é carregado e legível.



---

## 4. Loja e Personalização

16. **Explorar a loja principal** (`/en/shop`)
* **User Story:** Como utilizador, quero navegar pela loja da plataforma, para descobrir as categorias de itens disponíveis.
* **Critérios de aceitação:** A página principal da loja apresenta as secções de moedas virtuais, emojis e avatares.


17. **Consultar moedas virtuais** (`/en/shop/virtual-coins`)
* **User Story:** Como utilizador, quero aceder à secção de moedas virtuais na loja, para verificar os pacotes e preços disponíveis.
* **Critérios de aceitação:** São apresentados os diferentes pacotes de moedas virtuais e respetivos valores.


18. **Explorar emojis na loja** (`/en/shop/emojis`)
* **User Story:** Como jogador, quero visualizar os emojis disponíveis na loja, para escolher reações personalizáveis a utilizar nas partidas.
* **Critérios de aceitação:** A listagem de emojis é carregada corretamente com pré-visualização dos itens.


19. **Explorar avatares na loja** (`/en/shop/avatars`)
* **User Story:** Como jogador, quero consultar a galeria de avatares na loja, para personalizar a imagem do meu perfil.
* **Critérios de aceitação:** Os avatares disponíveis são apresentados com indicação de seleção ou aquisição.



---

## 5. Planos, Plataforma e Documentação Legal

20. **Consultar planos de subscrição (Plus e Gruppo)** (`/en/pricing/plus`, `/en/pricing/gruppo`, `/en/pricing/games-as-a-service`)
* **User Story:** Como utilizador, quero consultar as páginas dos planos *Plus*, *Gruppo* e *Games as a Service*, para comparar funcionalidades e preços de subscrição.
* **Critérios de aceitação:** As páginas de preços carregam corretamente com a descrição das vantagens e valores de cada plano.


21. **Consultar novidades e registo de alterações (Changelog)** (`/en/changelog`)
* **User Story:** Como utilizador regular, quero aceder ao *changelog* da plataforma, para acompanhar as atualizações e correções mais recentes.
* **Critérios de aceitação:** A página apresenta o histórico cronológico de versões e melhorias publicadas.


22. **Navegar para outros jogos da plataforma** (`/en/tic-tac-toe`, `/en/connect4`, `/en/chess`, `/en/sudoku`)
* **User Story:** Como utilizador, quero navegar a partir da página inicial para outros jogos disponíveis (como 4 em Linha, Xadrez ou Sudoku), para alternar de jogo na mesma plataforma.
* **Critérios de aceitação:** As ligações dos restantes jogos redirecionam corretamente para as respetivas páginas de jogo.


23. **Consultar políticas legais e de moderação** (`/en/blog/privacy-policy`, `/en/blog/terms-conditions`, `/en/blog/content-moderation-policy`)
* **User Story:** Como utilizador, quero consultar a Política de Privacidade, os Termos e Condições e a Política de Moderação de Conteúdos, para conhecer as regras de utilização e proteção de dados da plataforma.
* **Critérios de aceitação:** Cada ligação abre o documento respetivo com o texto legal completo.



-
