package omi.gpw.wse.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Indicates the state of the instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentState {

    /**
     * Halted
     */
    HALTED('H', "Halted"),

    /**
     * Auction
     */
    AUCTION('A', "Auction"),

    /**
     * Inherited Following The State Of The Class The Instrument Belongs To
     */
    INHERITED_FOLLOWING_THE_STATE_OF_THE_CLASS_THE_INSTRUMENT_BELONGS_TO(' ', "Inherited Following The State Of The Class The Instrument Belongs To");

    private final char wire;

    private final String description;

    InstrumentState(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<InstrumentState> fromWire(char wire) {
        return switch (wire) {
            case 'H' -> Optional.of(HALTED);
            case 'A' -> Optional.of(AUCTION);
            case ' ' -> Optional.of(INHERITED_FOLLOWING_THE_STATE_OF_THE_CLASS_THE_INSTRUMENT_BELONGS_TO);
            default -> Optional.empty();
        };
    }
}
