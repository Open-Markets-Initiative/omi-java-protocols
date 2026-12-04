package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

/**
 * Quoting Width Type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuotingWidthType {

    /**
     * Standard Quoting Obligations
     */
    STANDARD_QUOTING_OBLIGATIONS((short) 0),

    /**
     * Special Quoting Relief Applied
     */
    SPECIAL_QUOTING_RELIEF_APPLIED((short) 1);

    private static final QuotingWidthType[] BY_WIRE = new QuotingWidthType[256];

    static {
        for (QuotingWidthType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuotingWidthType(short wire) {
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
    public static QuotingWidthType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
