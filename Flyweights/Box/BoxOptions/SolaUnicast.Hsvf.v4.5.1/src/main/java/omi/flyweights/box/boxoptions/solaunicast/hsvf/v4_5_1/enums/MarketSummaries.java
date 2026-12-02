package omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums;

/**
 * Client wants to receive the market summaries and the Instrument key messages
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketSummaries {

    /**
     * Only The Market Summaries And The Instrument Key Messages
     */
    YES('Y'),

    /**
     * Regular Market Messages With The Summaries And The Instrument Key Messages
     */
    NO('N');

    private static final MarketSummaries[] BY_WIRE = new MarketSummaries[256];

    static {
        for (MarketSummaries value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketSummaries(char wire) {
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
    public static MarketSummaries get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
