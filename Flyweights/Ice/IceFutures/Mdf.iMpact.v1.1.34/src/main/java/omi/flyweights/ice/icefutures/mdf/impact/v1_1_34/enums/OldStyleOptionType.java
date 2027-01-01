package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums;

/**
 * ‘1’ – Call, ‘2’ – Put
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OldStyleOptionType {

    /**
     * Call
     */
    CALL('1'),

    /**
     * Put
     */
    PUT('2');

    private static final OldStyleOptionType[] BY_WIRE = new OldStyleOptionType[256];

    static {
        for (OldStyleOptionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OldStyleOptionType(char wire) {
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
    public static OldStyleOptionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
