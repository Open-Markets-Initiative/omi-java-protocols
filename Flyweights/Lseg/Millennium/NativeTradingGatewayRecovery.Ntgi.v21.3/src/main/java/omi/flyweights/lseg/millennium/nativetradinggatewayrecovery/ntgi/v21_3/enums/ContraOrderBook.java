package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums;

/**
 * Identifier of the order book of the contra party of an RFQ execution.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ContraOrderBook {

    /**
     * Regular
     */
    REGULAR((short) 1);

    private static final ContraOrderBook[] BY_WIRE = new ContraOrderBook[256];

    static {
        for (ContraOrderBook value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ContraOrderBook(short wire) {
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
    public static ContraOrderBook get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
