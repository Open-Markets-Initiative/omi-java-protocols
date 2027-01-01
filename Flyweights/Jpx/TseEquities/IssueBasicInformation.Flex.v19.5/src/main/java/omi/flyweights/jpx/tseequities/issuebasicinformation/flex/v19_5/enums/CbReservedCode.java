package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums;

/**
 * Reserved Code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CbReservedCode {

    /**
     * SW
     */
    SW('4'),

    /**
     * Exchangeable bond (EB)
     */
    EXCHANGEABLE_BOND('8'),

    /**
     * CB
     */
    CB('9'),

    /**
     * Bond other than the above
     */
    OTHER_BOND(' ');

    private static final CbReservedCode[] BY_WIRE = new CbReservedCode[256];

    static {
        for (CbReservedCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CbReservedCode(char wire) {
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
    public static CbReservedCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
