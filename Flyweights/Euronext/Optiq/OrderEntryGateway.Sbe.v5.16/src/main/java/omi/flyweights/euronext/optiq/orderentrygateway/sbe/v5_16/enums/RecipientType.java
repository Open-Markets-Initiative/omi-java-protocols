package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.enums;

/**
 * recipientType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RecipientType {

    /**
     * RFQ_Issuer
     */
    RFQ_ISSUER((short) 1),

    /**
     * RFQ_recipient__LP_
     */
    RF_QRECIPIENT_LP((short) 2);

    private static final RecipientType[] BY_WIRE = new RecipientType[256];

    static {
        for (RecipientType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RecipientType(short wire) {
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
    public static RecipientType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
