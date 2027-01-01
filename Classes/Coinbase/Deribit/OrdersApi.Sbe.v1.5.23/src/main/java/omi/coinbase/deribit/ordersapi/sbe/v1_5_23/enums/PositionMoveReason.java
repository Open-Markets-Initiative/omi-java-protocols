package omi.coinbase.deribit.ordersapi.sbe.v1_5_23.enums;

import java.util.Optional;

/**
 * reason
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum PositionMoveReason {

    /**
     * position absorbed by a Liquidity Support Provider
     */
    LSP((byte) 1, "position absorbed by a Liquidity Support Provider"),

    /**
     * position assigned by Auto-Deleveraging
     */
    ADL((byte) 2, "position assigned by Auto-Deleveraging");

    private final byte wire;

    private final String description;

    PositionMoveReason(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<PositionMoveReason> fromWire(byte wire) {
        return switch (wire) {
            case 1 -> Optional.of(LSP);
            case 2 -> Optional.of(ADL);
            default -> Optional.empty();
        };
    }
}
