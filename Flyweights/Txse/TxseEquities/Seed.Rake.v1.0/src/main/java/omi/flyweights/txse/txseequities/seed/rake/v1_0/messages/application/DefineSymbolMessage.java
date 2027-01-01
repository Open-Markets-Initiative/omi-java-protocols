package omi.flyweights.txse.txseequities.seed.rake.v1_0.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_0.enums.ListingMarket;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Message;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.TextView;

/**
 * Represents the DefineSymbolMessage message from the Seed protocol.
 *
 * <p>
 * Symbol definition containing instrument details and trading parameters. A DefineSymbol will be followed by a SymbolStatus message establishing the initial trading state for the symbol. Clients must treat a symbol as operationally HALTED while awaiting the accompanying SymbolStatus.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DefineSymbolMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Define Symbol Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 32;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 10;

    /**
     * Where {@link #suffix()} starts, from the message's start.
     */
    public static final int SUFFIX_OFFSET = 18;

    /**
     * Where {@link #matchingEngineId()} starts, from the message's start.
     */
    public static final int MATCHING_ENGINE_ID_OFFSET = 26;

    /**
     * Where {@link #defineSymbolBitFields()} starts, from the message's start.
     */
    public static final int DEFINE_SYMBOL_BIT_FIELDS_OFFSET = 27;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 28;

    /**
     * Where {@link #listingMarket()} starts, from the message's start.
     */
    public static final int LISTING_MARKET_OFFSET = 32;

    private final TextView symbolView = new TextView(8, (byte) ' ', false, true);

    private final TextView suffixView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DefineSymbolMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        if (hasListingMarket()) {
            length += 1;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Transaction time.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Symbol identifier.
     *
     * @return the value
     */
    public short symbolId() {
        return Codec.getShortLE(buffer, offset + SYMBOL_ID_OFFSET);
    }

    /**
     * Security identifier root represented in CMS format.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Security identifier root represented in CMS format.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Security identifier suffix represented in CMS format.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView suffix() {
        return suffixView.wrap(buffer, offset + SUFFIX_OFFSET);
    }

    /**
     * Security identifier suffix represented in CMS format.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long suffixRaw() {
        return Codec.getLongBE(buffer, offset + SUFFIX_OFFSET);
    }

    /**
     * The matching engine to which this symbol is assigned for the trading session.
     *
     * @return the value
     */
    public byte matchingEngineId() {
        return buffer.getByte(offset + MATCHING_ENGINE_ID_OFFSET);
    }

    /**
     * Bitfield used in DefineSymbol message.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte defineSymbolBitFields() {
        return buffer.getByte(offset + DEFINE_SYMBOL_BIT_FIELDS_OFFSET);
    }

    /**
     * Test symbol flag.
     *
     * @return bit 0 of {@link #defineSymbolBitFields()}
     */
    public boolean defineSymbolBitFieldsIsTest() {
        return (defineSymbolBitFields() & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 1 through 7 of {@link #defineSymbolBitFields()}
     */
    public int defineSymbolBitFieldsReserved() {
        return (int) ((defineSymbolBitFields() >>> 1) & 0x7FL);
    }

    /**
     * The number of shares constituting one round lot.
     *
     * @return the value
     */
    public int lotSize() {
        return Codec.getIntLE(buffer, offset + LOT_SIZE_OFFSET);
    }

    /**
     * Gets whether {@link #listingMarket()} is on the wire: it is sent while the message's bytes remain.
     *
     * @return whether it is on the wire
     */
    public boolean hasListingMarket() {
        return end - offset > LISTING_MARKET_OFFSET;
    }

    /**
     * Enum ListingMarket. Added in 0.20.draft; absent in pre-0.20 senders, so it is a length-tolerant trailing field - present only when the frame extends past lotSize.
     *
     * @return the value, or null when the protocol declares none for {@link #listingMarketRaw()}
     * @throws IllegalStateException when {@link #hasListingMarket()} says it is not on the wire
     */
    public ListingMarket listingMarket() {
        return ListingMarket.get(listingMarketRaw());
    }

    /**
     * Enum ListingMarket. Added in 0.20.draft; absent in pre-0.20 senders, so it is a length-tolerant trailing field - present only when the frame extends past lotSize.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasListingMarket()} says it is not on the wire
     */
    public byte listingMarketRaw() {
        if (!hasListingMarket()) {
            throw new IllegalStateException("Listing Market is not on the wire");
        }
        return buffer.getByte(offset + LISTING_MARKET_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", symbol=").append(symbol());
        builder.append(", suffix=").append(suffix());
        builder.append(", matchingEngineId=").append(matchingEngineId());
        builder.append(", defineSymbolBitFields=").append(defineSymbolBitFields());
        builder.append(", lotSize=").append(lotSize());
        if (hasListingMarket()) {
            ListingMarket listingMarket = listingMarket();
            if (listingMarket == null) {
                builder.append(", listingMarket=").append(listingMarketRaw());
            }
            else {
                builder.append(", listingMarket=").append(listingMarket.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
