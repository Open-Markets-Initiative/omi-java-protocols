package omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.messages.application;

import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.enums.OptionKind;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.enums.SendType;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.enums.TradeSide;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.types.Message;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.types.TextView;

/**
 * Represents the CancelTradeMessage message from the Cti protocol.
 *
 * <p>
 * By default CTI sends trade cancels using this message; alternatively a firm and connection block can be configured to send extended cancels with all the trade information using the Trade message with Transaction Type Z. 66 bytes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancel Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 65;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 0;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 4;

    /**
     * Where {@link #version()} starts, from the message's start.
     */
    public static final int VERSION_OFFSET = 8;

    /**
     * Where {@link #sendType()} starts, from the message's start.
     */
    public static final int SEND_TYPE_OFFSET = 9;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 10;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 14;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 27;

    /**
     * Where {@link #expiration()} starts, from the message's start.
     */
    public static final int EXPIRATION_OFFSET = 35;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 37;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #optionKind()} starts, from the message's start.
     */
    public static final int OPTION_KIND_OFFSET = 41;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 42;

    /**
     * Where {@link #correctionNumber()} starts, from the message's start.
     */
    public static final int CORRECTION_NUMBER_OFFSET = 46;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 48;

    /**
     * Where {@link #tradeSide()} starts, from the message's start.
     */
    public static final int TRADE_SIDE_OFFSET = 52;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 53;

    private final TextView underlyingSymbolView = new TextView(13, (byte) ' ', false, true);

    private final TextView securitySymbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelTradeMessage() {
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
     * Seconds portion of timestamp: whole seconds after midnight US Eastern Time (0 to 86400)
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds portion of timestamp (0 to 999999999)
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * CTI version, decoded as Mn (major, minor): currently set to 30
     *
     * @return the value
     */
    public short version() {
        return (short) (buffer.getByte(offset + VERSION_OFFSET) & 0xFF);
    }

    /**
     * S = Send (original transmission), P = Possible duplicate (unsolicited retransmission)
     *
     * @return the value, or null when the protocol declares none for {@link #sendTypeRaw()}
     */
    public SendType sendType() {
        return SendType.get(sendTypeRaw());
    }

    /**
     * S = Send (original transmission), P = Possible duplicate (unsolicited retransmission)
     *
     * @return the value as it was sent
     */
    public char sendTypeRaw() {
        return (char) (buffer.getByte(offset + SEND_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Option id assigned by exchange daily
     *
     * @return the value
     */
    public long optionId() {
        return Codec.getIntBE(buffer, offset + OPTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Underlying stock symbol (left justified, space filled). The document types this field Integer.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Option root symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Option root symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySymbolRaw() {
        return Codec.getLongBE(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Expiration date of the option packed into 2 bytes: Bits 0-6 = Year (0-99), Bits 7-10 = Month (1-12), Bits 11-15 = Day (1-31); bit 15 is the least significant bit
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short expiration() {
        return Codec.getShortBE(buffer, offset + EXPIRATION_OFFSET);
    }

    /**
     * Day (1-31): document bits 11-15
     *
     * @return bits 0 through 4 of {@link #expiration()}
     */
    public int expirationExpirationDay() {
        return (int) (expiration() & 0x1FL);
    }

    /**
     * Month (1-12): document bits 7-10
     *
     * @return bits 5 through 8 of {@link #expiration()}
     */
    public int expirationExpirationMonth() {
        return (int) ((expiration() >>> 5) & 0xFL);
    }

    /**
     * Year (0-99): document bits 0-6
     *
     * @return bits 9 through 15 of {@link #expiration()}
     */
    public int expirationExpirationYear() {
        return (int) ((expiration() >>> 9) & 0x7FL);
    }

    /**
     * Strike price of the option: fixed point with 4 decimal digits
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * C = Call, P = Put
     *
     * @return the value, or null when the protocol declares none for {@link #optionKindRaw()}
     */
    public OptionKind optionKind() {
        return OptionKind.get(optionKindRaw());
    }

    /**
     * C = Call, P = Put
     *
     * @return the value as it was sent
     */
    public char optionKindRaw() {
        return (char) (buffer.getByte(offset + OPTION_KIND_OFFSET) & 0xFF);
    }

    /**
     * Clearing trade Id. Coupled with correction number and trade side uniquely identifies a clearing trade for a given day.
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntBE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade correction number. 0 for new trades. Used to identify version of the trade being corrected.
     *
     * @return the value
     */
    public int correctionNumber() {
        return Codec.getShortBE(buffer, offset + CORRECTION_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Trade Group Id. Ties together all clearing trades of a given atomic transaction in the matching engine. 0 if cross id is not available.
     *
     * @return the value
     */
    public long crossId() {
        return Codec.getIntBE(buffer, offset + CROSS_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * B = Buy, S = Sell
     *
     * @return the value, or null when the protocol declares none for {@link #tradeSideRaw()}
     */
    public TradeSide tradeSide() {
        return TradeSide.get(tradeSideRaw());
    }

    /**
     * B = Buy, S = Sell
     *
     * @return the value as it was sent
     */
    public char tradeSideRaw() {
        return (char) (buffer.getByte(offset + TRADE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Execution Id of the trade
     *
     * @return the value
     */
    public long matchId() {
        return Codec.getIntBE(buffer, offset + MATCH_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", version=").append(version());
        SendType sendType = sendType();
        if (sendType == null) {
            builder.append(", sendType=").append(sendTypeRaw());
        }
        else {
            builder.append(", sendType=").append(sendType.name());
        }
        builder.append(", optionId=").append(optionId());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", securitySymbol=").append(securitySymbol());
        builder.append(", expiration=").append(expiration());
        builder.append(", strikePrice=").append(strikePrice());
        OptionKind optionKind = optionKind();
        if (optionKind == null) {
            builder.append(", optionKind=").append(optionKindRaw());
        }
        else {
            builder.append(", optionKind=").append(optionKind.name());
        }
        builder.append(", tradeId=").append(tradeId());
        builder.append(", correctionNumber=").append(correctionNumber());
        builder.append(", crossId=").append(crossId());
        TradeSide tradeSide = tradeSide();
        if (tradeSide == null) {
            builder.append(", tradeSide=").append(tradeSideRaw());
        }
        else {
            builder.append(", tradeSide=").append(tradeSide.name());
        }
        builder.append(", matchId=").append(matchId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
