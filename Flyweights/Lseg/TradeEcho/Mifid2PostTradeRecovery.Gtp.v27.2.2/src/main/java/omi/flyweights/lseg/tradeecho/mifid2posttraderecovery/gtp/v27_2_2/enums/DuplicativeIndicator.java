package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v27_2_2.enums;

/**
 * Duplicative indicator short code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DuplicativeIndicator {

    /**
     * Duplicative Trade Report
     */
    DUPLICATIVE_TRADE_REPORT('1'),

    /**
     * Intra Group Trade
     */
    INTRA_GROUP_TRADE('2'),

    /**
     * Duplicative Trade Report And Intra Group Trade
     */
    DUPLICATIVE_TRADE_REPORT_AND_INTRA_GROUP_TRADE('3'),

    /**
     * Cross Border Duplicative Trade Report
     */
    CROSS_BORDER_DUPLICATIVE_TRADE_REPORT('4'),

    /**
     * Duplicative Trade Report And Cross Border Duplicative Trade Report
     */
    DUPLICATIVE_TRADE_REPORT_AND_CROSS_BORDER_DUPLICATIVE_TRADE_REPORT('5'),

    /**
     * Duplicative Trade Report And Intra Group Trade And Cross Border Duplicative Trade Report
     */
    DUPLICATIVE_TRADE_REPORT_AND_INTRA_GROUP_TRADE_AND_CROSS_BORDER_DUPLICATIVE_TRADE_REPORT('6'),

    /**
     * Intra Group Trade And Cross Border Duplicative Trade Report
     */
    INTRA_GROUP_TRADE_AND_CROSS_BORDER_DUPLICATIVE_TRADE_REPORT('7'),

    /**
     * Unique Trade Report
     */
    UNIQUE_TRADE_REPORT('-');

    private static final DuplicativeIndicator[] BY_WIRE = new DuplicativeIndicator[256];

    static {
        for (DuplicativeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DuplicativeIndicator(char wire) {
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
    public static DuplicativeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
