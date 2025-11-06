package mk.ukim.finki.wp.lab.model;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Chef {
    private Long id;
    private String firstName;
    private String lastName;
    private String bio;
    private List<Dish> dishes=new ArrayList<>();

    /*default constructor*/
    public Chef() {}

    public Chef(Long id, String firstName, String lastName, String bio) {
        this.id=id;
        this.firstName=firstName;
        this.lastName=lastName;
        this.bio=bio;
    }
    /*Dodavanje dishes vo Chef*/
    public void addDish(Dish dish){
        if(dish!=null){
            this.dishes.add(dish);
        }
    }

    /*Sporeduvanje na dve chef klasi*/
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Chef)) return false;
        Chef chef = (Chef) o;
        return Objects.equals(id, chef.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }


    /*Getteri*/
    public Long getId(){
        return id;
    }
    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public String getBio(){
        return bio;
    }
    public List<Dish> getDishes(){
        return dishes;
    }

    /*Setteri*/

    public void setId(Long id){
        this.id=id;
    }
    public void setFirstName(String firstName){
        this.firstName=firstName;
    }
    public void setLastName(String lastName){
        this.lastName=lastName;
    }
    public void setBio(String bio){
        this.bio=bio;
    }
    public void setDishes(List<Dish> dishes){
        this.dishes=dishes;
    }


}
