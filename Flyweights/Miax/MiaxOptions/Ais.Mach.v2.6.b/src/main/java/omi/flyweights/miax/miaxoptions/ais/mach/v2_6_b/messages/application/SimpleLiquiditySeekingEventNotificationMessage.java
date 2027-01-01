package omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.messages.application;

import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.enums.EventType;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.enums.ImbalanceSide;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.enums.Origin;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.types.Codec;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.types.Flyweight;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.types.Message;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.types.TextView;

/**
 * Represents the SimpleLiquiditySeekingEventNotificationMessage message from the Ais protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate information each time a Liquidity seeking event (defined in Event Type field below) starts at MIAX.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleLiquiditySeekingEventNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Liquidity Seeking Event Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 46;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 4;

    /**
     * Where {@link #eventType()} starts, from the message's start.
     */
    public static final int EVENT_TYPE_OFFSET = 8;

    /**
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 9;

    /**
     * Where {@link #priceShort()} starts, from the message's start.
     */
    public static final int PRICE_SHORT_OFFSET = 13;

    /**
     * The decimal places of {@link #priceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_SHORT_DECIMALS = 4;

    /**
     * Where {@link #imbalanceSide()} starts, from the message's start.
     */
    public static final int IMBALANCE_SIDE_OFFSET = 17;

    /**
     * Where {@link #quantity1()} starts, from the message's start.
     */
    public static final int QUANTITY_1_OFFSET = 18;

    /**
     * Where {@link #quantity2()} starts, from the message's start.
     */
    public static final int QUANTITY_2_OFFSET = 22;

    /**
     * Where {@link #quantity3()} starts, from the message's start.
     */
    public static final int QUANTITY_3_OFFSET = 26;

    /**
     * Where {@link #quantity4()} starts, from the message's start.
     */
    public static final int QUANTITY_4_OFFSET = 30;

    /**
     * Where {@link #attributableId()} starts, from the message's start.
     */
    public static final int ATTRIBUTABLE_ID_OFFSET = 34;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 38;

    private final TextView attributableIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleLiquiditySeekingEventNotificationMessage() {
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
     * MIAX Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Current price of the Event. When Event Type is 'P': Auction Start Price not disseminated (will always be 0). Please refer to Appendix C for details.
     *
     * @return the raw integer, the value times ten to the power of PRICE_SHORT_DECIMALS
     */
    public long priceShort() {
        return Codec.getIntLE(buffer, offset + PRICE_SHORT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This is the side of the excess liquidity that is waiting to get matched. Please refer to Appendix C for details.
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceSideRaw()}
     */
    public ImbalanceSide imbalanceSide() {
        return ImbalanceSide.get(imbalanceSideRaw());
    }

    /**
     * This is the side of the excess liquidity that is waiting to get matched. Please refer to Appendix C for details.
     *
     * @return the value as it was sent
     */
    public char imbalanceSideRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * When Event Type is 'O', 'L', 'R', or 'P': MatchQty - Number of contracts ready to be matched (both buyers and sellers already present). Other Event Types: 0 (zero). Please refer to Appendix C for details.
     *
     * @return the value
     */
    public long quantity1() {
        return Codec.getIntLE(buffer, offset + QUANTITY_1_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * When Event Type is 'O', 'L' or 'R': Routable Quantity. Number of contracts that may be routed. Other Event Types: 0 (zero). Please refer to Appendix C for details.
     *
     * @return the value
     */
    public long quantity2() {
        return Codec.getIntLE(buffer, offset + QUANTITY_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * When Event Type is 'O', 'L' or 'R': Imbalance Quantity. Number of contracts on the Imbalance Side that cannot be matched. Other Event Types: 0 (zero). Please refer to Appendix C for details.
     *
     * @return the value
     */
    public long quantity3() {
        return Codec.getIntLE(buffer, offset + QUANTITY_3_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * When Event Type is 'O', 'L' or 'R': Must Fill Quantity. Number of contracts, on the provided Side, that must be matched at the provided Price. These contracts are crossing the provided Price and MIAX is seeking liquidity for these contracts. Other Event Types: 0 (zero). Please refer to Appendix C for details.
     *
     * @return the value
     */
    public long quantity4() {
        return Codec.getIntLE(buffer, offset + QUANTITY_4_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", productId=").append(productId());
        EventType eventType = eventType();
        if (eventType == null) {
            builder.append(", eventType=").append(eventTypeRaw());
        }
        else {
            builder.append(", eventType=").append(eventType.name());
        }
        builder.append(", eventId=").append(eventId());
        builder.append(", priceShort=").append(priceShort());
        ImbalanceSide imbalanceSide = imbalanceSide();
        if (imbalanceSide == null) {
            builder.append(", imbalanceSide=").append(imbalanceSideRaw());
        }
        else {
            builder.append(", imbalanceSide=").append(imbalanceSide.name());
        }
        builder.append(", quantity1=").append(quantity1());
        builder.append(", quantity2=").append(quantity2());
        builder.append(", quantity3=").append(quantity3());
        builder.append(", quantity4=").append(quantity4());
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
