package mk.ukim.finki.wp.lab.model;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Dish {
    private String dishId;
    private String name;
    private String cuisine;
    private int preparationTime;

    /*defaulten konstruktor*/
    public Dish() {
    }

    public Dish(String dishId, String name, String cuisine, int preparationTime) {
        this.dishId = dishId;
        this.name = name;
        this.cuisine = cuisine;
        this.preparationTime = preparationTime;
    }

    /*Getteri*/
    public String getDishId(){
        return dishId;
    }
    public String getName(){
        return name;
    }
    public String getCuisine(){
        return cuisine;
    }
    public int getPreparationTime(){
        return preparationTime;
    }

    /*Setteri*/
    public void setDishId(String dishId){
        this.dishId = dishId;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setCuisine(String cuisine){
        this.cuisine = cuisine;
    }
    public void setPreparationTime(int preparationTime){
        this.preparationTime = preparationTime;
    }


}




