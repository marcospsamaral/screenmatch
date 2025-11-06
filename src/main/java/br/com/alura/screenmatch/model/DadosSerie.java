package br.com.alura.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/*
Quando o JSON é serializado, isto é,
convertido de objetos Java para JSON,
o nome especificado em @JsonProperty será usado como a
chave para o campo no JSON de saída. Da mesma forma, quando o JSON é
desserializado (convertido de JSON para objetos Java), a biblioteca procura pelo nome especificado em
@JsonProperty para mapear o valor JSON para o campo.
*/

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosSerie(@JsonAlias("Title") String titulo, //JsonAlias cria um apelido para o campo, é possível utilizar um array de nomes
                         @JsonAlias("totalSeasons") Integer totalTemporadas,
                         @JsonAlias("imdbRating") String avaliacao) {
}


