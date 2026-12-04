package omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums;

import java.util.Optional;

/**
 * 1 = Acknowledgement, 2 = Expired, 3 = Rejected
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteRequestStatus {

    /**
     * Acknowledgement
     */
    ACKNOWLEDGEMENT((short) 1, "Acknowledgement"),

    /**
     * Expired
     */
    EXPIRED((short) 2, "Expired"),

    /**
     * Rejected
     */
    REJECTED((short) 3, "Rejected");

    private final short wire;

    private final String description;

    QuoteRequestStatus(short wire, String description) {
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
    public static Optional<QuoteRequestStatus> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(ACKNOWLEDGEMENT);
            case 2 -> Optional.of(EXPIRED);
            case 3 -> Optional.of(REJECTED);
            default -> Optional.empty();
        };
    }
}
