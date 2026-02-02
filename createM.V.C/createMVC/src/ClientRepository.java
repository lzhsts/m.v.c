//importando a biblioteca Arraylist para armazenar os dados do cliente
import java.util.ArrayList;


public class ClientRepository {

    //cria uma lista (arraylist) que vai guardar os objetos do tipo clients
    private ArrayList<Cliente> listadeclientes = new ArrayList<>();

    //metodo para adicionar um cliente na lista

    public void adicionar(Cliente cliente){

        listadeclientes.add(cliente);




    }

    //metodo para devolver a lista de clientes inteira para quem pedir
    public ArrayList<Cliente> buscartodos(){

        return listadeclientes;

    }

    //metodo para remover um cliente da listaArray usando a posição(indice)
    public void remover(int index){

        if (index >=0 && index < listadeclientes.size()){





        }



    }

}
