package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v5_0_2026.enums;

/**
 * Operational halt action
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OperationalHaltAction {

    /**
     * Operationally Halted on the identified Market
     */
    OPERATIONALLY_HALTED_ON_THE_IDENTIFIED_MARKET('H'),

    /**
     * Operational Halt has been lifted and Trading resumed
     */
    OPERATIONAL_HALT_HAS_BEEN_LIFTED_AND_TRADING_RESUMED('T');

    private static final OperationalHaltAction[] BY_WIRE = new OperationalHaltAction[256];

    static {
        for (OperationalHaltAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OperationalHaltAction(char wire) {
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
    public static OperationalHaltAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
