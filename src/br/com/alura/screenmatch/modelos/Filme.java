package br.com.alura.screenmatch.modelos;

// Define tudo que uma classe tem e faz
public class Filme extends Titulo {
    private String diretor;


    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }
}
