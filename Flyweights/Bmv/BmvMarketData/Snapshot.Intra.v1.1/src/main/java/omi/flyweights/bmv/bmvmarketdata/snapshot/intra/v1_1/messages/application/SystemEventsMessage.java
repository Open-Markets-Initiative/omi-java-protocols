package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.CodeOfEvent;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Market;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.TextView;

/**
 * Represents the SystemEventsMessage message from the Snapshot protocol.
 *
 * <p>
 * The system events message is used to inform that an event has taken place, which needs to be disclosed to the public for its attention.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SystemEventsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "System Events Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 4;

    /**
     * Where {@link #codeOfEvent()} starts, from the message's start.
     */
    public static final int CODE_OF_EVENT_OFFSET = 5;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 6;

    /**
     * Where {@link #sendTime()} starts, from the message's start.
     */
    public static final int SEND_TIME_OFFSET = 7;

    /**
     * Where {@link #endTime()} starts, from the message's start.
     */
    public static final int END_TIME_OFFSET = 15;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 23;

    private final TextView groupView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SystemEventsMessage() {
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
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     *
     * @return the value, or null when the protocol declares none for {@link #originRaw()}
     */
    public Origin origin() {
        return Origin.get(originRaw());
    }

    /**
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     *
     * @return the value as it was sent
     */
    public char originRaw() {
        return (char) (buffer.getByte(offset + ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * See Catalogue of Codes of System Event on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #codeOfEventRaw()}
     */
    public CodeOfEvent codeOfEvent() {
        return CodeOfEvent.get(codeOfEventRaw());
    }

    /**
     * See Catalogue of Codes of System Event on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char codeOfEventRaw() {
        return (char) (buffer.getByte(offset + CODE_OF_EVENT_OFFSET) & 0xFF);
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
     * Send time of administrative recess. Used only in case of administrative recess notices.
     *
     * @return the value
     */
    public long sendTime() {
        return Codec.getLongBE(buffer, offset + SEND_TIME_OFFSET);
    }

    /**
     * End time of administrative recess. Used only in case of administrative recess notices and in the case of an automatic resource.
     *
     * @return the value
     */
    public long endTime() {
        return Codec.getLongBE(buffer, offset + END_TIME_OFFSET);
    }

    /**
     * Group identifier. If blank, it applies at system level.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group identifier. If blank, it applies at system level.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return Codec.getLongBE(buffer, offset + GROUP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        Origin origin = origin();
        if (origin == null) {
            builder.append(", origin=").append(originRaw());
        }
        else {
            builder.append(", origin=").append(origin.name());
        }
        CodeOfEvent codeOfEvent = codeOfEvent();
        if (codeOfEvent == null) {
            builder.append(", codeOfEvent=").append(codeOfEventRaw());
        }
        else {
            builder.append(", codeOfEvent=").append(codeOfEvent.name());
        }
        Market market = market();
        if (market == null) {
            builder.append(", market=").append(marketRaw());
        }
        else {
            builder.append(", market=").append(market.name());
        }
        builder.append(", sendTime=").append(sendTime());
        builder.append(", endTime=").append(endTime());
        builder.append(", group=").append(group());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
