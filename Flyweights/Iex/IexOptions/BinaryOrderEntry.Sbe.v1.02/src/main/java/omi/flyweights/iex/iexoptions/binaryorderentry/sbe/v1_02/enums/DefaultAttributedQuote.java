package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * defaultAttributedQuote
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum DefaultAttributedQuote {

    /**
     * Sum
     */
    SUM((byte) 1),

    /**
     * OrderInfo_Capacity
     */
    ORDER_INFO_CAPACITY((byte) 2),

    /**
     * OrderInfo_Mpid
     */
    ORDER_INFO_MPID((byte) 3),

    /**
     * OrderInfo_Capacity_Mpid
     */
    ORDER_INFO_CAPACITY_MPID((byte) 4),

    /**
     * DoNotUseSum
     */
    DO_NOT_USE_SUM((byte) 5),

    /**
     * defaultAttributedQuote
     */
    NO_VALUE((byte) -128);

    private static final DefaultAttributedQuote[] BY_WIRE = new DefaultAttributedQuote[256];

    static {
        for (DefaultAttributedQuote value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    DefaultAttributedQuote(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static DefaultAttributedQuote get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
