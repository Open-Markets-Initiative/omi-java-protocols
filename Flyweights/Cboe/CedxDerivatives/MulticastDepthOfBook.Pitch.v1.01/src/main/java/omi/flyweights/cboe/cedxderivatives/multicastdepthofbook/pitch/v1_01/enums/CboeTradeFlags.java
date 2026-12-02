package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.enums;

/**
 * See the EU Column in§4.9.6, p. 19 for possible values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CboeTradeFlags {

    /**
     * Eu The Trade Was Reported To Cboe On Time And In The Main Session
     */
    EU_THE_TRADE_WAS_REPORTED_TO_CBOE_ON_TIME_AND_IN_THE_MAIN_SESSION('4'),

    /**
     * Eu The Trade Was Reported To Cboe Late
     */
    EU_THE_TRADE_WAS_REPORTED_TO_CBOE_LATE('5'),

    /**
     * Eu The Trade Was Reported To Cboe Out Of The Main Session
     */
    EU_THE_TRADE_WAS_REPORTED_TO_CBOE_OUT_OF_THE_MAIN_SESSION('6'),

    /**
     * Eu The Trade Was Reported To Cboe Late And Out Of The Main Session
     */
    EU_THE_TRADE_WAS_REPORTED_TO_CBOE_LATE_AND_OUT_OF_THE_MAIN_SESSION('7');

    private static final CboeTradeFlags[] BY_WIRE = new CboeTradeFlags[256];

    static {
        for (CboeTradeFlags value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CboeTradeFlags(char wire) {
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
    public static CboeTradeFlags get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
