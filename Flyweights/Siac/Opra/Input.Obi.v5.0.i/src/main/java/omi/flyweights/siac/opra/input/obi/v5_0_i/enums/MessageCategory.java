package omi.flyweights.siac.opra.input.obi.v5_0_i.enums;

/**
 * Identifies the message category, drives first level dispatch
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageCategory {

    /**
     * Equity And Index Last Sale Message Used To Report Equity And Index Options Last Sale Information
     */
    EQUITY_AND_INDEX_LAST_SALE('a'),

    /**
     * Equity And Index End Of Day Summary Message Providing Per Symbol Open High Low Last Net Change And Underlying Information
     */
    EQUITY_AND_INDEX_END_OF_DAY_SUMMARY('f'),

    /**
     * Long Equity And Index Quote Message Containing A Full Quote Using Four Byte Integers For Prices And Sizes
     */
    LONG_EQUITY_AND_INDEX_QUOTE('k'),

    /**
     * Short Equity And Index Quote Message Containing A Short Quote Using Two Byte Unsigned Integers For Prices And Sizes
     */
    SHORT_EQUITY_AND_INDEX_QUOTE('q'),

    /**
     * Administrative Unformatted Message Carrying Free Form Printable Ascii Text Up To 200 Characters
     */
    ADMINISTRATIVE('C'),

    /**
     * Control Message Performs Specified Control Functions Consists Of Standard Message Header Only
     */
    CONTROL('H'),

    /**
     * Sequence Number Status Messages Synchronize Block Sequence Numbers And Retrieve Message Counts
     */
    SEQUENCE_NUMBER_STATUS('N'),

    /**
     * Underlying Value Message Containing Index Values For The Underlying Security
     */
    UNDERLYING_VALUE_MESSAGE('Y');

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
