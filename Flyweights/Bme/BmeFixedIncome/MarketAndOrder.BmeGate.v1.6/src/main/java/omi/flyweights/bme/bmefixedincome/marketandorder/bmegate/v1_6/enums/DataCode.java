package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Data field code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DataCode {

    /**
     * Average Price
     */
    AVERAGE_PRICE('D'),

    /**
     * Previous forward price
     */
    PREVIOUS_FORWARD_PRICE('d'),

    /**
     * Published cash amount
     */
    PUBLISHED_CASH_AMOUNT('E'),

    /**
     * Order modality cash amount
     */
    ORDER_MODALITY_CASH_AMOUNT('e'),

    /**
     * End of session indicator
     */
    END_OF_SESSION_INDICATOR('f'),

    /**
     * First
     */
    FIRST('G'),

    /**
     * High
     */
    HIGH('H'),

    /**
     * Maximum Bid
     */
    MAXIMUM_BID('h'),

    /**
     * Not published volume
     */
    NOT_PUBLISHED_VOLUME('J'),

    /**
     * Last
     */
    LAST('M'),

    /**
     * Number of trades
     */
    NUMBER_OF_TRADES('N'),

    /**
     * Previous Closing Price
     */
    PREVIOUS_CLOSING_PRICE('Q'),

    /**
     * Opening volatility
     */
    OPENING_VOLATILITY('R'),

    /**
     * Published volume
     */
    PUBLISHED_VOLUME('V'),

    /**
     * Published volume order modality
     */
    PUBLISHED_VOLUME_ORDER_MODALITY('v'),

    /**
     * Volume of Last trade
     */
    VOLUME_OF_LAST_TRADE('W'),

    /**
     * Low
     */
    LOW('Z'),

    /**
     * Minimum Ask
     */
    MINIMUM_ASK('z'),

    /**
     * Closing price
     */
    CLOSING_PRICE('j'),

    /**
     * Closing yield
     */
    CLOSING_YIELD('k'),

    /**
     * Volatility
     */
    VOLATILITY('l'),

    /**
     * Delta
     */
    DELTA('m'),

    /**
     * Forward price
     */
    FORWARD_PRICE('n');

    private static final DataCode[] BY_WIRE = new DataCode[256];

    static {
        for (DataCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DataCode(char wire) {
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
    public static DataCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
