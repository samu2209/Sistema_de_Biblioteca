package usuarios;

import biblioteca.Livro;

import java.time.LocalDate;

public class Emprestimo {

    // representa uma operação de emprestimo quem pegou qual livro pegou

    private int id ;
    private Livro livro ;
    private Usuario usuario ;
    private LocalDate dataEmprestimo ;
    private LocalDate dataDevolucao ;


}
