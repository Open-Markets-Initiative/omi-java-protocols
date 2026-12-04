package omi.a2x.a2xequities.tradingprotocol.atp.v2_9_3.enums;

import java.util.Optional;

/**
 * Clearing CCP code
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CcpCode {

    /**
     * Self clearing
     */
    SELF_CLEARING((short) 1, "Self clearing"),

    /**
     * Emcfnl 2 A
     */
    EMCFNL_2A((short) 2, "Emcfnl 2 A");

    private final short wire;

    private final String description;

    CcpCode(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<CcpCode> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(SELF_CLEARING);
            case 2 -> Optional.of(EMCFNL_2A);
            default -> Optional.empty();
        };
    }
}
