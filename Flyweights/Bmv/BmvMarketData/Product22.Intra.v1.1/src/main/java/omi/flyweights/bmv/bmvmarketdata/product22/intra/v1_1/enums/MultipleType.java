package omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.enums;

/**
 * "E"=Multiple of market by transmitter, "S"=Multiple of market by sector
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MultipleType {

    /**
     * Multiple Of Market By Transmitter
     */
    MULTIPLE_OF_MARKET_BY_TRANSMITTER('E'),

    /**
     * Multiple Of Market By Sector
     */
    MULTIPLE_OF_MARKET_BY_SECTOR('S');

    private static final MultipleType[] BY_WIRE = new MultipleType[256];

    static {
        for (MultipleType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MultipleType(char wire) {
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
    public static MultipleType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
