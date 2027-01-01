package omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application;

import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.enums.SymbolStatus;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Codec;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Flyweight;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Message;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.TextView;

/**
 * Represents the SymbolDirectoryMessage message from the Level2Replay protocol.
 *
 * <p>
 * Used to disseminate information (symbol, segment, ISIN, underlying, etc.) on each instrument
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
    public static final int BYTE_LENGTH = 63;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #symbolStatus()} starts, from the message's start.
     */
    public static final int SYMBOL_STATUS_OFFSET = 10;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 11;

    /**
     * Where {@link #sedol()} starts, from the message's start.
     */
    public static final int SEDOL_OFFSET = 23;

    /**
     * Where {@link #segment()} starts, from the message's start.
     */
    public static final int SEGMENT_OFFSET = 35;

    /**
     * Where {@link #underlying()} starts, from the message's start.
     */
    public static final int UNDERLYING_OFFSET = 41;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 47;

    /**
     * Where {@link #previousClosePrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_CLOSE_PRICE_OFFSET = 55;

    /**
     * The decimal places of {@link #previousClosePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_CLOSE_PRICE_DECIMALS = 8;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView sedolView = new TextView(12, (byte) ' ', false, true);

    private final TextView segmentView = new TextView(6, (byte) ' ', false, true);

    private final TextView underlyingView = new TextView(6, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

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
     * Nanoseconds since last message, accurate to the nearest microsecond.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument's symbol.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field will contain a space if the instrument is active.
     *
     * @return the value, or null when the protocol declares none for {@link #symbolStatusRaw()}
     */
    public SymbolStatus symbolStatus() {
        return SymbolStatus.get(symbolStatusRaw());
    }

    /**
     * This field will contain a space if the instrument is active.
     *
     * @return the value as it was sent
     */
    public char symbolStatusRaw() {
        return (char) (buffer.getByte(offset + SYMBOL_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Instrument identification number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Instrument identification number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sedol() {
        return sedolView.wrap(buffer, offset + SEDOL_OFFSET);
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
     * Reserved for future use
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlying() {
        return underlyingView.wrap(buffer, offset + UNDERLYING_OFFSET);
    }

    /**
     * Reserved for future use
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
     * ISO Currency Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * ISO Currency Code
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
     * Previous Close Price of instrument
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_CLOSE_PRICE_DECIMALS
     */
    public long previousClosePrice() {
        return Codec.getLongLE(buffer, offset + PREVIOUS_CLOSE_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", instrumentId=").append(instrumentId());
        SymbolStatus symbolStatus = symbolStatus();
        if (symbolStatus == null) {
            builder.append(", symbolStatus=").append(symbolStatusRaw());
        }
        else {
            builder.append(", symbolStatus=").append(symbolStatus.name());
        }
        builder.append(", isin=").append(isin());
        builder.append(", sedol=").append(sedol());
        builder.append(", segment=").append(segment());
        builder.append(", underlying=").append(underlying());
        builder.append(", currency=").append(currency());
        builder.append(", previousClosePrice=").append(previousClosePrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
