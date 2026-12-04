package omi.gpw.wse.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Indicates the authority which required the short sale change
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Authority {

    /**
     * Wse
     */
    WSE('1', "Wse"),

    /**
     * Kdpw
     */
    KDPW('2', "Kdpw"),

    /**
     * Knf
     */
    KNF('3', "Knf");

    private final char wire;

    private final String description;

    Authority(char wire, String description) {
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
    public static Optional<Authority> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(WSE);
            case '2' -> Optional.of(KDPW);
            case '3' -> Optional.of(KNF);
            default -> Optional.empty();
        };
    }
}
