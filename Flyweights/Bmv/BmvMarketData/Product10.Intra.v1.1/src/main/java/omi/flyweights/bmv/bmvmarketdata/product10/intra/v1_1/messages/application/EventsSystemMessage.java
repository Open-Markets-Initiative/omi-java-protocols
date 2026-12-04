package omi.flyweights.bmv.bmvmarketdata.product10.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product10.intra.v1_1.enums.EventCode;
import omi.flyweights.bmv.bmvmarketdata.product10.intra.v1_1.enums.Market;
import omi.flyweights.bmv.bmvmarketdata.product10.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product10.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product10.intra.v1_1.types.Message;

/**
 * Represents the EventsSystemMessage message from the Product10 protocol.
 *
 * <p>
 * The system of events message is used to inform that an event has occurred, which needs to be of public domain.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EventsSystemMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Events System Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #eventCode()} starts, from the message's start.
     */
    public static final int EVENT_CODE_OFFSET = 4;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 5;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 6;

    /**
     * Where {@link #endingTime()} starts, from the message's start.
     */
    public static final int ENDING_TIME_OFFSET = 14;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EventsSystemMessage() {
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
     * Always zero
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * See the table of System Event Codes Catalog on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #eventCodeRaw()}
     */
    public EventCode eventCode() {
        return EventCode.get(eventCodeRaw());
    }

    /**
     * See the table of System Event Codes Catalog on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char eventCodeRaw() {
        return (char) (buffer.getByte(offset + EVENT_CODE_OFFSET) & 0xFF);
    }

    /**
     * See the table of Markets Catalog (only used when there is an official recess) on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #marketRaw()}
     */
    public Market market() {
        return Market.get(marketRaw());
    }

    /**
     * See the table of Markets Catalog (only used when there is an official recess) on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char marketRaw() {
        return (char) (buffer.getByte(offset + MARKET_OFFSET) & 0xFF);
    }

    /**
     * Recess’s official sending time. Only used when official recess has occurred.
     *
     * @return the value
     */
    public long sendingTime() {
        return Codec.getLongBE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Recess official ending time. Only used when an official recess or automatic recess occurred.
     *
     * @return the value
     */
    public long endingTime() {
        return Codec.getLongBE(buffer, offset + ENDING_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        EventCode eventCode = eventCode();
        if (eventCode == null) {
            builder.append(", eventCode=").append(eventCodeRaw());
        }
        else {
            builder.append(", eventCode=").append(eventCode.name());
        }
        Market market = market();
        if (market == null) {
            builder.append(", market=").append(marketRaw());
        }
        else {
            builder.append(", market=").append(market.name());
        }
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", endingTime=").append(endingTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
