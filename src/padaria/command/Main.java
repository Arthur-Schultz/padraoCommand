package padaria.command;

public class Main {

    public static void main(String[] args) {

        Forno forno = new Forno();

        Funcionario funcionario =
                new Funcionario();

        funcionario.executarTarefa(
                new AbrirFornoTarefa(forno)
        );

        System.out.println(
                forno.getSituacao()
        );

        funcionario.executarTarefa(
                new FecharFornoTarefa(forno)
        );

        System.out.println(
                forno.getSituacao()
        );

        funcionario.cancelarUltimaTarefa();

        System.out.println(
                forno.getSituacao()
        );
    }
}