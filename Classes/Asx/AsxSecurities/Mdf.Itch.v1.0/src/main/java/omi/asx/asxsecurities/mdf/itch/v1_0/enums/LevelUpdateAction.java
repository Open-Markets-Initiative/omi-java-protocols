package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * Type of market update action.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LevelUpdateAction {

    /**
     * New price level added, or the number of price levels reduced with contents changed
     */
    NEW('N', "New price level added, or the number of price levels reduced with contents changed"),

    /**
     * Number of price levels remain the same but the contents of the price level changed
     */
    CHANGE('C', "Number of price levels remain the same but the contents of the price level changed"),

    /**
     * Price level removed compared to the last update
     */
    DELETE_FROM('D', "Price level removed compared to the last update");

    private final char wire;

    private final String description;

    LevelUpdateAction(char wire, String description) {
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
    public static Optional<LevelUpdateAction> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(NEW);
            case 'C' -> Optional.of(CHANGE);
            case 'D' -> Optional.of(DELETE_FROM);
            default -> Optional.empty();
        };
    }
}
