package lab34;

import lab34.classes.*;
import lab34.enums.*;
import lab34.exceptions.IllegalArrestException;
import lab34.records.*;

import java.util.ArrayList;

public class App {

    public static void main(String[] args) {
        System.out.println("=== Однажды произошел такой случай ===\n");

        Location streetLocation = new Location("Улица", 1);
        Street street = new Street("Центральная улица");

        int supchikTemper = (int) (Math.random() * 3);
        Citizen supchik = new Citizen("Супчик");
        for (int i = 0; i < supchikTemper; i++) {
            supchik.increaseTemper();
        }

        supchik.setLocation(streetLocation);
        street.addPedestrian(supchik);

        int krendelekTemper = (int) (Math.random() * 3);
        Citizen krendelek = new Citizen("Кренделек");
        for (int i = 0; i < krendelekTemper; i++) {
            krendelek.increaseTemper();
        }
        krendelek.setLocation(streetLocation);
        street.addPedestrian(krendelek);

        Clothing pants = new Pants("желто-зеленый", ClothingStyle.MODERN, true);
        Clothing jacket = new Jacket("желто-зеленый", ClothingStyle.MODERN, true);

        supchik.wearClothing(pants);
        supchik.wearClothing(jacket);
        supchik.setClothingStyle(ClothingStyle.MODERN);

        krendelek.wearClothing(new Pants("желто-зеленый", ClothingStyle.MODERN, true));
        krendelek.wearClothing(new Jacket("желто-зеленый", ClothingStyle.MODERN, true));
        krendelek.setClothingStyle(ClothingStyle.MODERN);

        System.out.println("Оба были одеты по самой последней моде.\n");

        InjuryDetails footInjury = new InjuryDetails(InjuryType.STEPPED_ON_FOOT, "наступание на ногу");
        supchik.inflictInjury(krendelek, footInjury);
        krendelek.setEmotionalState(EmotionalState.ANGRY);
        System.out.println("Они не хотели уступить друг другу дорогу.\n");

        supchik.insult(krendelek);

        Conflict conflict = new Conflict(supchik, krendelek);

        int crowdSize = (int) (Math.random() * 10) + 1;
        Crowd crowd = new Crowd(streetLocation);
        for (int i = 0; i < crowdSize; i++) {
            crowd.addSpectator(new Spectator(streetLocation));
        }
        crowd.formInstantly();

        for (int i = 0; i < crowd.getSize(); i++) {
            crowd.getSpectators().get(i).watchConflict(conflict);
        }

        street.stopTraffic();

        Policeman sapozhkin = new Policeman("Сапожкин", "001");
        sapozhkin.setLocation(streetLocation);
        sapozhkin.askToDisperse(crowd);

        InjuryDetails headInjury = new InjuryDetails(InjuryType.BACK_OF_THE_HEAD_HIT, "удар по затылку");
        supchik.increaseTemperOnInjury(krendelek, headInjury);
        
        InjuryDetails eyeInjury = new InjuryDetails(InjuryType.UNDER_EYE_BRUISE, "синяк под глазом");
        supchik.increaseTemperOnInjury(krendelek, eyeInjury);

        sapozhkin.grab(supchik);
        sapozhkin.drag(supchik, new Location("Отделение милиции", 1));

        supchik.tryToEscape();
        InjuryDetails handBiteInjury = new InjuryDetails(InjuryType.HAND_BITE, "укус руки");
        supchik.increaseTemperOnInjury(sapozhkin, handBiteInjury);
        sapozhkin.getBitten();

        sapozhkin.getAngry();

        PoliceStation station = new PoliceStation("ул. Милицейская, 1");
        station.addOfficer(sapozhkin);
        if (Math.random() > 0.9) {
            station.getKholodilnik().lock();
        }

        AncientLawBook ancientBook = new AncientLawBook("Старинные законы");
        ancientBook.retrieveFromCabinet();

        ArrayList<InjuryDetails> allInjuriesBySupchik = new ArrayList<>();
        allInjuriesBySupchik.addAll(krendelek.getInjuries());
        allInjuriesBySupchik.addAll(sapozhkin.getInjuries());

        ArrestInfo arrestInfo = sapozhkin.arrest(supchik, allInjuriesBySupchik);

        try {
            station.processArrest(arrestInfo);
        } catch (IllegalArrestException e) {
            System.out.println(e.getMessage());
        }

        Meal dinner = new Meal("ужин", true);
        station.getCafeteria().addMeal(dinner);
        Meal servedMeal = station.getCafeteria().serveMeal("ужин");
        servedMeal.serve(supchik);

        sapozhkin.goHome();
        sapozhkin.sleep();

        sapozhkin.getConscience().activate();
        sapozhkin.getConscience().torment(sapozhkin);

        System.out.println("\n=== Конец сценария ===");
    }
}
