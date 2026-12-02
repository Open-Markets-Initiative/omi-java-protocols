package omi.flyweights.eurex.t7.edci.fbe.v15_0.enums;

/**
 * Defines the PartyActionType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PartyActionType {

    /**
     * Halt Trading
     */
    HALT_TRADING((short) 1),

    /**
     * Reinstate
     */
    REINSTATE((short) 2),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final PartyActionType[] BY_WIRE = new PartyActionType[256];

    static {
        for (PartyActionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PartyActionType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PartyActionType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
