package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.enums;

/**
 * guaranteeFlag
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum GuaranteeFlagOptional {

    /**
     * Cleared_but_not_Guaranteed
     */
    CLEARED_BUT_NOT_GUARANTEED((short) 1),

    /**
     * Cleared_and_Guaranteed
     */
    CLEARED_AND_GUARANTEED((short) 2),

    /**
     * guaranteeFlag
     */
    NO_VALUE((short) 255);

    private static final GuaranteeFlagOptional[] BY_WIRE = new GuaranteeFlagOptional[256];

    static {
        for (GuaranteeFlagOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    GuaranteeFlagOptional(short wire) {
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
    public static GuaranteeFlagOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
