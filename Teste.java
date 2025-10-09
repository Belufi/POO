public class Teste {

    public static void main(String[] args) {
        
        System.out.println("Instanciando um objeto Aluno...");
            
            //Instanciado um objeto do tipo ALuno e atribuindo valores a seus atributos
            Aluno joão = new Aluno();

            joão.setNome("João da Silva");
            joão.setProntuario("123456");

            Aluno Maria = new Aluno("456789" , "");

            Aluno Jose = new Aluno("123456");
            Jose.setNome("Jose alves");
            
            Endereço LOLO = new Endereço();
            

            System.out.println("Aluno: " + joão.getNome() + "-" + joão.getProntuario());
            System.out.println("Aluno: " + Maria.getNome() + "-" + Maria.getProntuario());
            System.out.println("Aluno: " + Jose.getNome() + "-" + Jose.getProntuario());
    }
}