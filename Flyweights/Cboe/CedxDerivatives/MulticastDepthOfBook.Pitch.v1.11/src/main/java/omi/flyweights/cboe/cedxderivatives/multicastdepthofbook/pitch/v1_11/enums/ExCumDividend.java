package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.enums;

/**
 * MMT Level 3.6
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExCumDividend {

    /**
     * Ex Cum Special Dividend If Optionally Set By Reporting Party
     */
    EX_CUM_SPECIAL_DIVIDEND_IF_OPTIONALLY_SET_BY_REPORTING_PARTY('E'),

    /**
     * Not Specified
     */
    NOT_SPECIFIED('-');

    private static final ExCumDividend[] BY_WIRE = new ExCumDividend[256];

    static {
        for (ExCumDividend value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExCumDividend(char wire) {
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
    public static ExCumDividend get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
