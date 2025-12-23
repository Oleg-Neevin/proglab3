package ru.oneevin;

import ru.oneevin.characters.*;
import ru.oneevin.items.Broom;
import ru.oneevin.items.Item;
import ru.oneevin.items.WhiteCurtain;
import ru.oneevin.staff.*;

import java.util.ArrayList;
import java.util.Random;

public class Main {
     static void main(String[] args) {
        System.out.println("Hello");

        try {
            ScenarioRunner sr = new ScenarioRunner();
            sr.runScenario();
        } catch (FlightRequiredException e) {
            System.err.println("ОШИБКА кто то выпал в окно: " + e.getMessage());
        } catch (InvalidTransformationException e) {
            System.err.println("ОШИБКА трансформации: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("ОШИБКА неизвестная: " + e.getMessage());
        }
    }
}

class ScenarioRunner {
    private final ArrayList<ru.oneevin.characters.Character> characters;
    private final ArrayList<Item> items;
    private final Random random;

    public ScenarioRunner() {
        this.characters = new ArrayList<>();
        this.items = new ArrayList<>();
        this.random = new Random();
    }

    public void runScenario() throws FlightRequiredException {
        Location window = new Location("окно", true);
        Location livingRoom = new Location("гостиная");
        Location kidRoom = new Location("комната Малыша");

        int broomCondition = 60 + random.nextInt(40); //60-100
        Broom broom = new Broom(broomCondition);
        WhiteCurtain curtain = new WhiteCurtain();
        items.add(broom);
        items.add(curtain);

        System.out.println("Состояние метлы: " + broom.getCondition() + "%");

        Kid kid = new Kid("Малыш", kidRoom, Emotion.CALM);
        SecondaryCharacter frekenBok = new SecondaryCharacter("Фрекен Бок", livingRoom);
        SecondaryCharacter uncleJulius = new SecondaryCharacter("Дядя Юлиус", livingRoom);
        Carlson carlson = new Carlson("Карлсон", kidRoom, true);

        characters.add(kid);
        characters.add(frekenBok);
        characters.add(uncleJulius);
        characters.add(carlson);

        System.out.println("\nДемонстрация системы полёта\n");

        try {
            System.out.println("Попытка Малыша попасть к окну:");
            kid.moveTo(window);
        } catch (FlightRequiredException e) {
            System.out.println("ОШИБКА: " + e.getMessage());
        }


        Witch witch = null;
        try {
            witch = carlson.disguiseAsWitch(broom);
            characters.add(witch);
        } catch (InvalidTransformationException e) {
            System.err.println("Не удалось трансформироваться: " + e.getMessage());
            return;
        }

        witch.moveTo(window);
        kid.see(witch);
        witch.smile();
        witch.wave();

        if (kid.getCurrentEmotion() == Emotion.SCARED) {
            System.out.println("-- очень кстати, а то " + kid.getName() +
                    " стало уже казаться, что это настоящая ведьма --");
        }

        witch.lookIntoWindow(livingRoom);

        Sound voiceHum = frekenBok.talk(uncleJulius);
        kid.hear(voiceHum);

        Sound scream = witch.scream();

        frekenBok.hear(scream);
        uncleJulius.hear(scream);

        System.out.println("\nА ведьма прилетела назад к " + kid.getName());
        witch.moveTo(kidRoom);
        witch.removeScarf();
        witch.removeCloak();
        witch.wipeSoot(curtain);

        System.out.println("Состояние гардины: " + curtain);

        if (!witch.isInDisguise()) {
            System.out.println("и разом превратилась снова в Карлсона");
            carlson.throwItems(broom);
        }

        System.out.println("\nКонец");

        System.out.println("\nИтоговое состояние");
        for (ru.oneevin.characters.Character character : characters) {
            System.out.println(character);
        }

        System.out.println("\nСостояние предметов");
        for (Item item : items) {
            System.out.println(item);
        }
    }
}