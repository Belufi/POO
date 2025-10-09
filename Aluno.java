public class Aluno {

    private String prontuario;
    private String Nome;
    public Aluno(String Nome, String prontuario){
        this.prontuario = prontuario;
        this.Nome = Nome;
    }

    public Aluno(){}
    
    public Aluno(String prontuario){
        this.prontuario = prontuario;
    }


    public void Estudar(){
        System.out.println("Estudando");
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String Nome) {
        this.Nome = Nome;
    }

    public String getProntuario() {
        return prontuario;
    }

    public void setProntuario(String prontuario) {
        this.prontuario = prontuario;
    }

    
}
