package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums;

/**
 * Indicates whether this is a constituent issue of TOPIX Core30.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Arbitrary1 {

    /**
     * Constituent Issue Of Topix Core 30
     */
    CONSTITUENT_ISSUE_OF_TOPIX_CORE_30('1'),

    /**
     * Other Than The Above
     */
    OTHER_THAN_THE_ABOVE(' ');

    private static final Arbitrary1[] BY_WIRE = new Arbitrary1[256];

    static {
        for (Arbitrary1 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Arbitrary1(char wire) {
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
    public static Arbitrary1 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
