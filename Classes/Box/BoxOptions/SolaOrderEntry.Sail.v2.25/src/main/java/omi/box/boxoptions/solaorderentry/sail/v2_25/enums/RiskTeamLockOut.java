package omi.box.boxoptions.solaorderentry.sail.v2_25.enums;

import java.util.Optional;

/**
 * L: Locked U: Unlocked The guide states no width for this type. One character is inferred from the values it states, each of which is one character wide.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RiskTeamLockOut {

    /**
     * Locked
     */
    LOCKED('L', "Locked"),

    /**
     * Unlocked The Guide States No Width For This Type One Character Is Inferred From The Values It States Each Of Which Is One Character Wide
     */
    UNLOCKED_THE_GUIDE_STATES_NO_WIDTH_FOR_THIS_TYPE_ONE_CHARACTER_IS_INFERRED_FROM_THE_VALUES_IT_STATES_EACH_OF_WHICH_IS_ONE_CHARACTER_WIDE('U', "Unlocked The Guide States No Width For This Type One Character Is Inferred From The Values It States Each Of Which Is One Character Wide");

    private final char wire;

    private final String description;

    RiskTeamLockOut(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<RiskTeamLockOut> fromWire(char wire) {
        return switch (wire) {
            case 'L' -> Optional.of(LOCKED);
            case 'U' -> Optional.of(UNLOCKED_THE_GUIDE_STATES_NO_WIDTH_FOR_THIS_TYPE_ONE_CHARACTER_IS_INFERRED_FROM_THE_VALUES_IT_STATES_EACH_OF_WHICH_IS_ONE_CHARACTER_WIDE);
            default -> Optional.empty();
        };
    }
}
