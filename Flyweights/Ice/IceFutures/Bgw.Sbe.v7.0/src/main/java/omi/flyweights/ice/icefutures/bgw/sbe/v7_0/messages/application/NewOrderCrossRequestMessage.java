package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.BenchMarkPriceType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.BypassMqr;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.CrossType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.ExecInst;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.HedgeOnly;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.OrdType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.PriceType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.TimeInForce;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.CrossLegsGroupEntry;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.CrossLegsGroupList;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.CrossSidesGroupEntry;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.CrossSidesGroupList;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.DecodeException;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the NewOrderCrossRequestMessage message from the Bgw protocol.
 *
 * <p>
 * NewOrderCrossRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderCrossRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Cross Request Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 183;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 0;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 9;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 8;

    /**
     * The decimal places of {@link #orderQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_QTY_DECIMALS = 9;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 16;

    /**
     * Where {@link #originatorUserId()} starts, from the message's start.
     */
    public static final int ORIGINATOR_USER_ID_OFFSET = 20;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 40;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 41;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 49;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 50;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 53;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 54;

    /**
     * Where {@link #bypassMqr()} starts, from the message's start.
     */
    public static final int BYPASS_MQR_OFFSET = 55;

    /**
     * Where {@link #hedgeOnly()} starts, from the message's start.
     */
    public static final int HEDGE_ONLY_OFFSET = 56;

    /**
     * Where {@link #benchmarkPrice()} starts, from the message's start.
     */
    public static final int BENCHMARK_PRICE_OFFSET = 57;

    /**
     * The decimal places of {@link #benchmarkPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BENCHMARK_PRICE_DECIMALS = 9;

    /**
     * Where {@link #benchMarkPriceType()} starts, from the message's start.
     */
    public static final int BENCH_MARK_PRICE_TYPE_OFFSET = 65;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 66;

    /**
     * Where {@link #transactDetails()} starts, from the message's start.
     */
    public static final int TRANSACT_DETAILS_OFFSET = 67;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 167;

    /**
     * Where {@link #crossSidesGroupsBlockLength()} starts, from the message's start.
     */
    public static final int CROSS_SIDES_GROUPS_BLOCK_LENGTH_OFFSET = 175;

    /**
     * Where {@link #crossSidesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int CROSS_SIDES_GROUPS_NUM_IN_GROUP_OFFSET = 177;

    /**
     * Where {@link #crossSidesGroup()} starts, from the message's start.
     */
    public static final int CROSS_SIDES_GROUP_OFFSET = 179;

    private final TextView originatorUserIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView tradeTypeView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView transactDetailsView = new TextView(100, (byte) '\u0000', false, true);

    private final CrossSidesGroupList crossSidesGroupList = new CrossSidesGroupList();

    private final CrossLegsGroupList crossLegsGroupList = new CrossLegsGroupList();

    private int crossSidesGroupStart;

    private int crossSidesGroupCount;

    private int crossSidesGroupStride;

    private int crossSidesGroupEnd;

    private int crossLegsGroupStart;

    private int crossLegsGroupCount;

    private int crossLegsGroupStride;

    private int crossLegsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderCrossRequestMessage() {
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

        at = CROSS_SIDES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = crossSidesGroupsNumInGroup();
        stride = crossSidesGroupsBlockLength();
        if (stride < CrossSidesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("New Order Cross Request Message states its Cross Sides Group entries are " + stride + " bytes, fewer than the " + CrossSidesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        crossSidesGroupStart = (int) at;
        crossSidesGroupCount = (int) count;
        crossSidesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        crossSidesGroupEnd = (int) at;

        at = crossSidesGroupEnd + 4;
        if (end - offset < at) {
            return (int) at;
        }
        count = crossLegsGroupsNumInGroup();
        stride = crossLegsGroupsBlockLength();
        if (stride < CrossLegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("New Order Cross Request Message states its Cross Legs Group entries are " + stride + " bytes, fewer than the " + CrossLegsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        crossLegsGroupStart = (int) at;
        crossLegsGroupCount = (int) count;
        crossLegsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        crossLegsGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * orderQty
     *
     * @return the raw integer, the value times ten to the power of ORDER_QTY_DECIMALS
     */
    public long orderQty() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * symbol
     *
     * @return the value
     */
    public int symbol() {
        return Codec.getIntLE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * originatorUserID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originatorUserId() {
        return originatorUserIdView.wrap(buffer, offset + ORIGINATOR_USER_ID_OFFSET);
    }

    /**
     * ordType
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * ordType
     *
     * @return the value as it was sent
     */
    public short ordTypeRaw() {
        return (short) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * crossID
     *
     * @return the value
     */
    public long crossId() {
        return Codec.getLongLE(buffer, offset + CROSS_ID_OFFSET);
    }

    /**
     * crossType
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * crossType
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * tradeType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeType() {
        return tradeTypeView.wrap(buffer, offset + TRADE_TYPE_OFFSET);
    }

    /**
     * tradeType
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradeTypeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + TRADE_TYPE_OFFSET);
    }

    /**
     * execInst
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * execInst
     *
     * @return the value as it was sent
     */
    public char execInstRaw() {
        return (char) (buffer.getByte(offset + EXEC_INST_OFFSET) & 0xFF);
    }

    /**
     * priceType
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * priceType
     *
     * @return the value as it was sent
     */
    public short priceTypeRaw() {
        return (short) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * bypassMQR
     *
     * @return the value, or null when the protocol declares none for {@link #bypassMqrRaw()}
     */
    public BypassMqr bypassMqr() {
        return BypassMqr.get(bypassMqrRaw());
    }

    /**
     * bypassMQR
     *
     * @return the value as it was sent
     */
    public short bypassMqrRaw() {
        return (short) (buffer.getByte(offset + BYPASS_MQR_OFFSET) & 0xFF);
    }

    /**
     * hedgeOnly
     *
     * @return the value, or null when the protocol declares none for {@link #hedgeOnlyRaw()}
     */
    public HedgeOnly hedgeOnly() {
        return HedgeOnly.get(hedgeOnlyRaw());
    }

    /**
     * hedgeOnly
     *
     * @return the value as it was sent
     */
    public short hedgeOnlyRaw() {
        return (short) (buffer.getByte(offset + HEDGE_ONLY_OFFSET) & 0xFF);
    }

    /**
     * benchmarkPrice
     *
     * @return the raw integer, the value times ten to the power of BENCHMARK_PRICE_DECIMALS
     */
    public long benchmarkPrice() {
        return Codec.getLongLE(buffer, offset + BENCHMARK_PRICE_OFFSET);
    }

    /**
     * benchMarkPriceType
     *
     * @return the value, or null when the protocol declares none for {@link #benchMarkPriceTypeRaw()}
     */
    public BenchMarkPriceType benchMarkPriceType() {
        return BenchMarkPriceType.get(benchMarkPriceTypeRaw());
    }

    /**
     * benchMarkPriceType
     *
     * @return the value as it was sent
     */
    public short benchMarkPriceTypeRaw() {
        return (short) (buffer.getByte(offset + BENCH_MARK_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * timeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * timeInForce
     *
     * @return the value as it was sent
     */
    public short timeInForceRaw() {
        return (short) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * transactDetails
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView transactDetails() {
        return transactDetailsView.wrap(buffer, offset + TRANSACT_DETAILS_OFFSET);
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int crossSidesGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + CROSS_SIDES_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int crossSidesGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + CROSS_SIDES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int crossLegsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfCrossLegsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfCrossLegsGroupsBlockLength() {
        return crossSidesGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int crossLegsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + offsetOfCrossLegsGroupsNumInGroup()) & 0xFFFF;
    }

    private int offsetOfCrossLegsGroupsNumInGroup() {
        return crossSidesGroupEnd + 2;
    }

    /**
     * noSides
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #crossSidesGroupsNumInGroup()} counts
     */
    public CrossSidesGroupList crossSidesGroup() {
        return crossSidesGroupList.wrap(buffer, offset + crossSidesGroupStart, crossSidesGroupCount, crossSidesGroupStride);
    }

    /**
     * noLegs
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #crossLegsGroupsNumInGroup()} counts
     */
    public CrossLegsGroupList crossLegsGroup() {
        return crossLegsGroupList.wrap(buffer, offset + crossLegsGroupStart, crossLegsGroupCount, crossLegsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("price=").append(price());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", symbol=").append(symbol());
        builder.append(", originatorUserId=").append(originatorUserId());
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        builder.append(", crossId=").append(crossId());
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        builder.append(", tradeType=").append(tradeType());
        ExecInst execInst = execInst();
        if (execInst == null) {
            builder.append(", execInst=").append(execInstRaw());
        }
        else {
            builder.append(", execInst=").append(execInst.name());
        }
        PriceType priceType = priceType();
        if (priceType == null) {
            builder.append(", priceType=").append(priceTypeRaw());
        }
        else {
            builder.append(", priceType=").append(priceType.name());
        }
        BypassMqr bypassMqr = bypassMqr();
        if (bypassMqr == null) {
            builder.append(", bypassMqr=").append(bypassMqrRaw());
        }
        else {
            builder.append(", bypassMqr=").append(bypassMqr.name());
        }
        HedgeOnly hedgeOnly = hedgeOnly();
        if (hedgeOnly == null) {
            builder.append(", hedgeOnly=").append(hedgeOnlyRaw());
        }
        else {
            builder.append(", hedgeOnly=").append(hedgeOnly.name());
        }
        builder.append(", benchmarkPrice=").append(benchmarkPrice());
        BenchMarkPriceType benchMarkPriceType = benchMarkPriceType();
        if (benchMarkPriceType == null) {
            builder.append(", benchMarkPriceType=").append(benchMarkPriceTypeRaw());
        }
        else {
            builder.append(", benchMarkPriceType=").append(benchMarkPriceType.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", transactDetails=").append(transactDetails());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", crossSidesGroupsBlockLength=").append(crossSidesGroupsBlockLength());
        builder.append(", crossSidesGroupsNumInGroup=").append(crossSidesGroupsNumInGroup());
        builder.append(", crossLegsGroupsBlockLength=").append(crossLegsGroupsBlockLength());
        builder.append(", crossLegsGroupsNumInGroup=").append(crossLegsGroupsNumInGroup());
        builder.append(", crossSidesGroup=[");
        CrossSidesGroupList entries = crossSidesGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", crossLegsGroup=[");
        CrossLegsGroupList entries1 = crossLegsGroup();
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
