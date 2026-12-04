package omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums;

/**
 * Only considered if the Request Level is 0. If specified, only data related to the specified order book type is provided. If not specified, data for all available book types for the instrument are provided. For Recovery Type = 3 (Statistics) this has to be set to '0' = All.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RequestOrderBookType {

    /**
     * All Books
     */
    ALL_BOOKS((short) 0),

    /**
     * Firm Quote Book
     */
    FIRM_QUOTE_BOOK((short) 1),

    /**
     * Off Book
     */
    OFF_BOOK((short) 2),

    /**
     * Electronic Order Book
     */
    ELECTRONIC_ORDER_BOOK((short) 3),

    /**
     * Private Rfq
     */
    PRIVATE_RFQ((short) 4);

    private static final RequestOrderBookType[] BY_WIRE = new RequestOrderBookType[256];

    static {
        for (RequestOrderBookType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RequestOrderBookType(short wire) {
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
    public static RequestOrderBookType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
