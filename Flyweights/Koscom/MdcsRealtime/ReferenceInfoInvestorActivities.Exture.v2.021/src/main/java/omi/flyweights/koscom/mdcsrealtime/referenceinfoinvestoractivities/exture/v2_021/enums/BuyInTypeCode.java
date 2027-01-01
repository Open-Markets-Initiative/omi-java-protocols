package omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.enums;

/**
 * Buy-in Type Code 1: Regular Buy-in 2: Same day Buy-in.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BuyInTypeCode {

    /**
     * Regular Buy In
     */
    REGULAR_BUY_IN('1'),

    /**
     * Same Day Buy In
     */
    SAME_DAY_BUY_IN('2');

    private static final BuyInTypeCode[] BY_WIRE = new BuyInTypeCode[256];

    static {
        for (BuyInTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BuyInTypeCode(char wire) {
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
    public static BuyInTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
