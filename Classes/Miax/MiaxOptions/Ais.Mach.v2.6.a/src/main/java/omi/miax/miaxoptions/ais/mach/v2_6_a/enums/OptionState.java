package omi.miax.miaxoptions.ais.mach.v2_6_a.enums;

import java.util.Optional;

/**
 * Option State
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionState {

    /**
     * Pre Open
     */
    PRE_OPEN('P', "Pre Open"),

    /**
     * Open But No Fsrp
     */
    OPEN_BUT_NO_FSRP('N', "Open But No Fsrp"),

    /**
     * Open With Fsrp
     */
    OPEN_WITH_FSRP('O', "Open With Fsrp");

    private final char wire;

    private final String description;

    OptionState(char wire, String description) {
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
    public static Optional<OptionState> fromWire(char wire) {
        return switch (wire) {
            case 'P' -> Optional.of(PRE_OPEN);
            case 'N' -> Optional.of(OPEN_BUT_NO_FSRP);
            case 'O' -> Optional.of(OPEN_WITH_FSRP);
            default -> Optional.empty();
        };
    }
}
