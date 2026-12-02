package omi.flyweights.siac.opra.output.obi.v6_3_a.enums;

/**
 * Message identifier
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageCategory {

    /**
     * Administrative Message
     */
    ADMINISTRATIVE('C'),

    /**
     * Control Message
     */
    CONTROL('H'),

    /**
     * Equity And Index Last Sale Message
     */
    EQUITY_AND_INDEX_LAST_SALE('a'),

    /**
     * Open Interest Message
     */
    OPEN_INTEREST('d'),

    /**
     * Equity And Index End Of Day Summary Message
     */
    EQUITY_AND_INDEX_END_OF_DAY_SUMMARY('f'),

    /**
     * Long Equity And Index Quote Message
     */
    LONG_EQUITY_AND_INDEX_QUOTE('k'),

    /**
     * Short Equity And Index Quote Message
     */
    SHORT_EQUITY_AND_INDEX_QUOTE('q'),

    /**
     * Series Mapping Message Used To Report Mapping Information For Each Option Series To The Output Line It Is Assigned For The Current Opra Session
     */
    SERIES_MAPPING('R'),

    /**
     * Underlying Value Message Sub Dispatch Handled At The Category Message Type Low Byte Level
     */
    UNDERLYING_VALUE('Y');

    private static final MessageCategory[] BY_WIRE = new MessageCategory[256];

    static {
        for (MessageCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageCategory(char wire) {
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
    public static MessageCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
