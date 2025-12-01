Pacote configuration -> contém as configurações de segurança da aplicação, definindo autenticação, autorização e regras gerais de proteção.

Pacote controller -> expõe os endpoints usados pelo front-end e organiza as entradas e saídas da API por meio de requests, responses e adaptadores.

Pacote repository -> concentra toda a lógica de acesso a dados, incluindo adaptadores e clientes específicos (como MongoDB), além das implementações ORM.

Pacote security -> guarda as classes que representam detalhes do usuário autenticado e regras relacionadas ao JWT e ao contexto de segurança.