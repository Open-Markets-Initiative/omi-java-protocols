package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.IpReportUsersGroupEntry;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.IpReportUsersGroupList;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.DecodeException;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the IpReportMessage message from the Bgw protocol.
 *
 * <p>
 * IPReportMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IpReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Ip Report Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 108;

    /**
     * Where {@link #exchangeCode()} starts, from the message's start.
     */
    public static final int EXCHANGE_CODE_OFFSET = 0;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 4;

    /**
     * Where {@link #ipReportUsersGroupsBlockLength()} starts, from the message's start.
     */
    public static final int IP_REPORT_USERS_GROUPS_BLOCK_LENGTH_OFFSET = 104;

    /**
     * Where {@link #ipReportUsersGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int IP_REPORT_USERS_GROUPS_NUM_IN_GROUP_OFFSET = 106;

    /**
     * Where {@link #ipReportUsersGroup()} starts, from the message's start.
     */
    public static final int IP_REPORT_USERS_GROUP_OFFSET = 108;

    private final TextView textView = new TextView(100, (byte) '\u0000', false, true);

    private final IpReportUsersGroupList ipReportUsersGroupList = new IpReportUsersGroupList();

    private int ipReportUsersGroupStart;

    private int ipReportUsersGroupCount;

    private int ipReportUsersGroupStride;

    private int ipReportUsersGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IpReportMessage() {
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

        at = IP_REPORT_USERS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = ipReportUsersGroupsNumInGroup();
        stride = ipReportUsersGroupsBlockLength();
        if (stride < IpReportUsersGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Ip Report Message states its Ip Report Users Group entries are " + stride + " bytes, fewer than the " + IpReportUsersGroupEntry.BYTE_LENGTH + " this library reads");
        }
        ipReportUsersGroupStart = (int) at;
        ipReportUsersGroupCount = (int) count;
        ipReportUsersGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        ipReportUsersGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * exchangeCode
     *
     * @return the value
     */
    public int exchangeCode() {
        return Codec.getIntLE(buffer, offset + EXCHANGE_CODE_OFFSET);
    }

    /**
     * text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int ipReportUsersGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + IP_REPORT_USERS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int ipReportUsersGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + IP_REPORT_USERS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * noUsers
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #ipReportUsersGroupsNumInGroup()} counts
     */
    public IpReportUsersGroupList ipReportUsersGroup() {
        return ipReportUsersGroupList.wrap(buffer, offset + ipReportUsersGroupStart, ipReportUsersGroupCount, ipReportUsersGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("exchangeCode=").append(exchangeCode());
        builder.append(", text=").append(text());
        builder.append(", ipReportUsersGroupsBlockLength=").append(ipReportUsersGroupsBlockLength());
        builder.append(", ipReportUsersGroupsNumInGroup=").append(ipReportUsersGroupsNumInGroup());
        builder.append(", ipReportUsersGroup=[");
        IpReportUsersGroupList entries = ipReportUsersGroup();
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
