package omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums;

import java.util.Optional;

/**
 * Time in force
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * Order Add Extended only; mandatory when orderType = 16 (RFQ Quote)
     */
    DAY((short) 1, "Order Add Extended only; mandatory when orderType = 16 (RFQ Quote)"),

    /**
     * Fill or Kill (FOK)
     */
    FILL_OR_KILL((short) 2, "Fill or Kill (FOK)"),

    /**
     * Immediate or Cancel (IOC)
     */
    IMMEDIATE_OR_CANCEL((short) 3, "Immediate or Cancel (IOC)"),

    /**
     * Good Till Date (GTD), Order Add Extended only
     */
    GOOD_TILL_DATE((short) 4, "Good Till Date (GTD), Order Add Extended only");

    private final short wire;

    private final String description;

    TimeInForce(short wire, String description) {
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
    public static Optional<TimeInForce> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(DAY);
            case 2 -> Optional.of(FILL_OR_KILL);
            case 3 -> Optional.of(IMMEDIATE_OR_CANCEL);
            case 4 -> Optional.of(GOOD_TILL_DATE);
            default -> Optional.empty();
        };
    }
}
