package omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.enums;

/**
 * Identifies the type of Quote Cancel. A working quote can be cancelled by providing either it's instrument, quote set, product group, or by cancelling all
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteCxlStatus {

    /**
     * Cancel per Instrument
     */
    CANCELPER_INSTRUMENT((short) 1),

    /**
     * Cancel per Instrument group
     */
    CANCELPER_INSTRUMENTGROUP((short) 3),

    /**
     * Cancel all quotes
     */
    CANCELALLQUOTES((short) 4),

    /**
     * Rejected
     */
    REJECTED((short) 5),

    /**
     * Cancel per Quote Set
     */
    CANCELPER_QUOTE_SET((short) 100);

    private static final QuoteCxlStatus[] BY_WIRE = new QuoteCxlStatus[256];

    static {
        for (QuoteCxlStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteCxlStatus(short wire) {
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
    public static QuoteCxlStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
