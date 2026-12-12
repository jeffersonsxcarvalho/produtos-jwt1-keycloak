package br.com.produtos1;

import java.math.BigDecimal;

public record ProdutoRequest(String nome, BigDecimal preco) {
}
