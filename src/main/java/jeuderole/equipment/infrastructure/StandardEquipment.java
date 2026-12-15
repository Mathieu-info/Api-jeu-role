package jeuderole.equipment.infrastructure;

import java.util.List;
import jeuderole.equipment.domain.AbilityKind;
import jeuderole.equipment.domain.ArmorCategory;
import jeuderole.equipment.domain.DiceRoll;
import jeuderole.equipment.domain.Equipment;
import jeuderole.equipment.domain.EquipmentId;

public final class StandardEquipment {

    private StandardEquipment() {}

    public static List<Equipment> all() {
        return List.of(
                weapon("longsword", "Épée longue", 8, AbilityKind.STRENGTH),
                weapon("axe", "Hache", 10, AbilityKind.STRENGTH),
                weapon("mace", "Masse", 6, AbilityKind.STRENGTH),
                weapon("dagger", "Dague", 4, AbilityKind.DEXTERITY),
                weapon("bow", "Arc", 8, AbilityKind.DEXTERITY),
                weapon("staff", "Bâton", 6, AbilityKind.STRENGTH),
                new Equipment.Armor(
                        new EquipmentId("leather-armor"),
                        "Armure de cuir",
                        ArmorCategory.LIGHT,
                        11,
                        AbilityKind.DEXTERITY),
                new Equipment.Armor(
                        new EquipmentId("chain-mail"),
                        "Armure de mailles",
                        ArmorCategory.HEAVY,
                        16,
                        null),
                new Equipment.Potion(
                        new EquipmentId("healing-potion"),
                        "Potion de soin",
                        new DiceRoll(2, 4, 2)));
    }

    private static Equipment weapon(String id, String name, int sides, AbilityKind ability) {
        return new Equipment.Weapon(new EquipmentId(id), name, DiceRoll.of(1, sides), ability);
    }
}
