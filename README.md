# api-auditoria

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

API para auditoria de histórico de alterações em todos os níveis em entidades.
