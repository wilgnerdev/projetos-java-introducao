# Erros do projeto Semáforo de Estoque

## Erros de lógica
- Escrevi validações como `if` soltos, sem parar o programa, e a classificação rodava mesmo com dado inválido. Em cadeia `if / else / else`, cada ramo herda a negação dos anteriores.

## Erros de Java
- Usei `()next` achando que lia a linha toda: ele para no espaço e ignora o Enter. Para texto com espaços, `nextLine()`.
- `sc.close()` em excopo errado: primeiro dentro do `else`, depois no meio do código. Correção: depois do último uso do Scanner.