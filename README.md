# Auditoria para Spring Boot

A biblioteca usa o DataSource e a transacção do projecto consumidor.

## Instalação

Com Java 21 e Maven, execute `mvn clean install` na raiz para testar, gerar o
JAR em `target/` e instalá-lo no repositório Maven local.
Para outras máquinas distribua o JAR com o respectivo POM num repositório
Maven interno ou execute a instalação local em cada máquina.

No pom.xml da aplicação consumidora inclua esta dependência em dependencies.

```xml
<dependency>
    <groupId>ao.gov.minfin.agt.auditoria</groupId>
    <artifactId>auditoria-spring-boot-starter</artifactId>
    <version>0.0.1-SNAPSHOT</version>
</dependency>
```

## Integração

Validado com Spring Boot 3.1.8, Hibernate 6 e uma unidade de persistência
JPA. A aplicação fornece o driver JDBC, a configuração da base e a gestão
do esquema. Para um esquema Oracle novo consulte [o SQL de criação](docs/oracle.sql).
Em esquemas existentes confirme as tabelas e os incrementos das sequências
antes de gravar. O starter não executa esse script.

O Spring Boot descobre o starter automaticamente. Mantenha o component scan
no pacote da aplicação. Se usar @EntityScan ou @EnableJpaRepositories explícitos,
inclua também, respectivamente, os pacotes
`ao.gov.minfin.agt.auditoria.starter.model` e
`ao.gov.minfin.agt.auditoria.starter.repository`.

Por omissão os eventos INSERT, UPDATE e DELETE de entidades Hibernate
geram histórico na mesma transacção. Para desligar use `auditoria.enabled=false`.
SQL directo, alterações em massa e alterações exclusivas de colecções não
são cobertos. Use identificadores simples até 50 caracteres e nomes de
entidades distintos no mesmo esquema. O operador continua a ser SYS[BATCH].
Os valores são convertidos em texto sem mascaramento automático. Reveja
campos sensíveis e associações antes de activar em produção.

Para consultar em Java, injecte
`ao.gov.minfin.agt.auditoria.starter.service.HistoricoService` pelo construtor
e chame `historicoService.consultar("Funcao", "F001", 0, 20)`.

Para expor a consulta em Spring MVC, acrescente `auditoria.web.enabled=true`
ao application.properties do consumidor.
A aplicação consumidora controla o acesso à rota.

## Consultar o histórico de um registo

```http
GET /v1/historico?entidade=Funcao&registroId=F001&pagina=0&tamanho=20
```

Use o nome exacto gravado em TABELA (por exemplo, Funcao, Departamento ou
Funcionario) e o identificador gravado em REGISTRO_ID. A consulta funciona
mesmo depois da eliminação do registo. A primeira página é 0. Cada página
tem 20 eventos por omissão e aceita entre 1 e 100. Parâmetros inválidos
devolvem HTTP 400. Sem correspondências, a API devolve HTTP 200 com
`eventos` vazio.

Ordene a apresentação como recebido, do evento mais recente ao mais antigo.
Cada evento inclui id, dataEvento, operacao, nomeOperador e detalhes com
campo, valorAntigo e valorNovo. Para navegar use pagina, tamanho, totalEventos
e totalPaginas. Os valores reflectem o que foi gravado na altura do evento.
