package org.example.marine;

public class Shark extends MarineAnimal {
    public Shark() {
        super("Акула");
    }


    @Override
    public void swim() {
        System.out.println(getName() + " плывёт волнообразно изгибая тело. Основной двигательный импульс сообщает акуле разнолопастный, или, как говорят ихтиологи, гетероцеркальный хвост.Еще один «двигатель», вполне уже современный, замечен у акул — ракетный!");
    }

}