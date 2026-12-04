package omi.flyweights.omi.sbe.example.sbe.v1.enums;

/**
 * templateId
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * CarMessage
     */
    CAR_MESSAGE(1),

    /**
     * CarWithKeyMessage
     */
    CAR_WITH_KEY_MESSAGE(21),

    /**
     * Car2Message
     */
    CAR_2_MESSAGE(2),

    /**
     * BoatMessage
     */
    BOAT_MESSAGE(3),

    /**
     * PlaneMessage
     */
    PLANE_MESSAGE(4),

    /**
     * BikeMessage
     */
    BIKE_MESSAGE(5),

    /**
     * UnicycleMessage
     */
    UNICYCLE_MESSAGE(6),

    /**
     * TricycleMessage
     */
    TRICYCLE_MESSAGE(7),

    /**
     * VehicleMessage
     */
    VEHICLE_MESSAGE(8),

    /**
     * Vehicle2Message
     */
    VEHICLE_2_MESSAGE(9),

    /**
     * SleighMessage
     */
    SLEIGH_MESSAGE(10),

    /**
     * Sleigh2Message
     */
    SLEIGH_2_MESSAGE(11),

    /**
     * ShipMessage
     */
    SHIP_MESSAGE(12),

    /**
     * Ship2Message
     */
    SHIP_2_MESSAGE(13),

    /**
     * SubmarineMessage
     */
    SUBMARINE_MESSAGE(14),

    /**
     * DroneMessage
     */
    DRONE_MESSAGE(15),

    /**
     * OpraNbboQuoteMessage
     */
    OPRA_NBBO_QUOTE_MESSAGE(16);

    private static final TemplateId[] VALUES = values();

    private final int wire;

    TemplateId(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TemplateId get(int wire) {
        for (TemplateId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
