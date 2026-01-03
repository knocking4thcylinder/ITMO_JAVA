package lab34.records;

import java.util.ArrayList;

import lab34.classes.Korotyshka;

public record ArrestInfo(Korotyshka arrestedKorotyshka, int totalArrestDays, ArrayList<InjuryDetails> offences) {}
