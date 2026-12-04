package omi.flyweights.gpw.wse.orderbook.xdp.v6_8.enums;

/**
 * Indicates the status of the retransmission for the instance of the trading engine
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RetransmissionIndicator {

    /**
     * Beginning Of The Retransmission
     */
    BEGINNING_OF_THE_RETRANSMISSION('B'),

    /**
     * End Of The Retransmission
     */
    END_OF_THE_RETRANSMISSION('E');

    private static final RetransmissionIndicator[] BY_WIRE = new RetransmissionIndicator[256];

    static {
        for (RetransmissionIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RetransmissionIndicator(char wire) {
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
    public static RetransmissionIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
