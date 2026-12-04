package omi.gpw.bondspot.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Indicates to which category, the security belongs
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentCategory {

    /**
     * Stock
     */
    STOCK('A', "Stock"),

    /**
     * Warrant And Certificate
     */
    WARRANT_AND_CERTIFICATE('W', "Warrant And Certificate"),

    /**
     * Tracker
     */
    TRACKER('T', "Tracker"),

    /**
     * Index
     */
    INDEX('I', "Index"),

    /**
     * Future
     */
    FUTURE('F', "Future"),

    /**
     * Option
     */
    OPTION('X', "Option"),

    /**
     * Bond Quoted On Information Fixing
     */
    BOND_QUOTED_ON_INFORMATION_FIXING('Z', "Bond Quoted On Information Fixing"),

    /**
     * Treasury Bills And Bonds Not Quoted On Information Fixing
     */
    TREASURY_BILLS_AND_BONDS_NOT_QUOTED_ON_INFORMATION_FIXING('O', "Treasury Bills And Bonds Not Quoted On Information Fixing");

    private final char wire;

    private final String description;

    InstrumentCategory(char wire, String description) {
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
    public static Optional<InstrumentCategory> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(STOCK);
            case 'W' -> Optional.of(WARRANT_AND_CERTIFICATE);
            case 'T' -> Optional.of(TRACKER);
            case 'I' -> Optional.of(INDEX);
            case 'F' -> Optional.of(FUTURE);
            case 'X' -> Optional.of(OPTION);
            case 'Z' -> Optional.of(BOND_QUOTED_ON_INFORMATION_FIXING);
            case 'O' -> Optional.of(TREASURY_BILLS_AND_BONDS_NOT_QUOTED_ON_INFORMATION_FIXING);
            default -> Optional.empty();
        };
    }
}
