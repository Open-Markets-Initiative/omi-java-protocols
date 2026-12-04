package omi.gpw.bondspot.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Defines the market the instrument belongs to
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Market {

    /**
     * Primary Market
     */
    PRIMARY_MARKET('P', "Primary Market"),

    /**
     * Parallel Market
     */
    PARALLEL_MARKET('R', "Parallel Market"),

    /**
     * New Connect Market Price Driven Market
     */
    NEW_CONNECT_MARKET_PRICE_DRIVEN_MARKET('Z', "New Connect Market Price Driven Market"),

    /**
     * New Connect Marketorder Driven Market
     */
    NEW_CONNECT_MARKETORDER_DRIVEN_MARKET('C', "New Connect Marketorder Driven Market"),

    /**
     * Catalyst Regulated Market
     */
    CATALYST_REGULATED_MARKET('O', "Catalyst Regulated Market"),

    /**
     * Catalyst Aso
     */
    CATALYST_ASO('N', "Catalyst Aso");

    private final char wire;

    private final String description;

    Market(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<Market> fromWire(char wire) {
        return switch (wire) {
            case 'P' -> Optional.of(PRIMARY_MARKET);
            case 'R' -> Optional.of(PARALLEL_MARKET);
            case 'Z' -> Optional.of(NEW_CONNECT_MARKET_PRICE_DRIVEN_MARKET);
            case 'C' -> Optional.of(NEW_CONNECT_MARKETORDER_DRIVEN_MARKET);
            case 'O' -> Optional.of(CATALYST_REGULATED_MARKET);
            case 'N' -> Optional.of(CATALYST_ASO);
            default -> Optional.empty();
        };
    }
}
