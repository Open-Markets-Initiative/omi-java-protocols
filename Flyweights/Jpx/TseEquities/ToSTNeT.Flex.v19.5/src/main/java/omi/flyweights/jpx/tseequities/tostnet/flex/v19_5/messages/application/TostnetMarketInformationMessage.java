package omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.enums.MarketIdentificationFlag;
import omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.types.TextView;

/**
 * Represents the TostnetMarketInformationMessage message from the ToSTNeT protocol.
 *
 * <p>
 * In this tag, state information on the ToSTNeT will be set. This data appears as part of realtime data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TostnetMarketInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "ToSTNeT Market Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 0;

    /**
     * Where {@link #marketIdentificationFlag()} starts, from the message's start.
     */
    public static final int MARKET_IDENTIFICATION_FLAG_OFFSET = 2;

    /**
     * Where {@link #marketStateFlag()} starts, from the message's start.
     */
    public static final int MARKET_STATE_FLAG_OFFSET = 3;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 5;

    private final TextView reservedView = new TextView(2, (byte) ' ', true, true);

    private final TextView marketStateFlagView = new TextView(2, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TostnetMarketInformationMessage() {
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
     * This item is reserved.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved() {
        return reservedView.wrap(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reservedRaw() {
        return (Codec.getShortBE(buffer, offset + RESERVED_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the flag for identifying ToSTNeT market.
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdentificationFlagRaw()}
     */
    public MarketIdentificationFlag marketIdentificationFlag() {
        return MarketIdentificationFlag.get(marketIdentificationFlagRaw());
    }

    /**
     * Indicates the flag for identifying ToSTNeT market.
     *
     * @return the value as it was sent
     */
    public char marketIdentificationFlagRaw() {
        return (char) (buffer.getByte(offset + MARKET_IDENTIFICATION_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the state of trading halt for the issue on the ToSTNeT.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketStateFlag() {
        return marketStateFlagView.wrap(buffer, offset + MARKET_STATE_FLAG_OFFSET);
    }

    /**
     * Indicates the state of trading halt for the issue on the ToSTNeT.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketStateFlagRaw() {
        return (Codec.getShortBE(buffer, offset + MARKET_STATE_FLAG_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates time.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long time() {
        return Codec.getClock(buffer, offset + TIME_OFFSET, 6, "hhii");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved=").append(reserved());
        MarketIdentificationFlag marketIdentificationFlag = marketIdentificationFlag();
        if (marketIdentificationFlag == null) {
            builder.append(", marketIdentificationFlag=").append(marketIdentificationFlagRaw());
        }
        else {
            builder.append(", marketIdentificationFlag=").append(marketIdentificationFlag.name());
        }
        builder.append(", marketStateFlag=").append(marketStateFlag());
        builder.append(", time=");
        Codec.appendText(builder, buffer, offset + TIME_OFFSET, 6);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
