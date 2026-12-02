package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums;

/**
 * optPayoutType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OptPayoutType {

    /**
     * VANILLA
     */
    VANILLA((short) 1),

    /**
     * VANILLA_CASH_SETTLEMENT
     */
    VANILLA_CASH_SETTLEMENT((short) 2),

    /**
     * BINARY
     */
    BINARY((short) 3),

    /**
     * optPayoutType
     */
    NO_VALUE((short) 0);

    private static final OptPayoutType[] BY_WIRE = new OptPayoutType[256];

    static {
        for (OptPayoutType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OptPayoutType(short wire) {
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
    public static OptPayoutType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
