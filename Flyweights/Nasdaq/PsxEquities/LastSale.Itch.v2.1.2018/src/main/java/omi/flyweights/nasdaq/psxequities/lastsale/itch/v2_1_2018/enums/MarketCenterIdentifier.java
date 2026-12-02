package omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2018.enums;

/**
 * Denotes the PSX market system that generated the trade report message.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCenterIdentifier {

    /**
     * PSX execution system
     */
    PSX_EXECUTION_SYSTEM('X');

    private static final MarketCenterIdentifier[] BY_WIRE = new MarketCenterIdentifier[256];

    static {
        for (MarketCenterIdentifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketCenterIdentifier(char wire) {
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
    public static MarketCenterIdentifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
