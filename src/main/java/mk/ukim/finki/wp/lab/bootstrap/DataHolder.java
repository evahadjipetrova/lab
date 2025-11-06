package mk.ukim.finki.wp.lab.bootstrap;

import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DataHolder {
    public static List<Chef> chefs=new ArrayList<>();
    public static List<Dish> dishes=new ArrayList<>();

    /*Sega gi pisuvame staticni deka sami si gi dodavame ne mozeme da gi smenime*/
    static{
        /*Si izmisluvame jadenja*/
        Dish d1=new Dish("D1", "Spageti bolonjeze", "Italian", 30);
        Dish d2=new Dish("D2", "Gravce Tavce", "Macedonian", 60);
        Dish d3=new Dish("D3", "Pilesko vo kari sos", "Indian", 40);
        Dish d4=new Dish("D4", "Burito", "Mexican", 20);
        Dish d5=new Dish("D5", "Torta", "American", 55);

       /*Gi dodavame vo listata Dishes*/
        dishes.addAll(Arrays.asList(d1, d2, d3, d4, d5));

        Chef c1=new Chef(1L,"Eva", "Hadzipetrova", "Home chef" );
        Chef c2=new Chef(2L,"Bojan", "Kiselicki", "Pro chef" );
        Chef c3=new Chef(3L,"Gordon", "Ramsay", "Owns restaurants" );
        Chef c4=new Chef(4L,"Stefan", "Nemanja", "Italian chef" );
        Chef c5=new Chef(1L,"Maria", "Mitrikeska", "Begginer chef" );

        /*Gi dodavame vo Chefs listata*/
        chefs.addAll(Arrays.asList(c1, c2, c3, c4, c5));

    }


}