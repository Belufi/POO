public class Teste {

    public static void main(String[] args) {
        
        System.out.println("Instanciando um objeto Aluno...");
            
            //Instanciado um objeto do tipo ALuno e atribuindo valores a seus atributos
            Aluno joão = new Aluno();

            joão.setNome("João da Silva");
            joão.setProntuario("123456");

            Aluno Maria = new Aluno();

            Maria.setNome("Maria Cardoso Pinto");
            Maria.setProntuario("67890");

            System.out.println("Aluno: " + joão.getNome() + "-" + joão.getProntuario());
            System.out.println("Aluno: " + Maria.getNome() + "-" + Maria.getProntuario());
    }
}