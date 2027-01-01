package omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.enums;

import java.util.Optional;

/**
 * Business segment the trade belongs to
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Segment {

    /**
     * Equity Derivatives Fo
     */
    EQUITY_DERIVATIVES_FO((short) 1, "Equity Derivatives Fo"),

    /**
     * Currency Derivatives
     */
    CURRENCY_DERIVATIVES((short) 2, "Currency Derivatives"),

    /**
     * Capital Markets Cash Equity
     */
    CAPITAL_MARKETS_CASH_EQUITY((short) 3, "Capital Markets Cash Equity"),

    /**
     * Slbm Markets
     */
    SLBM_MARKETS((short) 4, "Slbm Markets"),

    /**
     * Commodity Derivatives
     */
    COMMODITY_DERIVATIVES((short) 5, "Commodity Derivatives");

    private final short wire;

    private final String description;

    Segment(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<Segment> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(EQUITY_DERIVATIVES_FO);
            case 2 -> Optional.of(CURRENCY_DERIVATIVES);
            case 3 -> Optional.of(CAPITAL_MARKETS_CASH_EQUITY);
            case 4 -> Optional.of(SLBM_MARKETS);
            case 5 -> Optional.of(COMMODITY_DERIVATIVES);
            default -> Optional.empty();
        };
    }
}
