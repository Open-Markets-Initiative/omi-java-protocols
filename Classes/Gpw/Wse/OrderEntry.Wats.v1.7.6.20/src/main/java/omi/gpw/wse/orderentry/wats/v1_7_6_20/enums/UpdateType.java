package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Indicates a type of the BidOfferUpdate message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UpdateType {

    /**
     * Ipo
     */
    IPO((short) 1, "Ipo"),

    /**
     * Tender Offer
     */
    TENDER_OFFER((short) 2, "Tender Offer");

    private final short wire;

    private final String description;

    UpdateType(short wire, String description) {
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
    public static Optional<UpdateType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(IPO);
            case 2 -> Optional.of(TENDER_OFFER);
            default -> Optional.empty();
        };
    }
}
