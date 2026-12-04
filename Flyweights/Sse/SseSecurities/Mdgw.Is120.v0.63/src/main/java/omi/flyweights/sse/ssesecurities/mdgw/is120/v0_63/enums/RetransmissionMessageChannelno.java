package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums;

/**
 * Channel number
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RetransmissionMessageChannelno {

    /**
     * Non-matched trading tick-by-tick market data
     */
    NONMATCHED_TRADING_TICKBYTICK_MARKET_DATA(100);

    private static final RetransmissionMessageChannelno[] VALUES = values();

    private final int wire;

    RetransmissionMessageChannelno(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RetransmissionMessageChannelno get(int wire) {
        for (RetransmissionMessageChannelno value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
