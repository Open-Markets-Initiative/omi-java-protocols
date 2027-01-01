package omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.messages.application;

import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.enums.EventType;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.enums.Origin;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.enums.Side;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.types.Codec;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.types.Flyweight;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.types.Message;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.types.TextView;

/**
 * Represents the ComplexLiquiditySeekingEventNotificationMessage message from the Ais protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate information each time a Liquidity seeking event (defined in Event Type field below) starts at MIAX
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexLiquiditySeekingEventNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Liquidity Seeking Event Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 4;

    /**
     * Where {@link #eventType()} starts, from the message's start.
     */
    public static final int EVENT_TYPE_OFFSET = 8;

    /**
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 9;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 13;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 14;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #matchedQuantity()} starts, from the message's start.
     */
    public static final int MATCHED_QUANTITY_OFFSET = 22;

    /**
     * Where {@link #imbalanceQuantitySigned()} starts, from the message's start.
     */
    public static final int IMBALANCE_QUANTITY_SIGNED_OFFSET = 26;

    /**
     * Where {@link #attributableId()} starts, from the message's start.
     */
    public static final int ATTRIBUTABLE_ID_OFFSET = 30;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 34;

    private final TextView attributableIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexLiquiditySeekingEventNotificationMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Time at which this product is added/updated on MIAX system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MIAX Strategy ID is assigned per trading day and is valid only for that day.
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntLE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of Event
     *
     * @return the value, or null when the protocol declares none for {@link #eventTypeRaw()}
     */
    public EventType eventType() {
        return EventType.get(eventTypeRaw());
    }

    /**
     * Type of Event
     *
     * @return the value as it was sent
     */
    public char eventTypeRaw() {
        return (char) (buffer.getByte(offset + EVENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * When Event Type is 'O': always 0. When Event Type is 'L', 'R', or 'P': Unique Event ID for the current event.
     *
     * @return the value
     */
    public long eventId() {
        return Codec.getIntLE(buffer, offset + EVENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side. When Event Type is 'P': Agency side of the cPRIME order being auctioned
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side. When Event Type is 'P': Agency side of the cPRIME order being auctioned
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * The net limit price for the strategy. When Event Type is 'P': Auction Start Price not disseminated (will always be 0). Please refer to Appendix C for details.
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     */
    public long priceLong() {
        return Codec.getLongLE(buffer, offset + PRICE_LONG_OFFSET);
    }

    /**
     * Number of strategies ready to be matched (both buyers and sellers already present).
     *
     * @return the value
     */
    public long matchedQuantity() {
        return Codec.getIntLE(buffer, offset + MATCHED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * When Event Type is 'C': Number of strategies on the Imbalance Side that cannot be matched. Other Even Types: 0 (zero)
     *
     * @return the value
     */
    public int imbalanceQuantitySigned() {
        return Codec.getIntLE(buffer, offset + IMBALANCE_QUANTITY_SIGNED_OFFSET);
    }

    /**
     * MIAX assigned Attributable ID (Executing Broker MPID) of an Order. Otherwise, it is space filled.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView attributableId() {
        return attributableIdView.wrap(buffer, offset + ATTRIBUTABLE_ID_OFFSET);
    }

    /**
     * MIAX assigned Attributable ID (Executing Broker MPID) of an Order. Otherwise, it is space filled.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long attributableIdRaw() {
        return (Codec.getIntBE(buffer, offset + ATTRIBUTABLE_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Origin of either the single liquidity which initiated the event or origins of multiple liquidities which initiated the event if they are all of identical origin.
     *
     * @return the value, or null when the protocol declares none for {@link #originRaw()}
     */
    public Origin origin() {
        return Origin.get(originRaw());
    }

    /**
     * Origin of either the single liquidity which initiated the event or origins of multiple liquidities which initiated the event if they are all of identical origin.
     *
     * @return the value as it was sent
     */
    public char originRaw() {
        return (char) (buffer.getByte(offset + ORIGIN_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", strategyId=").append(strategyId());
        EventType eventType = eventType();
        if (eventType == null) {
            builder.append(", eventType=").append(eventTypeRaw());
        }
        else {
            builder.append(", eventType=").append(eventType.name());
        }
        builder.append(", eventId=").append(eventId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", priceLong=").append(priceLong());
        builder.append(", matchedQuantity=").append(matchedQuantity());
        builder.append(", imbalanceQuantitySigned=").append(imbalanceQuantitySigned());
        builder.append(", attributableId=").append(attributableId());
        Origin origin = origin();
        if (origin == null) {
            builder.append(", origin=").append(originRaw());
        }
        else {
            builder.append(", origin=").append(origin.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
