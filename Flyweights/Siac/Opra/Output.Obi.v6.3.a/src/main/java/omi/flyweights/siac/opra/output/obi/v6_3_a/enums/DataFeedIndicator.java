package omi.flyweights.siac.opra.output.obi.v6_3_a.enums;

/**
 * Value is ‘O’ for OPRA
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DataFeedIndicator {

    /**
     * Opra
     */
    OPRA('O');

    private static final DataFeedIndicator[] BY_WIRE = new DataFeedIndicator[256];

    static {
        for (DataFeedIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DataFeedIndicator(char wire) {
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
    public static DataFeedIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
