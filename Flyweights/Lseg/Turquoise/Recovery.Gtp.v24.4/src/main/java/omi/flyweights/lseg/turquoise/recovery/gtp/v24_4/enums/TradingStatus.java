package omi.flyweights.lseg.turquoise.recovery.gtp.v24_4.enums;

/**
 * Current Trading status of the Instrument. Populated only when the message is sent at the end of individual order book snapshots during a trading session.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Halted Matching Partition Suspended
     */
    HALTED_MATCHING_PARTITION_SUSPENDED('J'),

    /**
     * Halted System Suspended
     */
    HALTED_SYSTEM_SUSPENDED('K'),

    /**
     * Halted Regulatory Halt
     */
    HALTED_REGULATORY_HALT('P'),

    /**
     * Regular Trading Start Of Trqb Session
     */
    REGULAR_TRADING_START_OF_TRQB_SESSION('T'),

    /**
     * End Of Regular Trading End Of Trqb Session
     */
    END_OF_REGULAR_TRADING_END_OF_TRQB_SESSION('t'),

    /**
     * Closed
     */
    CLOSED('c'),

    /**
     * Suspended
     */
    SUSPENDED('2'),

    /**
     * No Active Session
     */
    NO_ACTIVE_SESSION('w');

    private static final TradingStatus[] BY_WIRE = new TradingStatus[256];

    static {
        for (TradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingStatus(char wire) {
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
    public static TradingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
