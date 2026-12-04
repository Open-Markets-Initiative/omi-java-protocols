package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums;

import java.util.Optional;

/**
 * Settlement type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SettlType {

    /**
     * Multilateral Netting
     */
    MULTILATERAL_NETTING(103, "Multilateral Netting"),

    /**
     * Gross Settlement
     */
    GROSS_SETTLEMENT(104, "Gross Settlement");

    private final int wire;

    private final String description;

    SettlType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<SettlType> fromWire(int wire) {
        return switch (wire) {
            case 103 -> Optional.of(MULTILATERAL_NETTING);
            case 104 -> Optional.of(GROSS_SETTLEMENT);
            default -> Optional.empty();
        };
    }
}
