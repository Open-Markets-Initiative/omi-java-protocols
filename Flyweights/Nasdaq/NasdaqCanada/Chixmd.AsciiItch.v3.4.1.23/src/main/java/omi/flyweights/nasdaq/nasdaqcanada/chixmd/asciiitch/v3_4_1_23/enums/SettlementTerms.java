package omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.enums;

/**
 * T = Cash Today; D = Delayed Delivery
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlementTerms {

    /**
     * Cash Today
     */
    CASH_TODAY('T'),

    /**
     * Delayed Delivery
     */
    DELAYED_DELIVERY('D');

    private static final SettlementTerms[] BY_WIRE = new SettlementTerms[256];

    static {
        for (SettlementTerms value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SettlementTerms(char wire) {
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
    public static SettlementTerms get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
