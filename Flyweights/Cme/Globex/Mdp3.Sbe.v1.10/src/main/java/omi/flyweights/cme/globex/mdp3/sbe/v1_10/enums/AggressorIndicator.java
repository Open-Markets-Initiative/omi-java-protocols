package omi.flyweights.cme.globex.mdp3.sbe.v1_10.enums;

/**
 * Aggressor Indicator 1=Aggressor Order 0=Passive Order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AggressorIndicator {

    /**
     * Aggressor Indicator 1=Aggressor Order 0=Passive Order
     */
    NO_VALUE((short) 255),

    /**
     * Not Aggressor
     */
    NOT_AGGRESSOR((short) 0),

    /**
     * Aggressor
     */
    AGGRESSOR((short) 1);

    private static final AggressorIndicator[] BY_WIRE = new AggressorIndicator[256];

    static {
        for (AggressorIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AggressorIndicator(short wire) {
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
    public static AggressorIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
