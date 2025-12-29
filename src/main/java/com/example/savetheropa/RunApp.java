package com.example.savetheropa;

import com.example.savetheropa.models.Closet;
import com.example.savetheropa.models.Clothes;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RunApp implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Hello World");

        //Save the Clothes
        Clothes firstClothes = new Clothes("Nike", "Air Max");
        Clothes secondClothes = new Clothes("Adidas", "Superstar");

        List<Clothes> clothesList = new ArrayList<>();
        clothesList.add(firstClothes);
        clothesList.add(secondClothes);

        Closet closet = new Closet();
        closet.storeClothes(clothesList);

        //Print saved Clothes
        closet.showClothes();
    }
}
