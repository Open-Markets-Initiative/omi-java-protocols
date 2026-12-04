package omi.nasdaq.phlxoptions.quoting.sqf.v9_0.enums;

import java.util.Optional;

/**
 * N=User requested (Simple Instruments), n=User requested (Complex Instruments), K=Post-Killswitch (All Instruments)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReentryScope {

    /**
     * User requested (Simple Instruments)
     */
    USER_REQUESTED_SIMPLE('N', "User requested (Simple Instruments)"),

    /**
     * User requested (Complex Instruments)
     */
    USER_REQUESTED_COMPLEX('n', "User requested (Complex Instruments)"),

    /**
     * Post-Killswitch (All Instruments)
     */
    POST_KILLSWITCH('K', "Post-Killswitch (All Instruments)");

    private final char wire;

    private final String description;

    ReentryScope(char wire, String description) {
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
    public static Optional<ReentryScope> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(USER_REQUESTED_SIMPLE);
            case 'n' -> Optional.of(USER_REQUESTED_COMPLEX);
            case 'K' -> Optional.of(POST_KILLSWITCH);
            default -> Optional.empty();
        };
    }
}
