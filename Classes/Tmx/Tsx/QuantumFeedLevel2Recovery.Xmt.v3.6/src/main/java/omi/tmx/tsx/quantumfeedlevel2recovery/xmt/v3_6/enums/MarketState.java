package omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums;

import java.util.Optional;

/**
 * Indicates The Current Market State
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketState {

    /**
     * Pre Open
     */
    PRE_OPEN('P', "Pre Open"),

    /**
     * Opening
     */
    OPENING('O', "Opening"),

    /**
     * Open
     */
    OPEN('S', "Open"),

    /**
     * Moc Imbalance
     */
    MOC_IMBALANCE('M', "Moc Imbalance"),

    /**
     * Moc Freeze
     */
    MOC_FREEZE('T', "Moc Freeze"),

    /**
     * Ccp Determination
     */
    CCP_DETERMINATION('A', "Ccp Determination"),

    /**
     * Price Movement Extension
     */
    PRICE_MOVEMENT_EXTENSION('E', "Price Movement Extension"),

    /**
     * Closing
     */
    CLOSING('L', "Closing"),

    /**
     * Extended Hours Cxls
     */
    EXTENDED_HOURS_CXLS('N', "Extended Hours Cxls"),

    /**
     * Extended Hours Open
     */
    EXTENDED_HOURS_OPEN('R', "Extended Hours Open"),

    /**
     * Extended Hours Close
     */
    EXTENDED_HOURS_CLOSE('F', "Extended Hours Close"),

    /**
     * Closed
     */
    CLOSED('C', "Closed"),

    /**
     * Nav Ex Closed
     */
    NAV_EX_CLOSED('J', "Nav Ex Closed"),

    /**
     * Nav Ex Order Entry
     */
    NAV_EX_ORDER_ENTRY('G', "Nav Ex Order Entry"),

    /**
     * Nav Ex Order Entry Close
     */
    NAV_EX_ORDER_ENTRY_CLOSE('H', "Nav Ex Order Entry Close"),

    /**
     * Nav Ex Am Execution
     */
    NAV_EX_AM_EXECUTION('K', "Nav Ex Am Execution"),

    /**
     * Nav Ex Pm Execution
     */
    NAV_EX_PM_EXECUTION('X', "Nav Ex Pm Execution"),

    /**
     * Nav Ex Close
     */
    NAV_EX_CLOSE('Y', "Nav Ex Close");

    private final char wire;

    private final String description;

    MarketState(char wire, String description) {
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
    public static Optional<MarketState> fromWire(char wire) {
        return switch (wire) {
            case 'P' -> Optional.of(PRE_OPEN);
            case 'O' -> Optional.of(OPENING);
            case 'S' -> Optional.of(OPEN);
            case 'M' -> Optional.of(MOC_IMBALANCE);
            case 'T' -> Optional.of(MOC_FREEZE);
            case 'A' -> Optional.of(CCP_DETERMINATION);
            case 'E' -> Optional.of(PRICE_MOVEMENT_EXTENSION);
            case 'L' -> Optional.of(CLOSING);
            case 'N' -> Optional.of(EXTENDED_HOURS_CXLS);
            case 'R' -> Optional.of(EXTENDED_HOURS_OPEN);
            case 'F' -> Optional.of(EXTENDED_HOURS_CLOSE);
            case 'C' -> Optional.of(CLOSED);
            case 'J' -> Optional.of(NAV_EX_CLOSED);
            case 'G' -> Optional.of(NAV_EX_ORDER_ENTRY);
            case 'H' -> Optional.of(NAV_EX_ORDER_ENTRY_CLOSE);
            case 'K' -> Optional.of(NAV_EX_AM_EXECUTION);
            case 'X' -> Optional.of(NAV_EX_PM_EXECUTION);
            case 'Y' -> Optional.of(NAV_EX_CLOSE);
            default -> Optional.empty();
        };
    }
}
