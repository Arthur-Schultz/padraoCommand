package padaria.command;

public class Forno {

    private String situacao;

    public String getSituacao() {
        return situacao;
    }

    public void abrirForno() {
        this.situacao = "Forno aberto";
    }

    public void fecharForno() {
        this.situacao = "Forno fechado";
    }
}