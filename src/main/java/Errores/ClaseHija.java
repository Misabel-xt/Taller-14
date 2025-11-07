package Errores;

public class ClaseHija extends ClaseBase{

    public void correr(){
        System.out.println("Estoy corriendo!");
    }

    //Mala practica, no se esta sobreescribiendo realmente, por ende es innecesario, solo es código de más
    @Override
    public void saludar(){
        super.saludar();
    }
}
