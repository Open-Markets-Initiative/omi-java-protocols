package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.enums;

/**
 * The Currency in which the Product settles
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlementCurrency {

    /**
     * Usd
     */
    USD('U');

    private static final SettlementCurrency[] BY_WIRE = new SettlementCurrency[256];

    static {
        for (SettlementCurrency value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SettlementCurrency(char wire) {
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
    public static SettlementCurrency get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
