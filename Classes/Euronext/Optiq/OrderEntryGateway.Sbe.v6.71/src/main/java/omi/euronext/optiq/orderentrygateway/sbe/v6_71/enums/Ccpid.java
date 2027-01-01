package omi.euronext.optiq.orderentrygateway.sbe.v6_71.enums;

import java.util.Optional;

/**
 * cCPID
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Ccpid {

    /**
     * LCH_SA
     */
    LCH_SA((short) 1, "LCH_SA"),

    /**
     * Bilateral_Settlement
     */
    BILATERAL_SETTLEMENT((short) 2, "Bilateral_Settlement"),

    /**
     * LCH_Limited
     */
    LCH_LIMITED((short) 3, "LCH_Limited"),

    /**
     * SIX_X_Clear
     */
    SIX_X_CLEAR((short) 5, "SIX_X_Clear"),

    /**
     * EuroCCP
     */
    EURO_CCP((short) 6, "EuroCCP"),

    /**
     * Bilateral_Gross_Settlement
     */
    BILATERAL_GROSS_SETTLEMENT((short) 7, "Bilateral_Gross_Settlement"),

    /**
     * Euronext_Clearing
     */
    EURONEXT_CLEARING((short) 9, "Euronext_Clearing"),

    /**
     * Euronext_Clearing_Athens
     */
    EURONEXT_CLEARING_ATHENS((short) 4, "Euronext_Clearing_Athens"),

    /**
     * cCPID
     */
    NO_VALUE((short) 255, "cCPID");

    private final short wire;

    private final String description;

    Ccpid(short wire, String description) {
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
    public static Optional<Ccpid> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(LCH_SA);
            case 2 -> Optional.of(BILATERAL_SETTLEMENT);
            case 3 -> Optional.of(LCH_LIMITED);
            case 5 -> Optional.of(SIX_X_CLEAR);
            case 6 -> Optional.of(EURO_CCP);
            case 7 -> Optional.of(BILATERAL_GROSS_SETTLEMENT);
            case 9 -> Optional.of(EURONEXT_CLEARING);
            case 4 -> Optional.of(EURONEXT_CLEARING_ATHENS);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
