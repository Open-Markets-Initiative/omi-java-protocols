package omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.enums;

/**
 * Settlement terms of the cross
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlementType {

    /**
     * Regular Settlement
     */
    REGULAR_SETTLEMENT('0'),

    /**
     * Cash (T+0)
     */
    CASH('1'),

    /**
     * Next Day (T+1)
     */
    NEXT_DAY('2'),

    /**
     * Delayed Delivery
     */
    DELAYED_DELIVERY('3');

    private static final SettlementType[] BY_WIRE = new SettlementType[256];

    static {
        for (SettlementType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SettlementType(char wire) {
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
    public static SettlementType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
