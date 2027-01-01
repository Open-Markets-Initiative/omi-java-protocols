package omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.messages.application;

import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.groups.RelatedSymGroupEntry;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.groups.RelatedSymGroupList;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.types.DecodeException;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.types.Flyweight;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.types.Message;

/**
 * Represents the SecurityMassStatusMessage message from the OptInfoIncremental protocol.
 *
 * <p>
 * SecurityMassStatusMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityMassStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Mass Status Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 4;

    /**
     * Where {@link #relatedSymGroupsBlockLength()} starts, from the message's start.
     */
    public static final int RELATED_SYM_GROUPS_BLOCK_LENGTH_OFFSET = 0;

    /**
     * Where {@link #relatedSymGroupsNumInGroupUint()} starts, from the message's start.
     */
    public static final int RELATED_SYM_GROUPS_NUM_IN_GROUP_UINT_OFFSET = 2;

    /**
     * Where {@link #relatedSymGroup()} starts, from the message's start.
     */
    public static final int RELATED_SYM_GROUP_OFFSET = 4;

    private final RelatedSymGroupList relatedSymGroupList = new RelatedSymGroupList();

    private int relatedSymGroupStart;

    private int relatedSymGroupCount;

    private int relatedSymGroupStride;

    private int relatedSymGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityMassStatusMessage() {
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

        at = RELATED_SYM_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = relatedSymGroupsNumInGroupUint();
        stride = relatedSymGroupsBlockLength();
        if (stride < RelatedSymGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Mass Status Message states its Related Sym Group entries are " + stride + " bytes, fewer than the " + RelatedSymGroupEntry.BYTE_LENGTH + " this library reads");
        }
        relatedSymGroupStart = (int) at;
        relatedSymGroupCount = (int) count;
        relatedSymGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        relatedSymGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int relatedSymGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + RELATED_SYM_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int relatedSymGroupsNumInGroupUint() {
        return Codec.getShortLE(buffer, offset + RELATED_SYM_GROUPS_NUM_IN_GROUP_UINT_OFFSET) & 0xFFFF;
    }

    /**
     * NoRelatedSym
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #relatedSymGroupsNumInGroupUint()} counts
     */
    public RelatedSymGroupList relatedSymGroup() {
        return relatedSymGroupList.wrap(buffer, offset + relatedSymGroupStart, relatedSymGroupCount, relatedSymGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("relatedSymGroupsBlockLength=").append(relatedSymGroupsBlockLength());
        builder.append(", relatedSymGroupsNumInGroupUint=").append(relatedSymGroupsNumInGroupUint());
        builder.append(", relatedSymGroup=[");
        RelatedSymGroupList entries = relatedSymGroup();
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
