package omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application;

import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.enums.Status;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.enums.Type;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.groups.LargeTickSizesGroupEntry;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.groups.LargeTickSizesGroupList;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.groups.LegsGroupEntry;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.groups.LegsGroupList;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Codec;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.DecodeException;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Flyweight;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Message;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.TextView;

/**
 * Represents the InstrumentDefinitionMessage message from the MarketDataApi protocol.
 *
 * <p>
 * InstrumentDefinitionMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Definition Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 268;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #nameField()} starts, from the message's start.
     */
    public static final int NAME_OFFSET = 8;

    /**
     * Where {@link #indexId()} starts, from the message's start.
     */
    public static final int INDEX_ID_OFFSET = 136;

    /**
     * Where {@link #underlying()} starts, from the message's start.
     */
    public static final int UNDERLYING_OFFSET = 144;

    /**
     * Where {@link #quantityAsset()} starts, from the message's start.
     */
    public static final int QUANTITY_ASSET_OFFSET = 208;

    /**
     * Where {@link #priceAsset()} starts, from the message's start.
     */
    public static final int PRICE_ASSET_OFFSET = 216;

    /**
     * Where {@link #expiryTime()} starts, from the message's start.
     */
    public static final int EXPIRY_TIME_OFFSET = 224;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 232;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 9;

    /**
     * Where {@link #minOrderQuantity()} starts, from the message's start.
     */
    public static final int MIN_ORDER_QUANTITY_OFFSET = 240;

    /**
     * Where {@link #tickSize()} starts, from the message's start.
     */
    public static final int TICK_SIZE_OFFSET = 248;

    /**
     * The decimal places of {@link #tickSize()}: its raw integer is the value times ten to this power.
     */
    public static final int TICK_SIZE_DECIMALS = 9;

    /**
     * Where {@link #quantityExponent()} starts, from the message's start.
     */
    public static final int QUANTITY_EXPONENT_OFFSET = 256;

    /**
     * Where {@link #type()} starts, from the message's start.
     */
    public static final int TYPE_OFFSET = 257;

    /**
     * Where {@link #flags()} starts, from the message's start.
     */
    public static final int FLAGS_OFFSET = 258;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 259;

    /**
     * Where {@link #largeTickSizesGroupsBlockLength()} starts, from the message's start.
     */
    public static final int LARGE_TICK_SIZES_GROUPS_BLOCK_LENGTH_OFFSET = 260;

    /**
     * Where {@link #largeTickSizesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int LARGE_TICK_SIZES_GROUPS_NUM_IN_GROUP_OFFSET = 262;

    /**
     * Where {@link #largeTickSizesGroup()} starts, from the message's start.
     */
    public static final int LARGE_TICK_SIZES_GROUP_OFFSET = 264;

    private final TextView nameFieldView = new TextView(128, (byte) '\u0000', false, true);

    private final TextView underlyingView = new TextView(64, (byte) '\u0000', false, true);

    private final TextView quantityAssetView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView priceAssetView = new TextView(8, (byte) '\u0000', false, true);

    private final LargeTickSizesGroupList largeTickSizesGroupList = new LargeTickSizesGroupList();

    private final LegsGroupList legsGroupList = new LegsGroupList();

    private int largeTickSizesGroupStart;

    private int largeTickSizesGroupCount;

    private int largeTickSizesGroupStride;

    private int largeTickSizesGroupEnd;

    private int legsGroupStart;

    private int legsGroupCount;

    private int legsGroupStride;

    private int legsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentDefinitionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = LARGE_TICK_SIZES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = largeTickSizesGroupsNumInGroup();
        stride = largeTickSizesGroupsBlockLength();
        if (stride < LargeTickSizesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Instrument Definition Message states its Large Tick Sizes Group entries are " + stride + " bytes, fewer than the " + LargeTickSizesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        largeTickSizesGroupStart = (int) at;
        largeTickSizesGroupCount = (int) count;
        largeTickSizesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        largeTickSizesGroupEnd = (int) at;

        at = largeTickSizesGroupEnd + 4;
        if (end - offset < at) {
            return (int) at;
        }
        count = legsGroupsNumInGroup();
        stride = legsGroupsBlockLength();
        if (stride < LegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Instrument Definition Message states its Legs Group entries are " + stride + " bytes, fewer than the " + LegsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        legsGroupStart = (int) at;
        legsGroupCount = (int) count;
        legsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        legsGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nameField() {
        return nameFieldView.wrap(buffer, offset + NAME_OFFSET);
    }

    /**
     * indexId
     *
     * @return the value
     */
    public long indexId() {
        return Codec.getLongLE(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * underlying
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlying() {
        return underlyingView.wrap(buffer, offset + UNDERLYING_OFFSET);
    }

    /**
     * quantityAsset
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quantityAsset() {
        return quantityAssetView.wrap(buffer, offset + QUANTITY_ASSET_OFFSET);
    }

    /**
     * quantityAsset
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long quantityAssetRaw() {
        return Codec.getLongBE(buffer, offset + QUANTITY_ASSET_OFFSET);
    }

    /**
     * priceAsset
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceAsset() {
        return priceAssetView.wrap(buffer, offset + PRICE_ASSET_OFFSET);
    }

    /**
     * priceAsset
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceAssetRaw() {
        return Codec.getLongBE(buffer, offset + PRICE_ASSET_OFFSET);
    }

    /**
     * expiryTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expiryTime() {
        return Codec.getLongLE(buffer, offset + EXPIRY_TIME_OFFSET);
    }

    /**
     * strikePrice
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * minOrderQuantity
     *
     * @return the value
     */
    public long minOrderQuantity() {
        return Codec.getLongLE(buffer, offset + MIN_ORDER_QUANTITY_OFFSET);
    }

    /**
     * tickSize
     *
     * @return the raw integer, the value times ten to the power of TICK_SIZE_DECIMALS
     */
    public long tickSize() {
        return Codec.getLongLE(buffer, offset + TICK_SIZE_OFFSET);
    }

    /**
     * quantityExponent
     *
     * @return the value
     */
    public byte quantityExponent() {
        return buffer.getByte(offset + QUANTITY_EXPONENT_OFFSET);
    }

    /**
     * type
     *
     * @return the value, or null when the protocol declares none for {@link #typeRaw()}
     */
    public Type type() {
        return Type.get(typeRaw());
    }

    /**
     * type
     *
     * @return the value as it was sent
     */
    public byte typeRaw() {
        return buffer.getByte(offset + TYPE_OFFSET);
    }

    /**
     * InstrumentFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte flags() {
        return buffer.getByte(offset + FLAGS_OFFSET);
    }

    /**
     * isReversed
     *
     * @return bit 0 of {@link #flags()}
     */
    public boolean flagsIsReversed() {
        return (flags() & 1L) != 0L;
    }

    /**
     * isPutOption
     *
     * @return bit 1 of {@link #flags()}
     */
    public boolean flagsIsPutOption() {
        return ((flags() >>> 1) & 1L) != 0L;
    }

    /**
     * isPerpetual
     *
     * @return bit 2 of {@link #flags()}
     */
    public boolean flagsIsPerpetual() {
        return ((flags() >>> 2) & 1L) != 0L;
    }

    /**
     * 5 reserved bits
     *
     * @return bits 3 through 7 of {@link #flags()}
     */
    public int flagsReserved4To() {
        return (int) ((flags() >>> 3) & 0x1FL);
    }

    /**
     * status
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * status
     *
     * @return the value as it was sent
     */
    public byte statusRaw() {
        return buffer.getByte(offset + STATUS_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int largeTickSizesGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + LARGE_TICK_SIZES_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int largeTickSizesGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + LARGE_TICK_SIZES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int legsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfLegsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfLegsGroupsBlockLength() {
        return largeTickSizesGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int legsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + offsetOfLegsGroupsNumInGroup()) & 0xFFFF;
    }

    private int offsetOfLegsGroupsNumInGroup() {
        return largeTickSizesGroupEnd + 2;
    }

    /**
     * largeTickSizes
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #largeTickSizesGroupsNumInGroup()} counts
     */
    public LargeTickSizesGroupList largeTickSizesGroup() {
        return largeTickSizesGroupList.wrap(buffer, offset + largeTickSizesGroupStart, largeTickSizesGroupCount, largeTickSizesGroupStride);
    }

    /**
     * legs
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #legsGroupsNumInGroup()} counts
     */
    public LegsGroupList legsGroup() {
        return legsGroupList.wrap(buffer, offset + legsGroupStart, legsGroupCount, legsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", nameField=").append(nameField());
        builder.append(", indexId=").append(indexId());
        builder.append(", underlying=").append(underlying());
        builder.append(", quantityAsset=").append(quantityAsset());
        builder.append(", priceAsset=").append(priceAsset());
        builder.append(", expiryTime=").append(expiryTime());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", minOrderQuantity=").append(minOrderQuantity());
        builder.append(", tickSize=").append(tickSize());
        builder.append(", quantityExponent=").append(quantityExponent());
        Type type = type();
        if (type == null) {
            builder.append(", type=").append(typeRaw());
        }
        else {
            builder.append(", type=").append(type.name());
        }
        builder.append(", flags=").append(flags());
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        builder.append(", largeTickSizesGroupsBlockLength=").append(largeTickSizesGroupsBlockLength());
        builder.append(", largeTickSizesGroupsNumInGroup=").append(largeTickSizesGroupsNumInGroup());
        builder.append(", legsGroupsBlockLength=").append(legsGroupsBlockLength());
        builder.append(", legsGroupsNumInGroup=").append(legsGroupsNumInGroup());
        builder.append(", largeTickSizesGroup=[");
        LargeTickSizesGroupList entries = largeTickSizesGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", legsGroup=[");
        LegsGroupList entries1 = legsGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
