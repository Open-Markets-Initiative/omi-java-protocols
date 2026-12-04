package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * Exchange Order Type.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum ExchangeOrderType {

    /**
     * Undefined
     */
    UNDEFINED(0x0L, "Undefined"),

    /**
     * Price Stabilisation
     */
    PRICE_STABILISATION(0x8L, "Price Stabilisation"),

    /**
     * Centre Point
     */
    CENTRE_POINT(0x40L, "Centre Point");

    private final long wire;

    private final String description;

    ExchangeOrderType(long wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public long wire() {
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
    public static Optional<ExchangeOrderType> fromWire(long wire) {
        if (wire == 0L) {
            return Optional.of(UNDEFINED);
        }
        if (wire == 8L) {
            return Optional.of(PRICE_STABILISATION);
        }
        if (wire == 64L) {
            return Optional.of(CENTRE_POINT);
        }
        return Optional.empty();
    }
}
