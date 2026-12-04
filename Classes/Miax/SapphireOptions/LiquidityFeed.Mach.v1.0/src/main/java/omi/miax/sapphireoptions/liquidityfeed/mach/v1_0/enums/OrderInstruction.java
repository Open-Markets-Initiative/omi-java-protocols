package omi.miax.sapphireoptions.liquidityfeed.mach.v1_0.enums;

import java.util.Optional;

/**
 * Order instruction that came with the order.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderInstruction {

    /**
     * Routable
     */
    ROUTABLE('R', "Routable"),

    /**
     * Do Not Route (DNR)
     */
    DO_NOT_ROUTE('D', "Do Not Route (DNR)"),

    /**
     * Post Only
     */
    POST_ONLY('P', "Post Only");

    private final char wire;

    private final String description;

    OrderInstruction(char wire, String description) {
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
    public static Optional<OrderInstruction> fromWire(char wire) {
        return switch (wire) {
            case 'R' -> Optional.of(ROUTABLE);
            case 'D' -> Optional.of(DO_NOT_ROUTE);
            case 'P' -> Optional.of(POST_ONLY);
            default -> Optional.empty();
        };
    }
}
