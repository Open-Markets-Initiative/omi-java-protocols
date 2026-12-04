package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * SecurityResponseType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityResponseType {

    /**
     * Snapshot
     */
    SNAPSHOT('1'),

    /**
     * Update
     */
    UPDATE('2'),

    /**
     * BufferedUpdate
     */
    BUFFERED_UPDATE('3'),

    /**
     * Rejection
     */
    REJECTION('5'),

    /**
     * SecurityResponseType
     */
    NO_VALUE('0');

    private static final SecurityResponseType[] BY_WIRE = new SecurityResponseType[256];

    static {
        for (SecurityResponseType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityResponseType(char wire) {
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
    public static SecurityResponseType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
