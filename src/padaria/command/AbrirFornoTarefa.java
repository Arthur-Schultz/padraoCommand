package padaria.command;

public class AbrirFornoTarefa implements Tarefa {

    private Forno forno;

    public AbrirFornoTarefa(Forno forno) {
        this.forno = forno;
    }

    public void executar() {
        this.forno.abrirForno();
    }

    public void cancelar() {
        this.forno.fecharForno();
    }
}