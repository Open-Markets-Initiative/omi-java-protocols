package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

import java.util.Optional;

/**
 * Specifies the purpose or type of Allocation message.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AllocType {

    /**
     * PostTradeEdit
     */
    POST_TRADE_EDIT((short) 100, "PostTradeEdit"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue");

    private final short wire;

    private final String description;

    AllocType(short wire, String description) {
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
    public static Optional<AllocType> fromWire(short wire) {
        return switch (wire) {
            case 100 -> Optional.of(POST_TRADE_EDIT);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
