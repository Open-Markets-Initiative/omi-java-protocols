package omi.aquis.aquisequities.tradingprotocol.atp.v4_5.enums;

import java.util.Optional;

/**
 * IOI order type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IoiOrderType {

    /**
     * Mid pegged (AMP)
     */
    MID_PEGGED((short) 12, "Mid pegged (AMP)"),

    /**
     * Aquis Vwap Match
     */
    AQUIS_VWAP_MATCH((short) 17, "Aquis Vwap Match"),

    /**
     * Targeted Aquis Vwap Match
     */
    TARGETED_AQUIS_VWAP_MATCH((short) 18, "Targeted Aquis Vwap Match"),

    /**
     * Reserved
     */
    RESERVED((short) 20, "Reserved");

    private final short wire;

    private final String description;

    IoiOrderType(short wire, String description) {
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
    public static Optional<IoiOrderType> fromWire(short wire) {
        return switch (wire) {
            case 12 -> Optional.of(MID_PEGGED);
            case 17 -> Optional.of(AQUIS_VWAP_MATCH);
            case 18 -> Optional.of(TARGETED_AQUIS_VWAP_MATCH);
            case 20 -> Optional.of(RESERVED);
            default -> Optional.empty();
        };
    }
}
