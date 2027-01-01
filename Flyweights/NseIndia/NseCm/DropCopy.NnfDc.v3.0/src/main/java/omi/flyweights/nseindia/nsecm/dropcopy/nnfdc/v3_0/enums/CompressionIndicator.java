package omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.enums;

/**
 * Whether the message buffer behind this header is Lz4 compressed
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CompressionIndicator {

    /**
     * No compression done
     */
    NO_COMPRESSION_DONE('0'),

    /**
     * Data is compressed
     */
    DATA_IS_COMPRESSED('1');

    private static final CompressionIndicator[] BY_WIRE = new CompressionIndicator[256];

    static {
        for (CompressionIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CompressionIndicator(char wire) {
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
    public static CompressionIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
