package omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application;

import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.enums.ListingState;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.groups.FutureLegEntry;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.groups.FutureLegList;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.types.Codec;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.types.Flyweight;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.types.Message;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.types.TextView;

/**
 * Represents the FuturesInstrumentDefinitionMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * The Futures Instrument Definition message can be sent as a sequenced message or an un-sequenced message. It is sent as a sequenced message when the system starts up at the beginning of a trading session or an the instrument is created or modified during a trading day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FuturesInstrumentDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Futures Instrument Definition Message";

    /**
     * The least length of the message in bytes, with no Future Leg entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 43;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #unitTimestamp()} starts, from the message's start.
     */
    public static final int UNIT_TIMESTAMP_OFFSET = 10;

    /**
     * Where {@link #reportSymbol()} starts, from the message's start.
     */
    public static final int REPORT_SYMBOL_OFFSET = 14;

    /**
     * Where {@link #futuresFlags()} starts, from the message's start.
     */
    public static final int FUTURES_FLAGS_OFFSET = 20;

    /**
     * Where {@link #expirationDate()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_OFFSET = 21;

    /**
     * Where {@link #contractSize()} starts, from the message's start.
     */
    public static final int CONTRACT_SIZE_OFFSET = 25;

    /**
     * Where {@link #listingState()} starts, from the message's start.
     */
    public static final int LISTING_STATE_OFFSET = 27;

    /**
     * Where {@link #priceIncrement()} starts, from the message's start.
     */
    public static final int PRICE_INCREMENT_OFFSET = 28;

    /**
     * The decimal places of {@link #priceIncrement()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_INCREMENT_DECIMALS = 4;

    /**
     * Where {@link #legCount()} starts, from the message's start.
     */
    public static final int LEG_COUNT_OFFSET = 36;

    /**
     * Where {@link #legOffset()} starts, from the message's start.
     */
    public static final int LEG_OFFSET_OFFSET = 37;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 38;

    /**
     * Where {@link #contractDate()} starts, from the message's start.
     */
    public static final int CONTRACT_DATE_OFFSET = 39;

    /**
     * Where {@link #futureLeg()} starts, from the message's start.
     */
    public static final int FUTURE_LEG_OFFSET = 43;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView reportSymbolView = new TextView(6, (byte) ' ', false, true);

    private final FutureLegList futureLegList = new FutureLegList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FuturesInstrumentDefinitionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Future Leg entries as {@link #legCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = FUTURE_LEG_OFFSET + (long) legCount() * FutureLegEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Six character, base 62 symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Six character, base 62 symbol.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Unit timestamp expressed as number of whole seconds since the Epoch (Midnight, January 1, 1970 UTC).
     *
     * @return the value
     */
    public long unitTimestamp() {
        return Codec.getIntLE(buffer, offset + UNIT_TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol for product or underlying security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reportSymbol() {
        return reportSymbolView.wrap(buffer, offset + REPORT_SYMBOL_OFFSET);
    }

    /**
     * Symbol for product or underlying security.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reportSymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + REPORT_SYMBOL_OFFSET);
    }

    /**
     * Futures Flags bitfields
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte futuresFlags() {
        return buffer.getByte(offset + FUTURES_FLAGS_OFFSET);
    }

    /**
     * Set for a Variance Future, clear for a Standard Future
     *
     * @return bit 0 of {@link #futuresFlags()}
     */
    public boolean futuresFlagsVariance() {
        return (futuresFlags() & 1L) != 0L;
    }

    /**
     * Reserved 1-7 Bits
     *
     * @return bits 1 through 7 of {@link #futuresFlags()}
     */
    public int futuresFlagsReservedFlags() {
        return (int) ((futuresFlags() >>> 1) & 0x7FL);
    }

    /**
     * Expiration Date of Instrument.
     *
     * @return the value
     */
    public long expirationDate() {
        return Codec.getIntLE(buffer, offset + EXPIRATION_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contract size of Instrument. Contract sizes less than 1 are represented with a 0 value; refer to the product specification for the contract size.
     *
     * @return the value
     */
    public int contractSize() {
        return Codec.getShortLE(buffer, offset + CONTRACT_SIZE_OFFSET) & 0xFFFF;
    }

    /**
     * Listing State Values
     *
     * @return the value, or null when the protocol declares none for {@link #listingStateRaw()}
     */
    public ListingState listingState() {
        return ListingState.get(listingStateRaw());
    }

    /**
     * Listing State Values
     *
     * @return the value as it was sent
     */
    public char listingStateRaw() {
        return (char) (buffer.getByte(offset + LISTING_STATE_OFFSET) & 0xFF);
    }

    /**
     * Minimum Price Increment.
     *
     * @return the raw integer, the value times ten to the power of PRICE_INCREMENT_DECIMALS
     */
    public long priceIncrement() {
        return Codec.getLongLE(buffer, offset + PRICE_INCREMENT_OFFSET);
    }

    /**
     * Values greater than 0 indicate this is a spread instrument.
     *
     * @return the value
     */
    public short legCount() {
        return (short) (buffer.getByte(offset + LEG_COUNT_OFFSET) & 0xFF);
    }

    /**
     * Leg definitions, if any, begin at this offset from the beginning of the message. Possible values are 0 (no legs present) or 45 (spread instrument).
     *
     * @return the value
     */
    public short legOffset() {
        return (short) (buffer.getByte(offset + LEG_OFFSET_OFFSET) & 0xFF);
    }

    /**
     * Reserved. Value will always be zero.
     *
     * @return the value
     */
    public short reserved() {
        return (short) (buffer.getByte(offset + RESERVED_OFFSET) & 0xFF);
    }

    /**
     * Populated for single leg instruments only. Zero-filled for spread instruments. The date that should be used in describing the future's third party symbol and the measurement period of the contract.
     *
     * @return the value
     */
    public long contractDate() {
        return Codec.getIntLE(buffer, offset + CONTRACT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Future Leg
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #legCount()} counts
     */
    public FutureLegList futureLeg() {
        return futureLegList.wrap(buffer, offset + FUTURE_LEG_OFFSET, (int) legCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbol=").append(symbol());
        builder.append(", unitTimestamp=").append(unitTimestamp());
        builder.append(", reportSymbol=").append(reportSymbol());
        builder.append(", futuresFlags=").append(futuresFlags());
        builder.append(", expirationDate=").append(expirationDate());
        builder.append(", contractSize=").append(contractSize());
        ListingState listingState = listingState();
        if (listingState == null) {
            builder.append(", listingState=").append(listingStateRaw());
        }
        else {
            builder.append(", listingState=").append(listingState.name());
        }
        builder.append(", priceIncrement=").append(priceIncrement());
        builder.append(", legCount=").append(legCount());
        builder.append(", legOffset=").append(legOffset());
        builder.append(", reserved=").append(reserved());
        builder.append(", contractDate=").append(contractDate());
        builder.append(", futureLeg=[");
        FutureLegList entries = futureLeg();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
