package omi.miax.pearlequities.expressorders.meo.v2_5.enums;

import java.util.Optional;

/**
 * NBBO Setter
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NbboSetter {

    /**
     * Order Set New Nbbo
     */
    ORDER_SET_NEW_NBBO('Y', "Order Set New Nbbo"),

    /**
     * Order Did Not Set New Nbbo
     */
    ORDER_DID_NOT_SET_NEW_NBBO('N', "Order Did Not Set New Nbbo");

    private final char wire;

    private final String description;

    NbboSetter(char wire, String description) {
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
    public static Optional<NbboSetter> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(ORDER_SET_NEW_NBBO);
            case 'N' -> Optional.of(ORDER_DID_NOT_SET_NEW_NBBO);
            default -> Optional.empty();
        };
    }
}
