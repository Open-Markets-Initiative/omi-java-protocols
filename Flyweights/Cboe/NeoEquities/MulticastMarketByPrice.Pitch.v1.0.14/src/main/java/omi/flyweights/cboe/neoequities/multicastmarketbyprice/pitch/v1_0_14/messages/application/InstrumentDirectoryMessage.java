package omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.messages.application;

import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.enums.SecurityType;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.types.Codec;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.types.Flyweight;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.types.Message;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.types.TextView;

/**
 * Represents the InstrumentDirectoryMessage message from the MulticastMarketByPrice protocol.
 *
 * <p>
 * Disseminates information for each symbol. A separate Trading Status message indicates the status of each symbol. If no Trading Status message is received for a symbol, it is assumed to be Suspended.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 168;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #allowedBookTypes()} starts, from the message's start.
     */
    public static final int ALLOWED_BOOK_TYPES_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 9;

    /**
     * Where {@link #segment()} starts, from the message's start.
     */
    public static final int SEGMENT_OFFSET = 23;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 29;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 32;

    /**
     * Where {@link #fullName()} starts, from the message's start.
     */
    public static final int FULL_NAME_OFFSET = 36;

    /**
     * Where {@link #activeMarketMaker()} starts, from the message's start.
     */
    public static final int ACTIVE_MARKET_MAKER_OFFSET = 156;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 158;

    /**
     * Where {@link #instrumentFlags()} starts, from the message's start.
     */
    public static final int INSTRUMENT_FLAGS_OFFSET = 159;

    /**
     * Where {@link #previousClose()} starts, from the message's start.
     */
    public static final int PREVIOUS_CLOSE_OFFSET = 160;

    /**
     * The decimal places of {@link #previousClose()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_CLOSE_DECIMALS = 4;

    private final TextView symbolView = new TextView(14, (byte) ' ', false, true);

    private final TextView segmentView = new TextView(6, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView fullNameView = new TextView(120, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentDirectoryMessage() {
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
     * Time the message was generated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Defines the order book types allowed for the symbol. 0 means not allowed and 1 means allowed.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte allowedBookTypes() {
        return buffer.getByte(offset + ALLOWED_BOOK_TYPES_OFFSET);
    }

    /**
     * Reserved.
     *
     * @return bits 0 through 2 of {@link #allowedBookTypes()}
     */
    public int allowedBookTypesUnused() {
        return (int) (allowedBookTypes() & 0x7L);
    }

    /**
     * NEO-L book allowed.
     *
     * @return bit 3 of {@link #allowedBookTypes()}
     */
    public boolean allowedBookTypesNeoL() {
        return ((allowedBookTypes() >>> 3) & 1L) != 0L;
    }

    /**
     * NEO-N book allowed.
     *
     * @return bit 4 of {@link #allowedBookTypes()}
     */
    public boolean allowedBookTypesNeoN() {
        return ((allowedBookTypes() >>> 4) & 1L) != 0L;
    }

    /**
     * NEO-D book allowed.
     *
     * @return bit 5 of {@link #allowedBookTypes()}
     */
    public boolean allowedBookTypesNeoD() {
        return ((allowedBookTypes() >>> 5) & 1L) != 0L;
    }

    /**
     * Crossing Facility allowed.
     *
     * @return bit 6 of {@link #allowedBookTypes()}
     */
    public boolean allowedBookTypesCrossingFacility() {
        return ((allowedBookTypes() >>> 6) & 1L) != 0L;
    }

    /**
     * Special Settlement Term book allowed.
     *
     * @return bit 7 of {@link #allowedBookTypes()}
     */
    public boolean allowedBookTypesSst() {
        return ((allowedBookTypes() >>> 7) & 1L) != 0L;
    }

    /**
     * Symbol (right padded with spaces).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Segment the symbol is assigned to (right padded with spaces).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView segment() {
        return segmentView.wrap(buffer, offset + SEGMENT_OFFSET);
    }

    /**
     * Segment the symbol is assigned to (right padded with spaces).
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
     * The possible values will be the ISO 4217 codes for currency.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * The possible values will be the ISO 4217 codes for currency.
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
     * Indicates the minimum quantity/nominal value tradable on the market for a security.
     *
     * @return the value
     */
    public long lotSize() {
        return Codec.getIntLE(buffer, offset + LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique long name assigned to the symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fullName() {
        return fullNameView.wrap(buffer, offset + FULL_NAME_OFFSET);
    }

    /**
     * The active market maker broker id who will be carrying our market maker obligations for the instrument.
     *
     * @return the value
     */
    public int activeMarketMaker() {
        return Codec.getShortLE(buffer, offset + ACTIVE_MARKET_MAKER_OFFSET) & 0xFFFF;
    }

    /**
     * The security type of the instrument.
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * The security type of the instrument.
     *
     * @return the value as it was sent
     */
    public short securityTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Instrument flags.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte instrumentFlags() {
        return buffer.getByte(offset + INSTRUMENT_FLAGS_OFFSET);
    }

    /**
     * 0 = Not Allowed, 1 = Allowed.
     *
     * @return bit 0 of {@link #instrumentFlags()}
     */
    public boolean instrumentFlagsOddLotAllowed() {
        return (instrumentFlags() & 1L) != 0L;
    }

    /**
     * 0 = Not eligible, 1 = Eligible.
     *
     * @return bit 1 of {@link #instrumentFlags()}
     */
    public boolean instrumentFlagsClosingEligible() {
        return ((instrumentFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved.
     *
     * @return bits 2 through 7 of {@link #instrumentFlags()}
     */
    public int instrumentFlagsUnused() {
        return (int) ((instrumentFlags() >>> 2) & 0x3FL);
    }

    /**
     * The previous day's closing price.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_CLOSE_DECIMALS
     */
    public long previousClose() {
        return Codec.getLongLE(buffer, offset + PREVIOUS_CLOSE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", allowedBookTypes=").append(allowedBookTypes());
        builder.append(", symbol=").append(symbol());
        builder.append(", segment=").append(segment());
        builder.append(", currency=").append(currency());
        builder.append(", lotSize=").append(lotSize());
        builder.append(", fullName=").append(fullName());
        builder.append(", activeMarketMaker=").append(activeMarketMaker());
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        builder.append(", instrumentFlags=").append(instrumentFlags());
        builder.append(", previousClose=").append(Long.toUnsignedString(previousClose()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
