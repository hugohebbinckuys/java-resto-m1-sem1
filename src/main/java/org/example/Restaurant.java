package org.example;

import java.util.Random;

public class Restaurant {
    private String name;
    public Restaurant(String name) {
        this.name = name;
    }
    public void prepare (Order order) throws OrderPreparationException {
//        org.example.OrderStatus in_progress = org.example.OrderStatus.IN_PREPARATION;
//        order.setStatus(in_progress);
// on va pas gérer l'état de la commande ici finalement

        Random random = new Random();
        int nbr = random.nextInt(101);

        if (nbr > 20){
                System.out.println("commande préparée avec succès");
//                order.setStatus(org.example.OrderStatus.COMPLETED);
            }
        else {
//            order.setStatus(org.example.OrderStatus.CANCELLED);
            throw new OrderPreparationException("Erreur durant la préparation de votre commande.");
        }
    }

    public String getName() {
        return name;
    }
}
