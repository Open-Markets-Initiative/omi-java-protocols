package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.messages.application;

import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.enums.Liquidity;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.enums.TradeCorrectionReason;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.types.Codec;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.types.Message;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.types.TextView;

/**
 * Represents the TradeCorrectionMessage message from the Rash protocol.
 *
 * <p>
 * A Trade Correction Message informs you that there has been a change to an execution.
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
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #orderTokenClientOrderId()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 14;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #liquidity()} starts, from the message's start.
     */
    public static final int LIQUIDITY_OFFSET = 30;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 31;

    /**
     * Where {@link #tradeCorrectionReason()} starts, from the message's start.
     */
    public static final int TRADE_CORRECTION_REASON_OFFSET = 40;

    private final TextView orderTokenClientOrderIdView = new TextView(14, (byte) ' ', false, true);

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
     * Token must be day unique for each RASH port account.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderTokenClientOrderId() {
        return orderTokenClientOrderIdView.wrap(buffer, offset + ORDER_TOKEN_CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Specify zero to cancel the order; otherwise the new intended order size.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long shares() {
        return Codec.getDigits(buffer, offset + SHARES_OFFSET, 6);
    }

    /**
     * Price, 6 whole and 4 implied decimal digits.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long price() {
        return Codec.getTextDecimal(buffer, offset + PRICE_OFFSET, 10, 4, false);
    }

    /**
     * See Liquidity Flags.
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityRaw()}
     */
    public Liquidity liquidity() {
        return Liquidity.get(liquidityRaw());
    }

    /**
     * See Liquidity Flags.
     *
     * @return the value as it was sent
     */
    public char liquidityRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_OFFSET) & 0xFF);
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
     * Trade correction reason.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCorrectionReasonRaw()}
     */
    public TradeCorrectionReason tradeCorrectionReason() {
        return TradeCorrectionReason.get(tradeCorrectionReasonRaw());
    }

    /**
     * Trade correction reason.
     *
     * @return the value as it was sent
     */
    public char tradeCorrectionReasonRaw() {
        return (char) (buffer.getByte(offset + TRADE_CORRECTION_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderTokenClientOrderId=").append(orderTokenClientOrderId());
        builder.append(", shares=");
        Codec.appendText(builder, buffer, offset + SHARES_OFFSET, 6);
        builder.append(", price=");
        Codec.appendText(builder, buffer, offset + PRICE_OFFSET, 10);
        Liquidity liquidity = liquidity();
        if (liquidity == null) {
            builder.append(", liquidity=").append(liquidityRaw());
        }
        else {
            builder.append(", liquidity=").append(liquidity.name());
        }
        builder.append(", matchNumber=");
        Codec.appendText(builder, buffer, offset + MATCH_NUMBER_OFFSET, 9);
        TradeCorrectionReason tradeCorrectionReason = tradeCorrectionReason();
        if (tradeCorrectionReason == null) {
            builder.append(", tradeCorrectionReason=").append(tradeCorrectionReasonRaw());
        }
        else {
            builder.append(", tradeCorrectionReason=").append(tradeCorrectionReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
