package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.Cancellation;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.TextView;

/**
 * Represents the KtbConfirmedInfoForWitMessage message from the BondA protocol.
 *
 * <p>
 * KTB Confirmed info for WIT (When-Issued Trading).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class KtbConfirmedInfoForWitMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Ktb Confirmed Info For Wit Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 67;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 0;

    /**
     * Where {@link #tradingDate()} starts, from the message's start.
     */
    public static final int TRADING_DATE_OFFSET = 12;

    /**
     * Where {@link #bidClosingDate()} starts, from the message's start.
     */
    public static final int BID_CLOSING_DATE_OFFSET = 20;

    /**
     * Where {@link #accumulatedTradingVolumeLong()} starts, from the message's start.
     */
    public static final int ACCUMULATED_TRADING_VOLUME_LONG_OFFSET = 28;

    /**
     * Where {@link #accumulatedTradingValueLong()} starts, from the message's start.
     */
    public static final int ACCUMULATED_TRADING_VALUE_LONG_OFFSET = 43;

    /**
     * The decimal places of {@link #accumulatedTradingValueLong()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ACCUMULATED_TRADING_VALUE_LONG_DECIMALS = 3;

    /**
     * Where {@link #cancellation()} starts, from the message's start.
     */
    public static final int CANCELLATION_OFFSET = 65;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 66;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public KtbConfirmedInfoForWitMessage() {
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
     * ISIN Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * Trading date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long tradingDate() {
        return Codec.getClock(buffer, offset + TRADING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Bid Closing Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long bidClosingDate() {
        return Codec.getClock(buffer, offset + BID_CLOSING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Accumulated Trading Volume
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long accumulatedTradingVolumeLong() {
        return Codec.getDigits(buffer, offset + ACCUMULATED_TRADING_VOLUME_LONG_OFFSET, 15);
    }

    /**
     * Accumulated trading value Trading value=trading amount*trading price
     *
     * @return the raw integer, the value times ten to the power of ACCUMULATED_TRADING_VALUE_LONG_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long accumulatedTradingValueLong() {
        return Codec.getTextDecimal(buffer, offset + ACCUMULATED_TRADING_VALUE_LONG_OFFSET, 22, 3, true);
    }

    /**
     * Y/N to Cancellation.
     *
     * @return the value, or null when the protocol declares none for {@link #cancellationRaw()}
     */
    public Cancellation cancellation() {
        return Cancellation.get(cancellationRaw());
    }

    /**
     * Y/N to Cancellation.
     *
     * @return the value as it was sent
     */
    public char cancellationRaw() {
        return (char) (buffer.getByte(offset + CANCELLATION_OFFSET) & 0xFF);
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("isinCode=").append(isinCode());
        builder.append(", tradingDate=");
        Codec.appendText(builder, buffer, offset + TRADING_DATE_OFFSET, 8);
        builder.append(", bidClosingDate=");
        Codec.appendText(builder, buffer, offset + BID_CLOSING_DATE_OFFSET, 8);
        builder.append(", accumulatedTradingVolumeLong=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_TRADING_VOLUME_LONG_OFFSET, 15);
        builder.append(", accumulatedTradingValueLong=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_TRADING_VALUE_LONG_OFFSET, 22);
        Cancellation cancellation = cancellation();
        if (cancellation == null) {
            builder.append(", cancellation=").append(cancellationRaw());
        }
        else {
            builder.append(", cancellation=").append(cancellation.name());
        }
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
