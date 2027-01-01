package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_30.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_30.enums.Emm;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_30.enums.StrategyCode;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_30.groups.PackageComponentsGroupEntry;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_30.groups.PackageComponentsGroupList;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_30.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_30.types.DecodeException;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_30.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_30.types.Message;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_30.types.TextView;

/**
 * Represents the LisPackageStructureMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * LISPackageStructureMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LisPackageStructureMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Lis Package Structure Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 77;

    /**
     * Where {@link #mdSeqNum()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 9;

    /**
     * Where {@link #eventTime()} starts, from the message's start.
     */
    public static final int EVENT_TIME_OFFSET = 10;

    /**
     * Where {@link #contractSymbolIndex()} starts, from the message's start.
     */
    public static final int CONTRACT_SYMBOL_INDEX_OFFSET = 18;

    /**
     * Where {@link #mifidExecutionId()} starts, from the message's start.
     */
    public static final int MIFID_EXECUTION_ID_OFFSET = 22;

    /**
     * Where {@link #strategyCode()} starts, from the message's start.
     */
    public static final int STRATEGY_CODE_OFFSET = 74;

    /**
     * Where {@link #packageComponentsGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int PACKAGE_COMPONENTS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 75;

    /**
     * Where {@link #packageComponentsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int PACKAGE_COMPONENTS_GROUPS_NUM_IN_GROUP_OFFSET = 76;

    /**
     * Where {@link #packageComponentsGroup()} starts, from the message's start.
     */
    public static final int PACKAGE_COMPONENTS_GROUP_OFFSET = 77;

    private final TextView mifidExecutionIdView = new TextView(52, (byte) '\u0000', false, true);

    private final PackageComponentsGroupList packageComponentsGroupList = new PackageComponentsGroupList();

    private int packageComponentsGroupStart;

    private int packageComponentsGroupCount;

    private int packageComponentsGroupStride;

    private int packageComponentsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LisPackageStructureMessage() {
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

        at = PACKAGE_COMPONENTS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = packageComponentsGroupsNumInGroup();
        stride = packageComponentsGroupsBlockLengthShort();
        if (stride < PackageComponentsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Lis Package Structure Message states its Package Components Group entries are " + stride + " bytes, fewer than the " + PackageComponentsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        packageComponentsGroupStart = (int) at;
        packageComponentsGroupCount = (int) count;
        packageComponentsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        packageComponentsGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * mDSeqNum
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdSeqNum() {
        return Codec.getLongLE(buffer, offset + MD_SEQ_NUM_OFFSET);
    }

    /**
     * rebroadcastIndicator
     *
     * @return the value
     */
    public short rebroadcastIndicator() {
        return (short) (buffer.getByte(offset + REBROADCAST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * eventTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long eventTime() {
        return Codec.getLongLE(buffer, offset + EVENT_TIME_OFFSET);
    }

    /**
     * contractSymbolIndex
     *
     * @return the value
     */
    public long contractSymbolIndex() {
        return Codec.getIntLE(buffer, offset + CONTRACT_SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * mifidExecutionID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidExecutionId() {
        return mifidExecutionIdView.wrap(buffer, offset + MIFID_EXECUTION_ID_OFFSET);
    }

    /**
     * strategyCode
     *
     * @return the value, or null when the protocol declares none for {@link #strategyCodeRaw()}
     */
    public StrategyCode strategyCode() {
        return StrategyCode.get(strategyCodeRaw());
    }

    /**
     * strategyCode
     *
     * @return the value as it was sent
     */
    public char strategyCodeRaw() {
        return (char) (buffer.getByte(offset + STRATEGY_CODE_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short packageComponentsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + PACKAGE_COMPONENTS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short packageComponentsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + PACKAGE_COMPONENTS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * PackageComponents
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #packageComponentsGroupsNumInGroup()} counts
     */
    public PackageComponentsGroupList packageComponentsGroup() {
        return packageComponentsGroupList.wrap(buffer, offset + packageComponentsGroupStart, packageComponentsGroupCount, packageComponentsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNum=").append(Long.toUnsignedString(mdSeqNum()));
        builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", eventTime=").append(eventTime());
        builder.append(", contractSymbolIndex=").append(contractSymbolIndex());
        builder.append(", mifidExecutionId=").append(mifidExecutionId());
        StrategyCode strategyCode = strategyCode();
        if (strategyCode == null) {
            builder.append(", strategyCode=").append(strategyCodeRaw());
        }
        else {
            builder.append(", strategyCode=").append(strategyCode.name());
        }
        builder.append(", packageComponentsGroupsBlockLengthShort=").append(packageComponentsGroupsBlockLengthShort());
        builder.append(", packageComponentsGroupsNumInGroup=").append(packageComponentsGroupsNumInGroup());
        builder.append(", packageComponentsGroup=[");
        PackageComponentsGroupList entries = packageComponentsGroup();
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
