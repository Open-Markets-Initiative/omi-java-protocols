package omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.enums;

import java.util.Optional;

/**
 * Long Term Option value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LongTermOption {

    /**
     * Far month expiration (as defined by Sapphire rules)
     */
    YES('Y', "Far month expiration (as defined by Sapphire rules)"),

    /**
     * Near month expiration (as defined by Sapphire rules)
     */
    NO('N', "Near month expiration (as defined by Sapphire rules)");

    private final char wire;

    private final String description;

    LongTermOption(char wire, String description) {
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
    public static Optional<LongTermOption> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(YES);
            case 'N' -> Optional.of(NO);
            default -> Optional.empty();
        };
    }
}
