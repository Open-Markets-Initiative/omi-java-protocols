package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application;

import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.BoardId;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.OrderLifetime;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.OrderType;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.OriginalPriceType;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.Side;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.SpecialConditions;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Codec;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Flyweight;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Message;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.TextView;

/**
 * Represents the OrderMessage message from the RealTime protocol.
 *
 * <p>
 * Transmitted at the beginning of the trading session for an order whose lifetime spans multiple days, when a new order is entered in the trading platform, and when an already placed order is changed. It is not transmitted for Combinations
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 147;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #boardId()} starts, from the message's start.
     */
    public static final int BOARD_ID_OFFSET = 15;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 16;

    /**
     * Where {@link #orderEntryDate()} starts, from the message's start.
     */
    public static final int ORDER_ENTRY_DATE_OFFSET = 24;

    /**
     * Where {@link #orderStatus()} starts, from the message's start.
     */
    public static final int ORDER_STATUS_OFFSET = 32;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 34;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 35;

    /**
     * The decimal places of {@link #volume()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLUME_DECIMALS = 2;

    /**
     * Where {@link #matchedVolume()} starts, from the message's start.
     */
    public static final int MATCHED_VOLUME_OFFSET = 52;

    /**
     * The decimal places of {@link #matchedVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int MATCHED_VOLUME_DECIMALS = 2;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 69;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #originalPriceType()} starts, from the message's start.
     */
    public static final int ORIGINAL_PRICE_TYPE_OFFSET = 78;

    /**
     * Where {@link #orderLifetime()} starts, from the message's start.
     */
    public static final int ORDER_LIFETIME_OFFSET = 79;

    /**
     * Where {@link #specialConditions()} starts, from the message's start.
     */
    public static final int SPECIAL_CONDITIONS_OFFSET = 80;

    /**
     * Where {@link #conditionVolume()} starts, from the message's start.
     */
    public static final int CONDITION_VOLUME_OFFSET = 81;

    /**
     * The decimal places of {@link #conditionVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int CONDITION_VOLUME_DECIMALS = 2;

    /**
     * Where {@link #orderReleaseDate()} starts, from the message's start.
     */
    public static final int ORDER_RELEASE_DATE_OFFSET = 98;

    /**
     * Where {@link #orderReleaseTime()} starts, from the message's start.
     */
    public static final int ORDER_RELEASE_TIME_OFFSET = 106;

    /**
     * Where {@link #lastOrderUpdateDate()} starts, from the message's start.
     */
    public static final int LAST_ORDER_UPDATE_DATE_OFFSET = 118;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 126;

    /**
     * Where {@link #timeStamp()} starts, from the message's start.
     */
    public static final int TIME_STAMP_OFFSET = 127;

    private final TextView symbolView = new TextView(15, (byte) ' ', false, true);

    private final TextView orderStatusView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderMessage() {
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
     * The trading board under which the instrument is being traded
     *
     * @return the value, or null when the protocol declares none for {@link #boardIdRaw()}
     */
    public BoardId boardId() {
        return BoardId.get(boardIdRaw());
    }

    /**
     * The trading board under which the instrument is being traded
     *
     * @return the value as it was sent
     */
    public char boardIdRaw() {
        return (char) (buffer.getByte(offset + BOARD_ID_OFFSET) & 0xFF);
    }

    /**
     * The order's sequence number
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long orderNumber() {
        return Codec.getDigits(buffer, offset + ORDER_NUMBER_OFFSET, 8);
    }

    /**
     * The date the order entered the trading system
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long orderEntryDate() {
        return Codec.getClock(buffer, offset + ORDER_ENTRY_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * The status of the order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderStatus() {
        return orderStatusView.wrap(buffer, offset + ORDER_STATUS_OFFSET);
    }

    /**
     * The status of the order
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long orderStatusRaw() {
        return (Codec.getShortBE(buffer, offset + ORDER_STATUS_OFFSET) & 0xFFFFL);
    }

    /**
     * The order's side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * The order's side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * The trade's volume
     *
     * @return the raw integer, the value times ten to the power of VOLUME_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long volume() {
        return Codec.getTextDecimal(buffer, offset + VOLUME_OFFSET, 17, 2, false);
    }

    /**
     * The portion of the order's Volume that has been matched thus far
     *
     * @return the raw integer, the value times ten to the power of MATCHED_VOLUME_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long matchedVolume() {
        return Codec.getTextDecimal(buffer, offset + MATCHED_VOLUME_OFFSET, 17, 2, false);
    }

    /**
     * The trade's price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long price() {
        return Codec.getTextDecimal(buffer, offset + PRICE_OFFSET, 9, 4, false);
    }

    /**
     * The original price type
     *
     * @return the value, or null when the protocol declares none for {@link #originalPriceTypeRaw()}
     */
    public OriginalPriceType originalPriceType() {
        return OriginalPriceType.get(originalPriceTypeRaw());
    }

    /**
     * The original price type
     *
     * @return the value as it was sent
     */
    public char originalPriceTypeRaw() {
        return (char) (buffer.getByte(offset + ORIGINAL_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The order's lifetime
     *
     * @return the value, or null when the protocol declares none for {@link #orderLifetimeRaw()}
     */
    public OrderLifetime orderLifetime() {
        return OrderLifetime.get(orderLifetimeRaw());
    }

    /**
     * The order's lifetime
     *
     * @return the value as it was sent
     */
    public char orderLifetimeRaw() {
        return (char) (buffer.getByte(offset + ORDER_LIFETIME_OFFSET) & 0xFF);
    }

    /**
     * The condition of the order if available
     *
     * @return the value, or null when the protocol declares none for {@link #specialConditionsRaw()}
     */
    public SpecialConditions specialConditions() {
        return SpecialConditions.get(specialConditionsRaw());
    }

    /**
     * The condition of the order if available
     *
     * @return the value as it was sent
     */
    public char specialConditionsRaw() {
        return (char) (buffer.getByte(offset + SPECIAL_CONDITIONS_OFFSET) & 0xFF);
    }

    /**
     * The volume pertinent to a special condition of type M or O
     *
     * @return the raw integer, the value times ten to the power of CONDITION_VOLUME_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long conditionVolume() {
        return Codec.getTextDecimal(buffer, offset + CONDITION_VOLUME_OFFSET, 17, 2, false);
    }

    /**
     * The date the order was released to the Order Book, or for orders that undergo time priority changes the date when that change occurs
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long orderReleaseDate() {
        return Codec.getClock(buffer, offset + ORDER_RELEASE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * The time the order was released to the Order Book, or for orders that undergo time priority changes the time at which that change occurs
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long orderReleaseTime() {
        return Codec.getClock(buffer, offset + ORDER_RELEASE_TIME_OFFSET, 12, "hhiissffffff");
    }

    /**
     * The date of the last order update or modification
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long lastOrderUpdateDate() {
        return Codec.getClock(buffer, offset + LAST_ORDER_UPDATE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * The type of the order
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * The type of the order
     *
     * @return the value as it was sent
     */
    public char orderTypeRaw() {
        return (char) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Time the message was created in the Trading System, as local time to the microsecond
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long timeStamp() {
        return Codec.getClock(buffer, offset + TIME_STAMP_OFFSET, 20, "yyyyooddhhiissffffff");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        BoardId boardId = boardId();
        if (boardId == null) {
            builder.append(", boardId=").append(boardIdRaw());
        }
        else {
            builder.append(", boardId=").append(boardId.name());
        }
        builder.append(", orderNumber=");
        Codec.appendText(builder, buffer, offset + ORDER_NUMBER_OFFSET, 8);
        builder.append(", orderEntryDate=");
        Codec.appendText(builder, buffer, offset + ORDER_ENTRY_DATE_OFFSET, 8);
        builder.append(", orderStatus=").append(orderStatus());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", volume=");
        Codec.appendText(builder, buffer, offset + VOLUME_OFFSET, 17);
        builder.append(", matchedVolume=");
        Codec.appendText(builder, buffer, offset + MATCHED_VOLUME_OFFSET, 17);
        builder.append(", price=");
        Codec.appendText(builder, buffer, offset + PRICE_OFFSET, 9);
        OriginalPriceType originalPriceType = originalPriceType();
        if (originalPriceType == null) {
            builder.append(", originalPriceType=").append(originalPriceTypeRaw());
        }
        else {
            builder.append(", originalPriceType=").append(originalPriceType.name());
        }
        OrderLifetime orderLifetime = orderLifetime();
        if (orderLifetime == null) {
            builder.append(", orderLifetime=").append(orderLifetimeRaw());
        }
        else {
            builder.append(", orderLifetime=").append(orderLifetime.name());
        }
        SpecialConditions specialConditions = specialConditions();
        if (specialConditions == null) {
            builder.append(", specialConditions=").append(specialConditionsRaw());
        }
        else {
            builder.append(", specialConditions=").append(specialConditions.name());
        }
        builder.append(", conditionVolume=");
        Codec.appendText(builder, buffer, offset + CONDITION_VOLUME_OFFSET, 17);
        builder.append(", orderReleaseDate=");
        Codec.appendText(builder, buffer, offset + ORDER_RELEASE_DATE_OFFSET, 8);
        builder.append(", orderReleaseTime=");
        Codec.appendText(builder, buffer, offset + ORDER_RELEASE_TIME_OFFSET, 12);
        builder.append(", lastOrderUpdateDate=");
        Codec.appendText(builder, buffer, offset + LAST_ORDER_UPDATE_DATE_OFFSET, 8);
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        builder.append(", timeStamp=");
        Codec.appendText(builder, buffer, offset + TIME_STAMP_OFFSET, 20);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
