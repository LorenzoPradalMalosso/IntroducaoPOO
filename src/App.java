import model.Pessoa;

public class App {
    public static void main(String[] args) throws Exception {
        //aqui eu executo as ações
        //vamos instanciar um objeto da classe Pessoa
        Pessoa Lorenzo = new Pessoa("445.852.458-22", "Lorenzo", 16);

        System.out.println(Lorenzo);
    }
}