package omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

import java.util.Optional;

/**
 * Type of Mass Cancellation.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelType {

    /**
     * All Firm Orders For An Instrument
     */
    ALL_FIRM_ORDERS_FOR_AN_INSTRUMENT((byte) 3, "All Firm Orders For An Instrument"),

    /**
     * All Firm Orders In A Segment
     */
    ALL_FIRM_ORDERS_IN_A_SEGMENT((byte) 4, "All Firm Orders In A Segment"),

    /**
     * All Orders Submitted By The Comp Id
     */
    ALL_ORDERS_SUBMITTED_BY_THE_COMP_ID((byte) 7, "All Orders Submitted By The Comp Id"),

    /**
     * All Firm Orders
     */
    ALL_FIRM_ORDERS((byte) 8, "All Firm Orders"),

    /**
     * All Orders Submitted By The Comp Id For An Instrument
     */
    ALL_ORDERS_SUBMITTED_BY_THE_COMP_ID_FOR_AN_INSTRUMENT((byte) 9, "All Orders Submitted By The Comp Id For An Instrument"),

    /**
     * All Orders Submitted By The Comp Id For A Segment
     */
    ALL_ORDERS_SUBMITTED_BY_THE_COMP_ID_FOR_A_SEGMENT((byte) 15, "All Orders Submitted By The Comp Id For A Segment");

    private final byte wire;

    private final String description;

    MassCancelType(byte wire, String description) {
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
    public static Optional<MassCancelType> fromWire(byte wire) {
        return switch (wire) {
            case 3 -> Optional.of(ALL_FIRM_ORDERS_FOR_AN_INSTRUMENT);
            case 4 -> Optional.of(ALL_FIRM_ORDERS_IN_A_SEGMENT);
            case 7 -> Optional.of(ALL_ORDERS_SUBMITTED_BY_THE_COMP_ID);
            case 8 -> Optional.of(ALL_FIRM_ORDERS);
            case 9 -> Optional.of(ALL_ORDERS_SUBMITTED_BY_THE_COMP_ID_FOR_AN_INSTRUMENT);
            case 15 -> Optional.of(ALL_ORDERS_SUBMITTED_BY_THE_COMP_ID_FOR_A_SEGMENT);
            default -> Optional.empty();
        };
    }
}
