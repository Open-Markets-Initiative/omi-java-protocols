package omi.flyweights.bruceats.bruceequities.depthofbook.itch.v1_0.messages.application;

import omi.flyweights.bruceats.bruceequities.depthofbook.itch.v1_0.types.Codec;
import omi.flyweights.bruceats.bruceequities.depthofbook.itch.v1_0.types.Flyweight;
import omi.flyweights.bruceats.bruceequities.depthofbook.itch.v1_0.types.Message;

/**
 * Represents the TradeCorrectionMessage message from the DepthOfBook protocol.
 *
 * <p>
 * In the rare case that an adjustment to previously communicated trade / order execution, the Trade Correction Message will be used to communicate the required updates.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCorrectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Correction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #stockLocate()} starts, from the message's start.
     */
    public static final int STOCK_LOCATE_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 10;

    /**
     * Where {@link #newMatchNumber()} starts, from the message's start.
     */
    public static final int NEW_MATCH_NUMBER_OFFSET = 18;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 26;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCorrectionMessage() {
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
     * Always 0
     *
     * @return the value
     */
    public int stockLocate() {
        return Codec.getShortBE(buffer, offset + STOCK_LOCATE_OFFSET) & 0xFFFF;
    }

    /**
     * Time stamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * The Bruce generated day unique Match Number of this execution. The Match Number is also referenced in the Trade Break Message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchNumber() {
        return Codec.getLongBE(buffer, offset + MATCH_NUMBER_OFFSET);
    }

    /**
     * The Bruce match number assigned to the adjusted execution
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long newMatchNumber() {
        return Codec.getLongBE(buffer, offset + NEW_MATCH_NUMBER_OFFSET);
    }

    /**
     * The total number of shares associated with the order being added to the book.
     *
     * @return the value
     */
    public long shares() {
        return Codec.getIntBE(buffer, offset + SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The display price of the new order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockLocate=").append(stockLocate());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", matchNumber=").append(Long.toUnsignedString(matchNumber()));
        builder.append(", newMatchNumber=").append(Long.toUnsignedString(newMatchNumber()));
        builder.append(", shares=").append(shares());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
