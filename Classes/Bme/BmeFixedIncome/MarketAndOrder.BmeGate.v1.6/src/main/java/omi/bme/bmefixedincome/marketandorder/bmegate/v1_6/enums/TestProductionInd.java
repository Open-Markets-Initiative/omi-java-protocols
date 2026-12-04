package omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

import java.util.Optional;

/**
 * T: Test P: Production
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TestProductionInd {

    /**
     * T: Test
     */
    TEST('T', "T: Test"),

    /**
     * P: Production
     */
    PRODUCTION('P', "P: Production");

    private final char wire;

    private final String description;

    TestProductionInd(char wire, String description) {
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
    public static Optional<TestProductionInd> fromWire(char wire) {
        return switch (wire) {
            case 'T' -> Optional.of(TEST);
            case 'P' -> Optional.of(PRODUCTION);
            default -> Optional.empty();
        };
    }
}
