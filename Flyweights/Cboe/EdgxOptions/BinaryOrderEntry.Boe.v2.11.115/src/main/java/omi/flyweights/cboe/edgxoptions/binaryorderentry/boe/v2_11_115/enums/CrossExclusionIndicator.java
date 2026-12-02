package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the CrossExclusionIndicator values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossExclusionIndicator {

    /**
     * Contracts were executed in auction against Contra party or against a resting order when auction was initiated
     */
    CONTRACTS_WERE_EXECUTED_IN_AUCTION_AGAINST_CONTRA_PARTY_OR('N'),

    /**
     * Contracts were executed in auction against another party
     */
    CONTRACTS_WERE_EXECUTED_IN_AUCTION_AGAINST_ANOTHER_PARTY('Y');

    private static final CrossExclusionIndicator[] BY_WIRE = new CrossExclusionIndicator[256];

    static {
        for (CrossExclusionIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CrossExclusionIndicator(char wire) {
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
    public static CrossExclusionIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
