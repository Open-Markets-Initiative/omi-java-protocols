package omi.lseg.lse24.mifid2posttraderecovery.gtp.v2_0.enums;

import java.util.Optional;

/**
 * Trading mode the trade was executed under.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingMode {

    /**
     * Out Of Main Session Trading
     */
    OUT_OF_MAIN_SESSION_TRADING('4', "Out Of Main Session Trading");

    private final char wire;

    private final String description;

    TradingMode(char wire, String description) {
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
    public static Optional<TradingMode> fromWire(char wire) {
        return wire == '4' ? Optional.of(OUT_OF_MAIN_SESSION_TRADING) : Optional.empty();
    }
}
