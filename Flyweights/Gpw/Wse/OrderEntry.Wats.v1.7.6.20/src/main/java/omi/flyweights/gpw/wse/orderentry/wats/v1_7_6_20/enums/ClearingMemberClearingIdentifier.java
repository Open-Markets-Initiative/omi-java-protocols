package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Clearing member's clearing identifier
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClearingMemberClearingIdentifier {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 33),

    /**
     * Legal Entity Identifier
     */
    LEI((short) 78),

    /**
     * Custom clearing identifier
     */
    CUSTOM((short) 68);

    private static final ClearingMemberClearingIdentifier[] BY_WIRE = new ClearingMemberClearingIdentifier[256];

    static {
        for (ClearingMemberClearingIdentifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ClearingMemberClearingIdentifier(short wire) {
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
    public static ClearingMemberClearingIdentifier get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
