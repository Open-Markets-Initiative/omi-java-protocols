package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums;

/**
 * Indicates whether this is a constituent issue of REIT, general.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Arbitrary16 {

    /**
     * Constituent Issue Of Reit General
     */
    CONSTITUENT_ISSUE_OF_REIT_GENERAL('1'),

    /**
     * Other Than The Above
     */
    OTHER_THAN_THE_ABOVE(' ');

    private static final Arbitrary16[] BY_WIRE = new Arbitrary16[256];

    static {
        for (Arbitrary16 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Arbitrary16(char wire) {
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
    public static Arbitrary16 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
