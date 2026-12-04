package omi.flyweights.gpw.bondspot.pricesandtrades.xdp.v6_8.enums;

/**
 * If the trade took place during the opening auction or during the core session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpeningTradeIndicator {

    /**
     * Opening
     */
    OPENING('O'),

    /**
     * Core Continuous
     */
    CORE_CONTINUOUS('S'),

    /**
     * Bond Spot Always Fills The Field With A Space
     */
    BOND_SPOT_ALWAYS_FILLS_THE_FIELD_WITH_A_SPACE(' ');

    private static final OpeningTradeIndicator[] BY_WIRE = new OpeningTradeIndicator[256];

    static {
        for (OpeningTradeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpeningTradeIndicator(char wire) {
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
    public static OpeningTradeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
