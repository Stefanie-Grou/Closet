package com.example.savetheropa.models;

import lombok.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Closet {
    private int id;
    private Map<Integer, List<Clothes>> mapOfClothes = new HashMap<>();

    private static int CURRENT_ID = 0;

    public Integer storeClothes(List<Clothes> clothesList) {
        int storedClothesId = generateStoredClothesId();
        mapOfClothes.put(storedClothesId, clothesList);
        return storedClothesId;
    }

    public void showClothes() {
        mapOfClothes.forEach((key, value) -> System.out.println(key + " : " + value));
    }

    public List<Clothes> refundClothes(int storedClothesId) {
        return mapOfClothes.remove(storedClothesId);
    }

    private int generateStoredClothesId() {
        return ++CURRENT_ID;
    }
}
