package omi.coinbase.deribit.ordersapi.sbe.v1_5_23.enums;

import java.util.Optional;

/**
 * role
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum Role {

    /**
     * this portfolio is the source of the move (the liquidated portfolio)
     */
    TAKER((byte) 1, "this portfolio is the source of the move (the liquidated portfolio)"),

    /**
     * this portfolio received the moved position (LSP or ADL counterparty)
     */
    MAKER((byte) 2, "this portfolio received the moved position (LSP or ADL counterparty)");

    private final byte wire;

    private final String description;

    Role(byte wire, String description) {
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
    public static Optional<Role> fromWire(byte wire) {
        return switch (wire) {
            case 1 -> Optional.of(TAKER);
            case 2 -> Optional.of(MAKER);
            default -> Optional.empty();
        };
    }
}
