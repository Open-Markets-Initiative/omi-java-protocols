package omi.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums;

import java.util.Optional;

/**
 * Market Identification Code (MIC) of the venue where the transaction was executed
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum VenueOfExecution {

    /**
     * Xlon On Exchange Lse Rm
     */
    XLON_ON_EXCHANGE_LSE_RM((short) 21, "Xlon On Exchange Lse Rm"),

    /**
     * Xlom On Exchange Non Aim Mft
     */
    XLOM_ON_EXCHANGE_NON_AIM_MFT((short) 22, "Xlom On Exchange Non Aim Mft"),

    /**
     * Aimx On Exchange Aim Mft
     */
    AIMX_ON_EXCHANGE_AIM_MFT((short) 23, "Aimx On Exchange Aim Mft"),

    /**
     * Xpvt On Exchange Private Security Market
     */
    XPVT_ON_EXCHANGE_PRIVATE_SECURITY_MARKET((short) 24, "Xpvt On Exchange Private Security Market"),

    /**
     * Xlox On Exchange Mid Priced Executions
     */
    XLOX_ON_EXCHANGE_MID_PRICED_EXECUTIONS((short) 25, "Xlox On Exchange Mid Priced Executions"),

    /**
     * Xloe London Stock Exchange 24
     */
    XLOE_LONDON_STOCK_EXCHANGE_24((short) 26, "Xloe London Stock Exchange 24");

    private final short wire;

    private final String description;

    VenueOfExecution(short wire, String description) {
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
    public static Optional<VenueOfExecution> fromWire(short wire) {
        return switch (wire) {
            case 21 -> Optional.of(XLON_ON_EXCHANGE_LSE_RM);
            case 22 -> Optional.of(XLOM_ON_EXCHANGE_NON_AIM_MFT);
            case 23 -> Optional.of(AIMX_ON_EXCHANGE_AIM_MFT);
            case 24 -> Optional.of(XPVT_ON_EXCHANGE_PRIVATE_SECURITY_MARKET);
            case 25 -> Optional.of(XLOX_ON_EXCHANGE_MID_PRICED_EXECUTIONS);
            case 26 -> Optional.of(XLOE_LONDON_STOCK_EXCHANGE_24);
            default -> Optional.empty();
        };
    }
}
