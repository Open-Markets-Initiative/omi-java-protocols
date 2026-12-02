package omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.enums;

/**
 * Unique code for feed
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FeedIdentifier {

    /**
     * Aspen
     */
    ASPEN('A'),

    /**
     * Aspen Vert
     */
    ASPEN_VERT('V'),

    /**
     * Midpoint
     */
    MIDPOINT('M'),

    /**
     * Aspen Uat
     */
    ASPEN_UAT('B'),

    /**
     * Aspen Vert Uat
     */
    ASPEN_VERT_UAT('W'),

    /**
     * Midpoint Uat
     */
    MIDPOINT_UAT('N');

    private static final FeedIdentifier[] BY_WIRE = new FeedIdentifier[256];

    static {
        for (FeedIdentifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FeedIdentifier(char wire) {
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
    public static FeedIdentifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
