package omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.enums;

/**
 * ELW rights type code such as standard and digital. * Digital ELW: An ELW adopting digital option that makes a payment if a price exceeds certain level rather than a profit is being made depends on und.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ElwRightsTypeCode {

    /**
     * Standard
     */
    STANDARD('0'),

    /**
     * Digital
     */
    DIGITAL('1'),

    /**
     * Knock Out
     */
    KNOCK_OUT('2');

    private static final ElwRightsTypeCode[] BY_WIRE = new ElwRightsTypeCode[256];

    static {
        for (ElwRightsTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ElwRightsTypeCode(char wire) {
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
    public static ElwRightsTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
