package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.Currency;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.ProductIdentificationType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.TextView;

/**
 * Represents the IndexPortfolioEntry message from the SnapshotFullDepth protocol.
 *
 * <p>
 * The message contains information about a product providing the index portfolio
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexPortfolioEntry extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Portfolio Entry";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 59;

    /**
     * Where {@link #id()} starts, from the message's start.
     */
    public static final int ID_OFFSET = 0;

    /**
     * Where {@link #indexId()} starts, from the message's start.
     */
    public static final int INDEX_ID_OFFSET = 4;

    /**
     * Where {@link #presenceFlagsIndexPortfolioEntryPresenceFlags()} starts, from the message's start.
     */
    public static final int PRESENCE_FLAGS_INDEX_PORTFOLIO_ENTRY_PRESENCE_FLAGS_OFFSET = 8;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 9;

    /**
     * Where {@link #productIdentification()} starts, from the message's start.
     */
    public static final int PRODUCT_IDENTIFICATION_OFFSET = 13;

    /**
     * Where {@link #productIdentificationType()} starts, from the message's start.
     */
    public static final int PRODUCT_IDENTIFICATION_TYPE_OFFSET = 43;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 44;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 48;

    /**
     * Where {@link #instrumentPacket()} starts, from the message's start.
     */
    public static final int INSTRUMENT_PACKET_OFFSET = 50;

    /**
     * Where {@link #suspended()} starts, from the message's start.
     */
    public static final int SUSPENDED_OFFSET = 58;

    private final TextView productIdentificationView = new TextView(30, (byte) ' ', false, true);

    private final TextView micView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexPortfolioEntry() {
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
     * ID of the market structure
     *
     * @return the value
     */
    public long id() {
        return Codec.getIntLE(buffer, offset + ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ID of index
     *
     * @return the value
     */
    public long indexId() {
        return Codec.getIntLE(buffer, offset + INDEX_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates presence of values within IndexPortfolioEntry fields
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte presenceFlagsIndexPortfolioEntryPresenceFlags() {
        return buffer.getByte(offset + PRESENCE_FLAGS_INDEX_PORTFOLIO_ENTRY_PRESENCE_FLAGS_OFFSET);
    }

    /**
     * Has Instrument Id
     *
     * @return bit 0 of {@link #presenceFlagsIndexPortfolioEntryPresenceFlags()}
     */
    public boolean presenceFlagsIndexPortfolioEntryPresenceFlagsHasInstrumentId() {
        return (presenceFlagsIndexPortfolioEntryPresenceFlags() & 1L) != 0L;
    }

    /**
     * Reserved 17 Index Portfolio Entry Presence Flags
     *
     * @return bits 1 through 7 of {@link #presenceFlagsIndexPortfolioEntryPresenceFlags()}
     */
    public int presenceFlagsIndexPortfolioEntryPresenceFlagsReserved17IndexPortfolioEntryPresenceFlags() {
        return (int) ((presenceFlagsIndexPortfolioEntryPresenceFlags() >>> 1) & 0x7FL);
    }

    /**
     * ID of financial instrument
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Product identification
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productIdentification() {
        return productIdentificationView.wrap(buffer, offset + PRODUCT_IDENTIFICATION_OFFSET);
    }

    /**
     * Product identification type
     *
     * @return the value, or null when the protocol declares none for {@link #productIdentificationTypeRaw()}
     */
    public ProductIdentificationType productIdentificationType() {
        return ProductIdentificationType.get(productIdentificationTypeRaw());
    }

    /**
     * Product identification type
     *
     * @return the value as it was sent
     */
    public short productIdentificationTypeRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_IDENTIFICATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Market structure's Market Identifier Code (MIC) as specified in ISO 10383
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mic() {
        return micView.wrap(buffer, offset + MIC_OFFSET);
    }

    /**
     * Market structure's Market Identifier Code (MIC) as specified in ISO 10383
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long micRaw() {
        return (Codec.getIntBE(buffer, offset + MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Trading currency (e.g
     *
     * @return the value, or null when the protocol declares none for {@link #currencyRaw()}
     */
    public Currency currency() {
        return Currency.get(currencyRaw());
    }

    /**
     * Trading currency (e.g
     *
     * @return the value as it was sent
     */
    public int currencyRaw() {
        return Codec.getShortLE(buffer, offset + CURRENCY_OFFSET) & 0xFFFF;
    }

    /**
     * Instrument packet in index portfolio / of information product
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrumentPacket() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_PACKET_OFFSET);
    }

    /**
     * Is instrument suspended
     *
     * @return the value
     */
    public short suspended() {
        return (short) (buffer.getByte(offset + SUSPENDED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("id=").append(id());
        builder.append(", indexId=").append(indexId());
        builder.append(", presenceFlagsIndexPortfolioEntryPresenceFlags=").append(presenceFlagsIndexPortfolioEntryPresenceFlags());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", productIdentification=").append(productIdentification());
        ProductIdentificationType productIdentificationType = productIdentificationType();
        if (productIdentificationType == null) {
            builder.append(", productIdentificationType=").append(productIdentificationTypeRaw());
        }
        else {
            builder.append(", productIdentificationType=").append(productIdentificationType.name());
        }
        builder.append(", mic=").append(mic());
        Currency currency = currency();
        if (currency == null) {
            builder.append(", currency=").append(currencyRaw());
        }
        else {
            builder.append(", currency=").append(currency.name());
        }
        builder.append(", instrumentPacket=").append(Long.toUnsignedString(instrumentPacket()));
        builder.append(", suspended=").append(suspended());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
