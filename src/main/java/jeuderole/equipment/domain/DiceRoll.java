package jeuderole.equipment.domain;

public record DiceRoll(int count, int sides, int bonus) {

    public DiceRoll {
        if (count < 1 || sides < 2) {
            throw new IllegalArgumentException("Dice expression must have at least 1 die of 2 sides.");
        }
    }

    public static DiceRoll of(int count, int sides) {
        return new DiceRoll(count, sides, 0);
    }
}
