package fr.esgi.cleancode.reviewercode.card.domain;

public enum Level {

    LEVEL_1,
    LEVEL_2,
    LEVEL_3,
    LEVEL_4,
    LEVEL_5,
    LEVEL_6,
    STABILIZED;

    public static Level initial() {
        return LEVEL_1;
    }
}
