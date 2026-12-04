package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums;

/**
 * L: Locked U: Unlocked The guide states no width for this type. One character is inferred from the values it states, each of which is one character wide.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RiskTeamLockOut {

    /**
     * Locked
     */
    LOCKED('L'),

    /**
     * Unlocked The Guide States No Width For This Type One Character Is Inferred From The Values It States Each Of Which Is One Character Wide
     */
    UNLOCKED_THE_GUIDE_STATES_NO_WIDTH_FOR_THIS_TYPE_ONE_CHARACTER_IS_INFERRED_FROM_THE_VALUES_IT_STATES_EACH_OF_WHICH_IS_ONE_CHARACTER_WIDE('U');

    private static final RiskTeamLockOut[] BY_WIRE = new RiskTeamLockOut[256];

    static {
        for (RiskTeamLockOut value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RiskTeamLockOut(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RiskTeamLockOut get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
