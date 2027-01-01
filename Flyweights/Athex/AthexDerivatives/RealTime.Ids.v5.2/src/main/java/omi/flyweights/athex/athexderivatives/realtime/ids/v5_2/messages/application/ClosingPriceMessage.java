package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application;

import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Codec;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Flyweight;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Message;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.TextView;

/**
 * Represents the ClosingPriceMessage message from the RealTime protocol.
 *
 * <p>
 * Transmitted for every instrument whose closing price has been calculated by the trading platform, and again whenever the trading platform recalculates one
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClosingPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Closing Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #closing()} starts, from the message's start.
     */
    public static final int CLOSING_OFFSET = 15;

    /**
     * The decimal places of {@link #closing()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSING_DECIMALS = 4;

    /**
     * Where {@link #openInterest()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_OFFSET = 24;

    private final TextView symbolView = new TextView(15, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClosingPriceMessage() {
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
     * The Instrument's fifteen character symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The Instrument's closing price, as Oasis calculated it
     *
     * @return the raw integer, the value times ten to the power of CLOSING_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long closing() {
        return Codec.getTextDecimal(buffer, offset + CLOSING_OFFSET, 9, 4, false);
    }

    /**
     * Total number of outstanding contracts
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long openInterest() {
        return Codec.getDigits(buffer, offset + OPEN_INTEREST_OFFSET, 8);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", closing=");
        Codec.appendText(builder, buffer, offset + CLOSING_OFFSET, 9);
        builder.append(", openInterest=");
        Codec.appendText(builder, buffer, offset + OPEN_INTEREST_OFFSET, 8);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
