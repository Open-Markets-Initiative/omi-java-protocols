package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * Appendage Id
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CorrectedTradeOptionalField {

    /**
     * Corrected Trade Optional UserRefIdx Enum
     */
    USERREFIDX((short) 37);

    private static final CorrectedTradeOptionalField[] BY_WIRE = new CorrectedTradeOptionalField[256];

    static {
        for (CorrectedTradeOptionalField value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CorrectedTradeOptionalField(short wire) {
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
    public static CorrectedTradeOptionalField get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
