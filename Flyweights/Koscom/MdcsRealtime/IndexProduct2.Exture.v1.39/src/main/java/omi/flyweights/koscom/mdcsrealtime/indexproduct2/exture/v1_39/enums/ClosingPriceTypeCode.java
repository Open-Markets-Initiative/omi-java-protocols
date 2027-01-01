package omi.flyweights.koscom.mdcsrealtime.indexproduct2.exture.v1_39.enums;

/**
 * Space during the regular session, 0 the day's closing price, 1 the previous day's closing price, 2 no calculation during the regular session.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClosingPriceTypeCode {

    /**
     * Regular Session
     */
    REGULAR_SESSION(' '),

    /**
     * Closing Price
     */
    CLOSING_PRICE('0'),

    /**
     * Previous Days Closing Price
     */
    PREVIOUS_DAYS_CLOSING_PRICE('1'),

    /**
     * No Calculation During Regular Session
     */
    NO_CALCULATION_DURING_REGULAR_SESSION('2');

    private static final ClosingPriceTypeCode[] BY_WIRE = new ClosingPriceTypeCode[256];

    static {
        for (ClosingPriceTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ClosingPriceTypeCode(char wire) {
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
    public static ClosingPriceTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
