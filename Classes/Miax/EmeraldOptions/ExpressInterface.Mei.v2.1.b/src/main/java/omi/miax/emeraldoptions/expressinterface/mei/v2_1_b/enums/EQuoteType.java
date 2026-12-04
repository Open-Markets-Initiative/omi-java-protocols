package omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.enums;

import java.util.Optional;

/**
 * Type of eQuote
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EQuoteType {

    /**
     * OPG (good for Opening transaction only)
     */
    OPG('O', "OPG (good for Opening transaction only)"),

    /**
     * AOC (good for specified Event only)
     */
    AOC('A', "AOC (good for specified Event only)"),

    /**
     * IOC (Immediate match or cancel)
     */
    IOC('I', "IOC (Immediate match or cancel)"),

    /**
     * FOK (Fill-Or-Kill; IOC+All-or-None)
     */
    FOK('F', "FOK (Fill-Or-Kill; IOC+All-or-None)"),

    /**
     * ISO (IOC; Ignore ABBO and match)
     */
    ISO('S', "ISO (IOC; Ignore ABBO and match)"),

    /**
     * n/a (Future use)
     */
    FUTURE_USE('P', "n/a (Future use)");

    private final char wire;

    private final String description;

    EQuoteType(char wire, String description) {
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
    public static Optional<EQuoteType> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(OPG);
            case 'A' -> Optional.of(AOC);
            case 'I' -> Optional.of(IOC);
            case 'F' -> Optional.of(FOK);
            case 'S' -> Optional.of(ISO);
            case 'P' -> Optional.of(FUTURE_USE);
            default -> Optional.empty();
        };
    }
}
