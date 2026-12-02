package omi.flyweights.siac.opra.output.obi.v6_3_a.enums;

/**
 * Series Mapping Message Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SeriesMappingMessageType {

    /**
     * Series Mapping Message
     */
    SERIES_MAPPING(' ');

    private static final SeriesMappingMessageType[] BY_WIRE = new SeriesMappingMessageType[256];

    static {
        for (SeriesMappingMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SeriesMappingMessageType(char wire) {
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
    public static SeriesMappingMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
