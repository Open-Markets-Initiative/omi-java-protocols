package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * Appendage Id
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EnableOrderEntryRequestOptionalField {

    /**
     * Enable Order Entry Request Optional UserRefIdx Enum
     */
    USERREFIDX((short) 28);

    private static final EnableOrderEntryRequestOptionalField[] BY_WIRE = new EnableOrderEntryRequestOptionalField[256];

    static {
        for (EnableOrderEntryRequestOptionalField value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EnableOrderEntryRequestOptionalField(short wire) {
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
    public static EnableOrderEntryRequestOptionalField get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
