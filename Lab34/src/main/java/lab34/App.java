package lab34;

import lab34.classes.*;
import lab34.enums.*;
import lab34.exceptions.*;
import lab34.interfaces.*;
import lab34.records.*;

public class App {

    public static void main(String[] args) {
        System.out.println("=== Однажды произошел такой случай ===\n");

        Location streetLocation = new Location("Улица", 1);
        Street street = new Street("Центральная улица");

        Citizen supchik = new Citizen("Супчик");
        supchik.setLocation(streetLocation);
        street.addPedestrian(supchik);

        Citizen krendelek = new Citizen("Кренделек");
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

        supchik.stepOn(krendelek);
        System.out.println("Они не хотели уступить друг другу дорогу.\n");

        supchik.insult(krendelek);

        Crowd crowd = new Crowd(streetLocation);
        crowd.formInstantly();

        street.stopTraffic();

        Policeman sapozhkin = new Policeman("Сапожкин", "001");
        sapozhkin.setLocation(streetLocation);
        sapozhkin.askToDisperse();

        supchik.hit(krendelek, "затылку");
        supchik.giveBruise(krendelek, "под глазом");

        InjuryDetails headHit = new InjuryDetails(InjuryType.BACK_OF_THE_HEAD_HIT, "удар по затылку");
        InjuryDetails bruise = new InjuryDetails(InjuryType.UNDER_EYE_BRUISE, "синяк под глазом");
        krendelek.addInjury(headHit);
        krendelek.addInjury(bruise);

        sapozhkin.grab(supchik);
        sapozhkin.drag(supchik, new Location("Отделение милиции", 1));

        supchik.tryToEscape();
        supchik.bite(sapozhkin);

        sapozhkin.getAngry();

        PoliceStation station = new PoliceStation("ул. Милицейская, 1");
        station.addOfficer(sapozhkin);

        AncientLawBook ancientBook = new AncientLawBook("Старинные законы");
        ancientBook.retrieveFromCabinet();

        int arrestDays = ancientBook.calculateArrestDays(krendelek.getInjuries());

        ArrestInfo arrestInfo = sapozhkin.arrest(supchik, arrestDays);

        station.getKholodilnik().lock();
        station.getKholodilnik().confine(supchik);

        Meal dinner = new Meal("ужин", true);
        station.getCafeteria().addMeal(dinner);
        station.getCafeteria().serveMeal("ужин");

        sapozhkin.goHome();
        sapozhkin.sleep();

        sapozhkin.getConscience().activate();
        sapozhkin.getConscience().torment(sapozhkin);

        System.out.println("\n=== Конец сценария ===");
    }
}
