package omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.messages.application;

import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.enums.Frequency;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.enums.Market;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.enums.SecurityType;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.enums.Shortable;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.types.Codec;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.types.Flyweight;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.types.Message;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.types.TextView;

/**
 * Represents the ExtendedStockDirectoryMessage message from the SnapshotRecovery protocol.
 *
 * <p>
 * The symbol spin carries the Extended Stock Directory of bonds, debentures, rights, notes and warrants alongside the Stock Directory.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExtendedStockDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Extended Stock Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 71;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 0;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 1;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 11;

    /**
     * Where {@link #boardLotSize()} starts, from the message's start.
     */
    public static final int BOARD_LOT_SIZE_OFFSET = 19;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 23;

    /**
     * Where {@link #shortable()} starts, from the message's start.
     */
    public static final int SHORTABLE_OFFSET = 25;

    /**
     * Where {@link #frequency()} starts, from the message's start.
     */
    public static final int FREQUENCY_OFFSET = 26;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 36;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 39;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 40;

    /**
     * Where {@link #description()} starts, from the message's start.
     */
    public static final int DESCRIPTION_OFFSET = 48;

    private final TextView stockView = new TextView(10, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView descriptionView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExtendedStockDirectoryMessage() {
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
     * Indicates the listing market of security
     *
     * @return the value, or null when the protocol declares none for {@link #marketRaw()}
     */
    public Market market() {
        return Market.get(marketRaw());
    }

    /**
     * Indicates the listing market of security
     *
     * @return the value as it was sent
     */
    public char marketRaw() {
        return (char) (buffer.getByte(offset + MARKET_OFFSET) & 0xFF);
    }

    /**
     * Denotes the security symbol on Omega ATS and Lynx ATS
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Indicates a board lot size
     *
     * @return the value
     */
    public long boardLotSize() {
        return Codec.getIntBE(buffer, offset + BOARD_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Internal instrument identifier for Omega ATS and Lynx ATS
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates the short status of a security
     *
     * @return the value, or null when the protocol declares none for {@link #shortableRaw()}
     */
    public Shortable shortable() {
        return Shortable.get(shortableRaw());
    }

    /**
     * Indicates the short status of a security
     *
     * @return the value as it was sent
     */
    public char shortableRaw() {
        return (char) (buffer.getByte(offset + SHORTABLE_OFFSET) & 0xFF);
    }

    /**
     * Dividend frequency of the security
     *
     * @return the value, or null when the protocol declares none for {@link #frequencyRaw()}
     */
    public Frequency frequency() {
        return Frequency.get(frequencyRaw());
    }

    /**
     * Dividend frequency of the security
     *
     * @return the value as it was sent
     */
    public char frequencyRaw() {
        return (char) (buffer.getByte(offset + FREQUENCY_OFFSET) & 0xFF);
    }

    /**
     * Indicates currency for the symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Indicates currency for the symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Instrument class of the security
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * Instrument class of the security
     *
     * @return the value as it was sent
     */
    public char securityTypeRaw() {
        return (char) (buffer.getByte(offset + SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Date of expiry in the format YYYYMMDD
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long expiryDate() {
        return Codec.getClock(buffer, offset + EXPIRY_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Description of Security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView description() {
        return descriptionView.wrap(buffer, offset + DESCRIPTION_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        Market market = market();
        if (market == null) {
            builder.append("market=").append(marketRaw());
        }
        else {
            builder.append("market=").append(market.name());
        }
        builder.append(", stock=").append(stock());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", boardLotSize=").append(boardLotSize());
        builder.append(", instrumentId=").append(instrumentId());
        Shortable shortable = shortable();
        if (shortable == null) {
            builder.append(", shortable=").append(shortableRaw());
        }
        else {
            builder.append(", shortable=").append(shortable.name());
        }
        Frequency frequency = frequency();
        if (frequency == null) {
            builder.append(", frequency=").append(frequencyRaw());
        }
        else {
            builder.append(", frequency=").append(frequency.name());
        }
        builder.append(", currency=").append(currency());
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        builder.append(", expiryDate=");
        Codec.appendText(builder, buffer, offset + EXPIRY_DATE_OFFSET, 8);
        builder.append(", description=").append(description());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
