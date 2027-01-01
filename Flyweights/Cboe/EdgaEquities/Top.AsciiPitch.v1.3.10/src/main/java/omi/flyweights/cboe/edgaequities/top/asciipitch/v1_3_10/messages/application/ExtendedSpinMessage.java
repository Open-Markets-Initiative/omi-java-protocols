package omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.messages.application;

import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.enums.HaltStatus;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.enums.LastTradeDayIndicator;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.enums.RegShoAction;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.Codec;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.Flyweight;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.Message;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.TextView;

/**
 * Represents the ExtendedSpinMessage message from the Top protocol.
 *
 * <p>
 * Extended Spin Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExtendedSpinMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Extended Spin Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 97;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbolExtended()} starts, from the message's start.
     */
    public static final int SYMBOL_EXTENDED_OFFSET = 8;

    /**
     * Where {@link #bidPriceExtended()} starts, from the message's start.
     */
    public static final int BID_PRICE_EXTENDED_OFFSET = 16;

    /**
     * The decimal places of {@link #bidPriceExtended()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_EXTENDED_DECIMALS = 2;

    /**
     * Where {@link #bidQuantityLong()} starts, from the message's start.
     */
    public static final int BID_QUANTITY_LONG_OFFSET = 30;

    /**
     * Where {@link #askPriceExtended()} starts, from the message's start.
     */
    public static final int ASK_PRICE_EXTENDED_OFFSET = 36;

    /**
     * The decimal places of {@link #askPriceExtended()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_EXTENDED_DECIMALS = 2;

    /**
     * Where {@link #askQuantityLong()} starts, from the message's start.
     */
    public static final int ASK_QUANTITY_LONG_OFFSET = 50;

    /**
     * Where {@link #lastTradeTime()} starts, from the message's start.
     */
    public static final int LAST_TRADE_TIME_OFFSET = 56;

    /**
     * Where {@link #lastTradePriceLong()} starts, from the message's start.
     */
    public static final int LAST_TRADE_PRICE_LONG_OFFSET = 64;

    /**
     * The decimal places of {@link #lastTradePriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_TRADE_PRICE_LONG_DECIMALS = 2;

    /**
     * Where {@link #lastTradeSize()} starts, from the message's start.
     */
    public static final int LAST_TRADE_SIZE_OFFSET = 78;

    /**
     * Where {@link #cumulativeVolumeLong()} starts, from the message's start.
     */
    public static final int CUMULATIVE_VOLUME_LONG_OFFSET = 84;

    /**
     * Where {@link #haltStatus()} starts, from the message's start.
     */
    public static final int HALT_STATUS_OFFSET = 93;

    /**
     * Where {@link #regShoAction()} starts, from the message's start.
     */
    public static final int REG_SHO_ACTION_OFFSET = 94;

    /**
     * Where {@link #lastTradeDayIndicator()} starts, from the message's start.
     */
    public static final int LAST_TRADE_DAY_INDICATOR_OFFSET = 95;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 96;

    private final TextView symbolExtendedView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExtendedSpinMessage() {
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
     * Time of top of book update; milliseconds since midnight, Eastern time
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long timestamp() {
        return Codec.getDigits(buffer, offset + TIMESTAMP_OFFSET, 8);
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolExtended() {
        return symbolExtendedView.wrap(buffer, offset + SYMBOL_EXTENDED_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolExtendedRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_EXTENDED_OFFSET);
    }

    /**
     * Bid price; 0 if no bids
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_EXTENDED_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long bidPriceExtended() {
        return Codec.getTextDecimal(buffer, offset + BID_PRICE_EXTENDED_OFFSET, 14, 2, false);
    }

    /**
     * Bid quantity; 0 if no bids
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidQuantityLong() {
        return Codec.getDigits(buffer, offset + BID_QUANTITY_LONG_OFFSET, 6);
    }

    /**
     * Ask price; 0 if no offers
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_EXTENDED_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long askPriceExtended() {
        return Codec.getTextDecimal(buffer, offset + ASK_PRICE_EXTENDED_OFFSET, 14, 2, false);
    }

    /**
     * Ask quantity; 0 if no offers
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askQuantityLong() {
        return Codec.getDigits(buffer, offset + ASK_QUANTITY_LONG_OFFSET, 6);
    }

    /**
     * Time of last trade; milliseconds since midnight, Eastern time
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lastTradeTime() {
        return Codec.getDigits(buffer, offset + LAST_TRADE_TIME_OFFSET, 8);
    }

    /**
     * Last trade price; 0 if no trades
     *
     * @return the raw integer, the value times ten to the power of LAST_TRADE_PRICE_LONG_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long lastTradePriceLong() {
        return Codec.getTextDecimal(buffer, offset + LAST_TRADE_PRICE_LONG_OFFSET, 14, 2, false);
    }

    /**
     * Last trade size; 0 if no trades
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lastTradeSize() {
        return Codec.getDigits(buffer, offset + LAST_TRADE_SIZE_OFFSET, 6);
    }

    /**
     * Cumulative volume executed today; 0 if no trades
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long cumulativeVolumeLong() {
        return Codec.getDigits(buffer, offset + CUMULATIVE_VOLUME_LONG_OFFSET, 9);
    }

    /**
     * Halt Status
     *
     * @return the value, or null when the protocol declares none for {@link #haltStatusRaw()}
     */
    public HaltStatus haltStatus() {
        return HaltStatus.get(haltStatusRaw());
    }

    /**
     * Halt Status
     *
     * @return the value as it was sent
     */
    public char haltStatusRaw() {
        return (char) (buffer.getByte(offset + HALT_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Reg SHO Action
     *
     * @return the value, or null when the protocol declares none for {@link #regShoActionRaw()}
     */
    public RegShoAction regShoAction() {
        return RegShoAction.get(regShoActionRaw());
    }

    /**
     * Reg SHO Action
     *
     * @return the value as it was sent
     */
    public char regShoActionRaw() {
        return (char) (buffer.getByte(offset + REG_SHO_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Effective 11/02/26. Always 0 for BYX/EDGA.
     *
     * @return the value, or null when the protocol declares none for {@link #lastTradeDayIndicatorRaw()}
     */
    public LastTradeDayIndicator lastTradeDayIndicator() {
        return LastTradeDayIndicator.get(lastTradeDayIndicatorRaw());
    }

    /**
     * Effective 11/02/26. Always 0 for BYX/EDGA.
     *
     * @return the value as it was sent
     */
    public char lastTradeDayIndicatorRaw() {
        return (char) (buffer.getByte(offset + LAST_TRADE_DAY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Reserved
     *
     * @return the character
     */
    public char reserved() {
        return (char) (buffer.getByte(offset + RESERVED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=");
        Codec.appendText(builder, buffer, offset + TIMESTAMP_OFFSET, 8);
        builder.append(", symbolExtended=").append(symbolExtended());
        builder.append(", bidPriceExtended=");
        Codec.appendText(builder, buffer, offset + BID_PRICE_EXTENDED_OFFSET, 14);
        builder.append(", bidQuantityLong=");
        Codec.appendText(builder, buffer, offset + BID_QUANTITY_LONG_OFFSET, 6);
        builder.append(", askPriceExtended=");
        Codec.appendText(builder, buffer, offset + ASK_PRICE_EXTENDED_OFFSET, 14);
        builder.append(", askQuantityLong=");
        Codec.appendText(builder, buffer, offset + ASK_QUANTITY_LONG_OFFSET, 6);
        builder.append(", lastTradeTime=");
        Codec.appendText(builder, buffer, offset + LAST_TRADE_TIME_OFFSET, 8);
        builder.append(", lastTradePriceLong=");
        Codec.appendText(builder, buffer, offset + LAST_TRADE_PRICE_LONG_OFFSET, 14);
        builder.append(", lastTradeSize=");
        Codec.appendText(builder, buffer, offset + LAST_TRADE_SIZE_OFFSET, 6);
        builder.append(", cumulativeVolumeLong=");
        Codec.appendText(builder, buffer, offset + CUMULATIVE_VOLUME_LONG_OFFSET, 9);
        HaltStatus haltStatus = haltStatus();
        if (haltStatus == null) {
            builder.append(", haltStatus=").append(haltStatusRaw());
        }
        else {
            builder.append(", haltStatus=").append(haltStatus.name());
        }
        RegShoAction regShoAction = regShoAction();
        if (regShoAction == null) {
            builder.append(", regShoAction=").append(regShoActionRaw());
        }
        else {
            builder.append(", regShoAction=").append(regShoAction.name());
        }
        LastTradeDayIndicator lastTradeDayIndicator = lastTradeDayIndicator();
        if (lastTradeDayIndicator == null) {
            builder.append(", lastTradeDayIndicator=").append(lastTradeDayIndicatorRaw());
        }
        else {
            builder.append(", lastTradeDayIndicator=").append(lastTradeDayIndicator.name());
        }
        builder.append(", reserved=").append(reserved());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
