package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application;

import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums.Unsolicited;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Codec;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Flyweight;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Message;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.TextView;

/**
 * Represents the TopOfBookMessage message from the Retransmission protocol.
 *
 * <p>
 * Appears in the TCP spin response payload during TOB replay. Provides best bid and offer aggregated top-of-book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TopOfBookMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Top Of Book Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 6;

    /**
     * Where {@link #askVolume()} starts, from the message's start.
     */
    public static final int ASK_VOLUME_OFFSET = 26;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 6;

    /**
     * Where {@link #bidVolume()} starts, from the message's start.
     */
    public static final int BID_VOLUME_OFFSET = 38;

    /**
     * Where {@link #unsolicited()} starts, from the message's start.
     */
    public static final int UNSOLICITED_OFFSET = 42;

    private final TextView symbolView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TopOfBookMessage() {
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
     * Milliseconds from midnight.
     *
     * @return the value
     */
    public long time() {
        return Codec.getIntBE(buffer, offset + TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ticker symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Best Ask Price. The long value represents the price scaled by 1,000,000 (6 decimal places).
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS
     */
    public long askPrice() {
        return Codec.getLongBE(buffer, offset + ASK_PRICE_OFFSET);
    }

    /**
     * Aggregate size at Ask Price.
     *
     * @return the value
     */
    public long askVolume() {
        return Codec.getIntBE(buffer, offset + ASK_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best Bid Price. The long value represents the price scaled by 1,000,000 (6 decimal places).
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public long bidPrice() {
        return Codec.getLongBE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * Aggregate size at Bid Price.
     *
     * @return the value
     */
    public long bidVolume() {
        return Codec.getIntBE(buffer, offset + BID_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * "Y" = Unsolicited, "N" = Not Unsolicited.
     *
     * @return the value, or null when the protocol declares none for {@link #unsolicitedRaw()}
     */
    public Unsolicited unsolicited() {
        return Unsolicited.get(unsolicitedRaw());
    }

    /**
     * "Y" = Unsolicited, "N" = Not Unsolicited.
     *
     * @return the value as it was sent
     */
    public char unsolicitedRaw() {
        return (char) (buffer.getByte(offset + UNSOLICITED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        builder.append(", symbol=").append(symbol());
        builder.append(", askPrice=").append(Long.toUnsignedString(askPrice()));
        builder.append(", askVolume=").append(askVolume());
        builder.append(", bidPrice=").append(Long.toUnsignedString(bidPrice()));
        builder.append(", bidVolume=").append(bidVolume());
        Unsolicited unsolicited = unsolicited();
        if (unsolicited == null) {
            builder.append(", unsolicited=").append(unsolicitedRaw());
        }
        else {
            builder.append(", unsolicited=").append(unsolicited.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
