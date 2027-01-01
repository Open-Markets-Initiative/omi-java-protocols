package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * A direction of a price limit to expand, if it expands by several stages. X: N/A F: Forward B: Backward T: Two-way.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DirectionOfPriceLimitExpansionTypeCode {

    /**
     * N/A
     */
    NOT_APPLICABLE('X'),

    /**
     * Forward
     */
    FORWARD('F'),

    /**
     * Backward
     */
    BACKWARD('B'),

    /**
     * Two Way
     */
    TWO_WAY('T');

    private static final DirectionOfPriceLimitExpansionTypeCode[] BY_WIRE = new DirectionOfPriceLimitExpansionTypeCode[256];

    static {
        for (DirectionOfPriceLimitExpansionTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DirectionOfPriceLimitExpansionTypeCode(char wire) {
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
    public static DirectionOfPriceLimitExpansionTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
