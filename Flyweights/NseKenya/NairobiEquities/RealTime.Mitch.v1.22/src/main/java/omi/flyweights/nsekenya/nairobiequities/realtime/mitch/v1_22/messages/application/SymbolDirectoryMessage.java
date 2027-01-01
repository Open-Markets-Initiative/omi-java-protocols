package omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.OptionType;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.SymbolStatus;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Message;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.TextView;

/**
 * Represents the SymbolDirectoryMessage message from the RealTime protocol.
 *
 * <p>
 * Used to disseminate information (e.g. symbol, segment, ISIN, underlying, etc.) on each instrument.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 87;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #symbolStatus()} starts, from the message's start.
     */
    public static final int SYMBOL_STATUS_OFFSET = 16;

    /**
     * Where {@link #identificationNumber()} starts, from the message's start.
     */
    public static final int IDENTIFICATION_NUMBER_OFFSET = 17;

    /**
     * Where {@link #segment()} starts, from the message's start.
     */
    public static final int SEGMENT_OFFSET = 29;

    /**
     * Where {@link #expirationDate()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_OFFSET = 35;

    /**
     * Where {@link #underlying()} starts, from the message's start.
     */
    public static final int UNDERLYING_OFFSET = 43;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 49;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 53;

    /**
     * Where {@link #issuer()} starts, from the message's start.
     */
    public static final int ISSUER_OFFSET = 54;

    /**
     * Where {@link #issueDate()} starts, from the message's start.
     */
    public static final int ISSUE_DATE_OFFSET = 60;

    /**
     * Where {@link #coupon()} starts, from the message's start.
     */
    public static final int COUPON_OFFSET = 68;

    /**
     * The decimal places of {@link #coupon()}: its raw integer is the value times ten to this power.
     */
    public static final int COUPON_DECIMALS = 4;

    /**
     * Where {@link #symbolDirectoryFlags()} starts, from the message's start.
     */
    public static final int SYMBOL_DIRECTORY_FLAGS_OFFSET = 72;

    /**
     * Where {@link #subBookFlags()} starts, from the message's start.
     */
    public static final int SUB_BOOK_FLAGS_OFFSET = 73;

    /**
     * Where {@link #corporateAction()} starts, from the message's start.
     */
    public static final int CORPORATE_ACTION_OFFSET = 74;

    /**
     * Where {@link #issuedQuantity()} starts, from the message's start.
     */
    public static final int ISSUED_QUANTITY_OFFSET = 79;

    /**
     * The decimal places of {@link #issuedQuantity()}: its raw integer is the value times ten to this power.
     */
    public static final int ISSUED_QUANTITY_DECIMALS = 8;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView identificationNumberView = new TextView(12, (byte) ' ', false, true);

    private final TextView segmentView = new TextView(6, (byte) ' ', false, true);

    private final TextView underlyingView = new TextView(6, (byte) ' ', false, true);

    private final TextView issuerView = new TextView(6, (byte) ' ', false, true);

    private final TextView corporateActionView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolDirectoryMessage() {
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
     * Nanoseconds offset from the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument's symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Status of the instrument. This field will contain a space if the instrument is active.
     *
     * @return the value, or null when the protocol declares none for {@link #symbolStatusRaw()}
     */
    public SymbolStatus symbolStatus() {
        return SymbolStatus.get(symbolStatusRaw());
    }

    /**
     * Status of the instrument. This field will contain a space if the instrument is active.
     *
     * @return the value as it was sent
     */
    public char symbolStatusRaw() {
        return (char) (buffer.getByte(offset + SYMBOL_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Instrument identification number (e.g. ISIN, CUSIP, etc.)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView identificationNumber() {
        return identificationNumberView.wrap(buffer, offset + IDENTIFICATION_NUMBER_OFFSET);
    }

    /**
     * Segment the instrument is assigned to.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView segment() {
        return segmentView.wrap(buffer, offset + SEGMENT_OFFSET);
    }

    /**
     * Segment the instrument is assigned to.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long segmentRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SEGMENT_OFFSET);
    }

    /**
     * Date an instrument expires or matures. This field will contain only spaces if the instrument is not a derivative or fixed income instrument.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long expirationDate() {
        return Codec.getClock(buffer, offset + EXPIRATION_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Symbol of the underlying instrument. This field will contain only spaces if the instrument is not a derivative.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlying() {
        return underlyingView.wrap(buffer, offset + UNDERLYING_OFFSET);
    }

    /**
     * Symbol of the underlying instrument. This field will contain only spaces if the instrument is not a derivative.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingRaw() {
        return Codec.getUnsigned6BE(buffer, offset + UNDERLYING_OFFSET);
    }

    /**
     * Strike price of an option. The price will be zero if the instrument is not an option.
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public int strikePrice() {
        return Codec.getIntLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Call or put. This field will contain a space if the instrument is not an option.
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * Call or put. This field will contain a space if the instrument is not an option.
     *
     * @return the value as it was sent
     */
    public char optionTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Issuer of the instrument. This field will contain all spaces if the instrument is not an equity or fixed income instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuer() {
        return issuerView.wrap(buffer, offset + ISSUER_OFFSET);
    }

    /**
     * Issuer of the instrument. This field will contain all spaces if the instrument is not an equity or fixed income instrument.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issuerRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ISSUER_OFFSET);
    }

    /**
     * Date instrument was issued. This field will contain all spaces if the instrument is not a fixed income instrument.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long issueDate() {
        return Codec.getClock(buffer, offset + ISSUE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Rate of interest applied to the face value. This is a percentage field (e.g. 0.05 represents 5%). The price will be zero if the instrument is not a fixed income instrument.
     *
     * @return the raw integer, the value times ten to the power of COUPON_DECIMALS
     */
    public int coupon() {
        return Codec.getIntLE(buffer, offset + COUPON_OFFSET);
    }

    /**
     * Instrument flags of the Symbol Directory message, which the document labels Flags.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte symbolDirectoryFlags() {
        return buffer.getByte(offset + SYMBOL_DIRECTORY_FLAGS_OFFSET);
    }

    /**
     * Inverse order book
     *
     * @return bit 0 of {@link #symbolDirectoryFlags()}
     */
    public boolean symbolDirectoryFlagsInverseOrderBook() {
        return (symbolDirectoryFlags() & 1L) != 0L;
    }

    /**
     * Not defined
     *
     * @return bits 1 through 7 of {@link #symbolDirectoryFlags()}
     */
    public int symbolDirectoryFlagsReserved() {
        return (int) ((symbolDirectoryFlags() >>> 1) & 0x7FL);
    }

    /**
     * Order books a message relates to, one bit per book. The document labels this field Sub Book, the label it also gives the single valued order book code of the trade and statistics messages; the two are different encodings.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte subBookFlags() {
        return buffer.getByte(offset + SUB_BOOK_FLAGS_OFFSET);
    }

    /**
     * Regular order book
     *
     * @return bit 0 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsRegular() {
        return (subBookFlags() & 1L) != 0L;
    }

    /**
     * Off-Book order book
     *
     * @return bit 1 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsOffBook() {
        return ((subBookFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Block Trade order book
     *
     * @return bit 2 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsBlockTrade() {
        return ((subBookFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Odd Lot order book
     *
     * @return bit 3 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsOddLot() {
        return ((subBookFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Early Settlement order book
     *
     * @return bit 4 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsEarlySettlement() {
        return ((subBookFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Bulletin Board order book
     *
     * @return bit 5 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsBulletinBoard() {
        return ((subBookFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Auction order book
     *
     * @return bit 6 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsAuction() {
        return ((subBookFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * All or None order book
     *
     * @return bit 7 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsAllOrNone() {
        return ((subBookFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * Pipe separated field. Identifies the type of Corporate Actions applicable on the instrument for the current Trading day.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView corporateAction() {
        return corporateActionView.wrap(buffer, offset + CORPORATE_ACTION_OFFSET);
    }

    /**
     * Pipe separated field. Identifies the type of Corporate Actions applicable on the instrument for the current Trading day.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long corporateActionRaw() {
        return Codec.getUnsigned5BE(buffer, offset + CORPORATE_ACTION_OFFSET);
    }

    /**
     * Issued Quantity of the instrument.
     *
     * @return the raw integer, the value times ten to the power of ISSUED_QUANTITY_DECIMALS
     */
    public long issuedQuantity() {
        return Codec.getLongLE(buffer, offset + ISSUED_QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", symbol=").append(symbol());
        SymbolStatus symbolStatus = symbolStatus();
        if (symbolStatus == null) {
            builder.append(", symbolStatus=").append(symbolStatusRaw());
        }
        else {
            builder.append(", symbolStatus=").append(symbolStatus.name());
        }
        builder.append(", identificationNumber=").append(identificationNumber());
        builder.append(", segment=").append(segment());
        builder.append(", expirationDate=");
        Codec.appendText(builder, buffer, offset + EXPIRATION_DATE_OFFSET, 8);
        builder.append(", underlying=").append(underlying());
        builder.append(", strikePrice=").append(strikePrice());
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        builder.append(", issuer=").append(issuer());
        builder.append(", issueDate=");
        Codec.appendText(builder, buffer, offset + ISSUE_DATE_OFFSET, 8);
        builder.append(", coupon=").append(coupon());
        builder.append(", symbolDirectoryFlags=").append(symbolDirectoryFlags());
        builder.append(", subBookFlags=").append(subBookFlags());
        builder.append(", corporateAction=").append(corporateAction());
        builder.append(", issuedQuantity=").append(issuedQuantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
