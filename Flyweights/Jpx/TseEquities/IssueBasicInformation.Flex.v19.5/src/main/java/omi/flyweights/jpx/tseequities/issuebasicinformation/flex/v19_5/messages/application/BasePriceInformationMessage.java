package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.BasePricePriceOfTheMiddleOfTheBook;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.Sign;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.UnitFlag;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.types.TextView;

/**
 * Represents the BasePriceInformationMessage message from the IssueBasicInformation protocol.
 *
 * <p>
 * In this Tag, the below items for the next business day or the day are set. This tag appears as part of an issue basic message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BasePriceInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Base Price Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 66;

    /**
     * Where {@link #reserved2()} starts, from the message's start.
     */
    public static final int RESERVED_2_OFFSET = 0;

    /**
     * Where {@link #basedBusinessDay()} starts, from the message's start.
     */
    public static final int BASED_BUSINESS_DAY_OFFSET = 2;

    /**
     * Where {@link #basePriceUnitFlag()} starts, from the message's start.
     */
    public static final int BASE_PRICE_UNIT_FLAG_OFFSET = 10;

    /**
     * Where {@link #basePricePrice()} starts, from the message's start.
     */
    public static final int BASE_PRICE_PRICE_OFFSET = 11;

    /**
     * The decimal places of {@link #basePricePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BASE_PRICE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #basePriceSign()} starts, from the message's start.
     */
    public static final int BASE_PRICE_SIGN_OFFSET = 25;

    /**
     * Where {@link #limitPriceMaximumUnitFlag()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_MAXIMUM_UNIT_FLAG_OFFSET = 26;

    /**
     * Where {@link #limitPriceMaximumPrice()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_MAXIMUM_PRICE_OFFSET = 27;

    /**
     * The decimal places of {@link #limitPriceMaximumPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_PRICE_MAXIMUM_PRICE_DECIMALS = 4;

    /**
     * Where {@link #limitPriceMaximumSign()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_MAXIMUM_SIGN_OFFSET = 41;

    /**
     * Where {@link #limitPriceMinimumUnitFlag()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_MINIMUM_UNIT_FLAG_OFFSET = 42;

    /**
     * Where {@link #limitPriceMinimumPrice()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_MINIMUM_PRICE_OFFSET = 43;

    /**
     * The decimal places of {@link #limitPriceMinimumPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_PRICE_MINIMUM_PRICE_DECIMALS = 4;

    /**
     * Where {@link #limitPriceMinimumSign()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_MINIMUM_SIGN_OFFSET = 57;

    /**
     * Where {@link #basePricePriceOfTheMiddleOfTheBook()} starts, from the message's start.
     */
    public static final int BASE_PRICE_PRICE_OF_THE_MIDDLE_OF_THE_BOOK_OFFSET = 58;

    /**
     * Where {@link #numberOfTickSizeTable()} starts, from the message's start.
     */
    public static final int NUMBER_OF_TICK_SIZE_TABLE_OFFSET = 59;

    /**
     * Where {@link #reserved1()} starts, from the message's start.
     */
    public static final int RESERVED_1_OFFSET = 61;

    /**
     * Where {@link #reserved4()} starts, from the message's start.
     */
    public static final int RESERVED_4_OFFSET = 62;

    private final TextView reserved2View = new TextView(2, (byte) ' ', true, true);

    private final TextView numberOfTickSizeTableView = new TextView(2, (byte) ' ', true, true);

    private final TextView reserved4View = new TextView(4, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BasePriceInformationMessage() {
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
    public TextView reserved2() {
        return reserved2View.wrap(buffer, offset + RESERVED_2_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reserved2Raw() {
        return (Codec.getShortBE(buffer, offset + RESERVED_2_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the applicable business day.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long basedBusinessDay() {
        return Codec.getClock(buffer, offset + BASED_BUSINESS_DAY_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Indicates the Unit Flag.
     *
     * @return the value, or null when the protocol declares none for {@link #basePriceUnitFlagRaw()}
     */
    public UnitFlag basePriceUnitFlag() {
        return UnitFlag.get(basePriceUnitFlagRaw());
    }

    /**
     * Indicates the Unit Flag.
     *
     * @return the value as it was sent
     */
    public char basePriceUnitFlagRaw() {
        return (char) (buffer.getByte(offset + BASE_PRICE_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the Base Price.
     *
     * @return the raw integer, the value times ten to the power of BASE_PRICE_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long basePricePrice() {
        return Codec.getTextDecimal(buffer, offset + BASE_PRICE_PRICE_OFFSET, 14, 4, false);
    }

    /**
     * Indicates the Sign of the Base Price.
     *
     * @return the value, or null when the protocol declares none for {@link #basePriceSignRaw()}
     */
    public Sign basePriceSign() {
        return Sign.get(basePriceSignRaw());
    }

    /**
     * Indicates the Sign of the Base Price.
     *
     * @return the value as it was sent
     */
    public char basePriceSignRaw() {
        return (char) (buffer.getByte(offset + BASE_PRICE_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Indicates the Unit Flag.
     *
     * @return the value, or null when the protocol declares none for {@link #limitPriceMaximumUnitFlagRaw()}
     */
    public UnitFlag limitPriceMaximumUnitFlag() {
        return UnitFlag.get(limitPriceMaximumUnitFlagRaw());
    }

    /**
     * Indicates the Unit Flag.
     *
     * @return the value as it was sent
     */
    public char limitPriceMaximumUnitFlagRaw() {
        return (char) (buffer.getByte(offset + LIMIT_PRICE_MAXIMUM_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the Base Price.
     *
     * @return the raw integer, the value times ten to the power of LIMIT_PRICE_MAXIMUM_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long limitPriceMaximumPrice() {
        return Codec.getTextDecimal(buffer, offset + LIMIT_PRICE_MAXIMUM_PRICE_OFFSET, 14, 4, false);
    }

    /**
     * Indicates the Sign of the Base Price.
     *
     * @return the value, or null when the protocol declares none for {@link #limitPriceMaximumSignRaw()}
     */
    public Sign limitPriceMaximumSign() {
        return Sign.get(limitPriceMaximumSignRaw());
    }

    /**
     * Indicates the Sign of the Base Price.
     *
     * @return the value as it was sent
     */
    public char limitPriceMaximumSignRaw() {
        return (char) (buffer.getByte(offset + LIMIT_PRICE_MAXIMUM_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Indicates the Unit Flag.
     *
     * @return the value, or null when the protocol declares none for {@link #limitPriceMinimumUnitFlagRaw()}
     */
    public UnitFlag limitPriceMinimumUnitFlag() {
        return UnitFlag.get(limitPriceMinimumUnitFlagRaw());
    }

    /**
     * Indicates the Unit Flag.
     *
     * @return the value as it was sent
     */
    public char limitPriceMinimumUnitFlagRaw() {
        return (char) (buffer.getByte(offset + LIMIT_PRICE_MINIMUM_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the Base Price.
     *
     * @return the raw integer, the value times ten to the power of LIMIT_PRICE_MINIMUM_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long limitPriceMinimumPrice() {
        return Codec.getTextDecimal(buffer, offset + LIMIT_PRICE_MINIMUM_PRICE_OFFSET, 14, 4, false);
    }

    /**
     * Indicates the Sign of the Base Price.
     *
     * @return the value, or null when the protocol declares none for {@link #limitPriceMinimumSignRaw()}
     */
    public Sign limitPriceMinimumSign() {
        return Sign.get(limitPriceMinimumSignRaw());
    }

    /**
     * Indicates the Sign of the Base Price.
     *
     * @return the value as it was sent
     */
    public char limitPriceMinimumSignRaw() {
        return (char) (buffer.getByte(offset + LIMIT_PRICE_MINIMUM_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Indicates the Base Price/Price of the Middle of the Book.
     *
     * @return the value, or null when the protocol declares none for {@link #basePricePriceOfTheMiddleOfTheBookRaw()}
     */
    public BasePricePriceOfTheMiddleOfTheBook basePricePriceOfTheMiddleOfTheBook() {
        return BasePricePriceOfTheMiddleOfTheBook.get(basePricePriceOfTheMiddleOfTheBookRaw());
    }

    /**
     * Indicates the Base Price/Price of the Middle of the Book.
     *
     * @return the value as it was sent
     */
    public char basePricePriceOfTheMiddleOfTheBookRaw() {
        return (char) (buffer.getByte(offset + BASE_PRICE_PRICE_OF_THE_MIDDLE_OF_THE_BOOK_OFFSET) & 0xFF);
    }

    /**
     * Indicates the Number of Tick Size Table.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView numberOfTickSizeTable() {
        return numberOfTickSizeTableView.wrap(buffer, offset + NUMBER_OF_TICK_SIZE_TABLE_OFFSET);
    }

    /**
     * Indicates the Number of Tick Size Table.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long numberOfTickSizeTableRaw() {
        return (Codec.getShortBE(buffer, offset + NUMBER_OF_TICK_SIZE_TABLE_OFFSET) & 0xFFFFL);
    }

    /**
     * This item is reserved.
     *
     * @return the character
     */
    public char reserved1() {
        return (char) (buffer.getByte(offset + RESERVED_1_OFFSET) & 0xFF);
    }

    /**
     * This item is reserved.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved4() {
        return reserved4View.wrap(buffer, offset + RESERVED_4_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reserved4Raw() {
        return (Codec.getIntBE(buffer, offset + RESERVED_4_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved2=").append(reserved2());
        builder.append(", basedBusinessDay=");
        Codec.appendText(builder, buffer, offset + BASED_BUSINESS_DAY_OFFSET, 8);
        UnitFlag basePriceUnitFlag = basePriceUnitFlag();
        if (basePriceUnitFlag == null) {
            builder.append(", basePriceUnitFlag=").append(basePriceUnitFlagRaw());
        }
        else {
            builder.append(", basePriceUnitFlag=").append(basePriceUnitFlag.name());
        }
        builder.append(", basePricePrice=");
        Codec.appendText(builder, buffer, offset + BASE_PRICE_PRICE_OFFSET, 14);
        Sign basePriceSign = basePriceSign();
        if (basePriceSign == null) {
            builder.append(", basePriceSign=").append(basePriceSignRaw());
        }
        else {
            builder.append(", basePriceSign=").append(basePriceSign.name());
        }
        UnitFlag limitPriceMaximumUnitFlag = limitPriceMaximumUnitFlag();
        if (limitPriceMaximumUnitFlag == null) {
            builder.append(", limitPriceMaximumUnitFlag=").append(limitPriceMaximumUnitFlagRaw());
        }
        else {
            builder.append(", limitPriceMaximumUnitFlag=").append(limitPriceMaximumUnitFlag.name());
        }
        builder.append(", limitPriceMaximumPrice=");
        Codec.appendText(builder, buffer, offset + LIMIT_PRICE_MAXIMUM_PRICE_OFFSET, 14);
        Sign limitPriceMaximumSign = limitPriceMaximumSign();
        if (limitPriceMaximumSign == null) {
            builder.append(", limitPriceMaximumSign=").append(limitPriceMaximumSignRaw());
        }
        else {
            builder.append(", limitPriceMaximumSign=").append(limitPriceMaximumSign.name());
        }
        UnitFlag limitPriceMinimumUnitFlag = limitPriceMinimumUnitFlag();
        if (limitPriceMinimumUnitFlag == null) {
            builder.append(", limitPriceMinimumUnitFlag=").append(limitPriceMinimumUnitFlagRaw());
        }
        else {
            builder.append(", limitPriceMinimumUnitFlag=").append(limitPriceMinimumUnitFlag.name());
        }
        builder.append(", limitPriceMinimumPrice=");
        Codec.appendText(builder, buffer, offset + LIMIT_PRICE_MINIMUM_PRICE_OFFSET, 14);
        Sign limitPriceMinimumSign = limitPriceMinimumSign();
        if (limitPriceMinimumSign == null) {
            builder.append(", limitPriceMinimumSign=").append(limitPriceMinimumSignRaw());
        }
        else {
            builder.append(", limitPriceMinimumSign=").append(limitPriceMinimumSign.name());
        }
        BasePricePriceOfTheMiddleOfTheBook basePricePriceOfTheMiddleOfTheBook = basePricePriceOfTheMiddleOfTheBook();
        if (basePricePriceOfTheMiddleOfTheBook == null) {
            builder.append(", basePricePriceOfTheMiddleOfTheBook=").append(basePricePriceOfTheMiddleOfTheBookRaw());
        }
        else {
            builder.append(", basePricePriceOfTheMiddleOfTheBook=").append(basePricePriceOfTheMiddleOfTheBook.name());
        }
        builder.append(", numberOfTickSizeTable=").append(numberOfTickSizeTable());
        builder.append(", reserved1=").append(reserved1());
        builder.append(", reserved4=").append(reserved4());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
