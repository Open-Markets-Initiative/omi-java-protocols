package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums;

/**
 * Indicates the type of delivery for a derivatives instrument only (otherwise left blank i.e
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DeliveryType {

    /**
     * Cash Settlement
     */
    CASH_SETTLEMENT('C'),

    /**
     * Physical Delivery
     */
    PHYSICAL_DELIVERY('P');

    private static final DeliveryType[] BY_WIRE = new DeliveryType[256];

    static {
        for (DeliveryType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DeliveryType(char wire) {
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
    public static DeliveryType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
