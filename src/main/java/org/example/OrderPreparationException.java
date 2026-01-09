package org.example;

public class OrderPreparationException extends Exception{
    public OrderPreparationException () {
        super("Erreur lors de la preparation de la commande");
    }
    //super appelle la classe parent et plus particulierement son constructeur.
    public OrderPreparationException (String message) {
            super(message);
    }
    public OrderPreparationException (String message, Throwable cause){
        super(message, cause);
    }
}
