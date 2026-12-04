package omi.gpw.bondspot.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * The ID of the originating Exchange/System of the message
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum SystemId {

    /**
     * All Non Utp Systems
     */
    ALL_NON_UTP_SYSTEMS(0x1L, "All Non Utp Systems"),

    /**
     * Utp Trading Unit 1
     */
    UTP_TRADING_UNIT_1(0xBL, "Utp Trading Unit 1"),

    /**
     * Utp Trading Unit 2
     */
    UTP_TRADING_UNIT_2(0xCL, "Utp Trading Unit 2");

    private final long wire;

    private final String description;

    SystemId(long wire, String description) {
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
    public static Optional<SystemId> fromWire(long wire) {
        if (wire == 1L) {
            return Optional.of(ALL_NON_UTP_SYSTEMS);
        }
        if (wire == 11L) {
            return Optional.of(UTP_TRADING_UNIT_1);
        }
        if (wire == 12L) {
            return Optional.of(UTP_TRADING_UNIT_2);
        }
        return Optional.empty();
    }
}
