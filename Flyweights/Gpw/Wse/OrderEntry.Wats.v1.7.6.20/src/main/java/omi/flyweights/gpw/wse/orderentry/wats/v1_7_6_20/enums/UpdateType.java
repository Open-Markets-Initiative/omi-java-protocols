package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Indicates a type of the BidOfferUpdate message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UpdateType {

    /**
     * Ipo
     */
    IPO((short) 1),

    /**
     * Tender Offer
     */
    TENDER_OFFER((short) 2);

    private static final UpdateType[] BY_WIRE = new UpdateType[256];

    static {
        for (UpdateType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    UpdateType(short wire) {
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
    public static UpdateType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
