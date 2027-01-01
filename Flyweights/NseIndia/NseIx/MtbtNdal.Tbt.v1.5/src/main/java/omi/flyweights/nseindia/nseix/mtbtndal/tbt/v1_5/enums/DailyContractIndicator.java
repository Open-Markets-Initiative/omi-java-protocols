package omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.enums;

/**
 * Indicates whether the contract is categorized as a Daily contract
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DailyContractIndicator {

    /**
     * Daily Contract
     */
    DAILY_CONTRACT('D'),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('N');

    private static final DailyContractIndicator[] BY_WIRE = new DailyContractIndicator[256];

    static {
        for (DailyContractIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DailyContractIndicator(char wire) {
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
    public static DailyContractIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
