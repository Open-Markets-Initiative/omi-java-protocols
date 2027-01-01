package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.messages.application;

import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.enums.BrokenTradeReason;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.types.Codec;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.types.Message;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.types.TextView;

/**
 * Represents the BrokenTradeMessage message from the Rash protocol.
 *
 * <p>
 * A Broken Trade Message informs you that an execution has been broken. The trade is no longer good and will not clear.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BrokenTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Broken Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 0;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 14;

    /**
     * Where {@link #brokenTradeReason()} starts, from the message's start.
     */
    public static final int BROKEN_TRADE_REASON_OFFSET = 23;

    private final TextView orderTokenView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BrokenTradeMessage() {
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
     * The order Token field as entered.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderToken() {
        return orderTokenView.wrap(buffer, offset + ORDER_TOKEN_OFFSET);
    }

    /**
     * Assigned to each match executed. Each match consists of one buy and one sell; the matching buy and sell executions share the same match number.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long matchNumber() {
        return Codec.getDigits(buffer, offset + MATCH_NUMBER_OFFSET, 9);
    }

    /**
     * The reason the trade was broken. See Broken Trade Reasons.
     *
     * @return the value, or null when the protocol declares none for {@link #brokenTradeReasonRaw()}
     */
    public BrokenTradeReason brokenTradeReason() {
        return BrokenTradeReason.get(brokenTradeReasonRaw());
    }

    /**
     * The reason the trade was broken. See Broken Trade Reasons.
     *
     * @return the value as it was sent
     */
    public char brokenTradeReasonRaw() {
        return (char) (buffer.getByte(offset + BROKEN_TRADE_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderToken=").append(orderToken());
        builder.append(", matchNumber=");
        Codec.appendText(builder, buffer, offset + MATCH_NUMBER_OFFSET, 9);
        BrokenTradeReason brokenTradeReason = brokenTradeReason();
        if (brokenTradeReason == null) {
            builder.append(", brokenTradeReason=").append(brokenTradeReasonRaw());
        }
        else {
            builder.append(", brokenTradeReason=").append(brokenTradeReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
