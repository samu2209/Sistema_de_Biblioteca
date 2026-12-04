package biblioteca;

import java.time.LocalDate;

public class Livro {

    // vai representar uma unidade de livro isolado um com todas as caracteristicas
    private int id;
    private Autor autor ;
    private String titulo ;
    private boolean isDisponivel;
    private LocalDate dataCadastro ;
    private LocalDate dataAtualizacao;

}
