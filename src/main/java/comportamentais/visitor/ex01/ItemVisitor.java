package comportamentais.visitor.ex01;

public interface ItemVisitor {
    void visitarLivro(Livro livro);
    void visitarEletronico(Eletronico eletronico);
    void visitarAlimento(Alimento alimento);
}
