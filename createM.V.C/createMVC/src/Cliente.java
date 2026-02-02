public class Cliente {
    //variaveis para guardar os dados do cliente
    private String nome;
    private String datanasc;
    private String email;
    private String sexo;

    //construtor: é chamado quando criamos um "novo cliente" para preencher os dados

    public Cliente(String nome, String datanasc, String email, String sexo) {

        this.nome = nome;
        this.datanasc = datanasc;
        this.email= email;
        this.sexo = sexo;


    };
    //metodos "GETTERS": server para pegar a informacao de dentro de um objeto
    public String getNome(){
        return nome;

    }
    public String getDatanasc(){
        return datanasc;

    }
    public String getEmail(){
        return email;

    }
    public String getSexo(){
        return sexo;

    }

    @Override //sobreposição de metodos
    public String toString(){ //função  do JAVA, toString() converte qualquer valor para String

        return  "nome: " + nome + " | nasc: " + datanasc + " | email: " + " | sexo: " + sexo;


    }



}
