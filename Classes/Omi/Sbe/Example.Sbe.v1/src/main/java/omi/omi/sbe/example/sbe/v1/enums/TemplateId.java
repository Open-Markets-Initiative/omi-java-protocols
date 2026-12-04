package omi.omi.sbe.example.sbe.v1.enums;

import java.util.Optional;

/**
 * templateId
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * CarMessage
     */
    CAR_MESSAGE(1, "CarMessage"),

    /**
     * CarWithKeyMessage
     */
    CAR_WITH_KEY_MESSAGE(21, "CarWithKeyMessage"),

    /**
     * Car2Message
     */
    CAR_2_MESSAGE(2, "Car2Message"),

    /**
     * BoatMessage
     */
    BOAT_MESSAGE(3, "BoatMessage"),

    /**
     * PlaneMessage
     */
    PLANE_MESSAGE(4, "PlaneMessage"),

    /**
     * BikeMessage
     */
    BIKE_MESSAGE(5, "BikeMessage"),

    /**
     * UnicycleMessage
     */
    UNICYCLE_MESSAGE(6, "UnicycleMessage"),

    /**
     * TricycleMessage
     */
    TRICYCLE_MESSAGE(7, "TricycleMessage"),

    /**
     * VehicleMessage
     */
    VEHICLE_MESSAGE(8, "VehicleMessage"),

    /**
     * Vehicle2Message
     */
    VEHICLE_2_MESSAGE(9, "Vehicle2Message"),

    /**
     * SleighMessage
     */
    SLEIGH_MESSAGE(10, "SleighMessage"),

    /**
     * Sleigh2Message
     */
    SLEIGH_2_MESSAGE(11, "Sleigh2Message"),

    /**
     * ShipMessage
     */
    SHIP_MESSAGE(12, "ShipMessage"),

    /**
     * Ship2Message
     */
    SHIP_2_MESSAGE(13, "Ship2Message"),

    /**
     * SubmarineMessage
     */
    SUBMARINE_MESSAGE(14, "SubmarineMessage"),

    /**
     * DroneMessage
     */
    DRONE_MESSAGE(15, "DroneMessage"),

    /**
     * OpraNbboQuoteMessage
     */
    OPRA_NBBO_QUOTE_MESSAGE(16, "OpraNbboQuoteMessage");

    private final int wire;

    private final String description;

    TemplateId(int wire, String description) {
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
    public static Optional<TemplateId> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(CAR_MESSAGE);
            case 21 -> Optional.of(CAR_WITH_KEY_MESSAGE);
            case 2 -> Optional.of(CAR_2_MESSAGE);
            case 3 -> Optional.of(BOAT_MESSAGE);
            case 4 -> Optional.of(PLANE_MESSAGE);
            case 5 -> Optional.of(BIKE_MESSAGE);
            case 6 -> Optional.of(UNICYCLE_MESSAGE);
            case 7 -> Optional.of(TRICYCLE_MESSAGE);
            case 8 -> Optional.of(VEHICLE_MESSAGE);
            case 9 -> Optional.of(VEHICLE_2_MESSAGE);
            case 10 -> Optional.of(SLEIGH_MESSAGE);
            case 11 -> Optional.of(SLEIGH_2_MESSAGE);
            case 12 -> Optional.of(SHIP_MESSAGE);
            case 13 -> Optional.of(SHIP_2_MESSAGE);
            case 14 -> Optional.of(SUBMARINE_MESSAGE);
            case 15 -> Optional.of(DRONE_MESSAGE);
            case 16 -> Optional.of(OPRA_NBBO_QUOTE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
