package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * Appendage Id
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelResponseOptionalField {

    /**
     * Mass Cancel Response Optional Side Enum
     */
    SIDE((short) 27),

    /**
     * Mass Cancel Response Optional Group ID Enum
     */
    GROUP_ID((short) 24),

    /**
     * Mass Cancel Response Optional UserRefIdx Enum
     */
    USERREFIDX((short) 28);

    private static final MassCancelResponseOptionalField[] BY_WIRE = new MassCancelResponseOptionalField[256];

    static {
        for (MassCancelResponseOptionalField value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassCancelResponseOptionalField(short wire) {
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
    public static MassCancelResponseOptionalField get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
