package padaria.command;

public class FecharFornoTarefa implements Tarefa {

    private Forno forno;

    public FecharFornoTarefa(Forno forno) {
        this.forno = forno;
    }

    public void executar() {
        this.forno.fecharForno();
    }

    public void cancelar() {
        this.forno.abrirForno();
    }
}