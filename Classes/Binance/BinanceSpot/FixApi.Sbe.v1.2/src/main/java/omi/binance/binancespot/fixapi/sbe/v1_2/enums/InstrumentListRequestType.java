package omi.binance.binancespot.fixapi.sbe.v1_2.enums;

import java.util.Optional;

/**
 * InstrumentListRequestType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentListRequestType {

    /**
     * SingleInstrument
     */
    SINGLE_INSTRUMENT((short) 0, "SingleInstrument"),

    /**
     * AllInstruments
     */
    ALL_INSTRUMENTS((short) 4, "AllInstruments"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254, "NonRepresentable");

    private final short wire;

    private final String description;

    InstrumentListRequestType(short wire, String description) {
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
    public static Optional<InstrumentListRequestType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(SINGLE_INSTRUMENT);
            case 4 -> Optional.of(ALL_INSTRUMENTS);
            case 254 -> Optional.of(NON_REPRESENTABLE);
            default -> Optional.empty();
        };
    }
}
