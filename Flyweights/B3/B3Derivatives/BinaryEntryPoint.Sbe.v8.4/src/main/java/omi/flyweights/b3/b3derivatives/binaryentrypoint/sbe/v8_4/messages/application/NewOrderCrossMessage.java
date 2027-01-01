package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.CrossPrioritization;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.CrossType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.CrossedIndicator;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.OrdTypeCrossOrdTypeOptional;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.groups.CrossSidesGroupEntry;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.groups.CrossSidesGroupList;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.TextView;

/**
 * Represents the NewOrderCrossMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * NewOrderCrossMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderCrossMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Cross Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 89;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 8;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 16;

    /**
     * Where {@link #padding()} starts, from the message's start.
     */
    public static final int PADDING_OFFSET = 17;

    /**
     * Where {@link #ordTypeCrossOrdTypeOptional()} starts, from the message's start.
     */
    public static final int ORD_TYPE_CROSS_ORD_TYPE_OPTIONAL_OFFSET = 18;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 20;

    /**
     * Where {@link #senderLocation()} starts, from the message's start.
     */
    public static final int SENDER_LOCATION_OFFSET = 28;

    /**
     * Where {@link #enteringTrader()} starts, from the message's start.
     */
    public static final int ENTERING_TRADER_OFFSET = 38;

    /**
     * Where {@link #executingTraderOptional()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OPTIONAL_OFFSET = 43;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 48;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 56;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 64;

    /**
     * The decimal places of {@link #priceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_OPTIONAL_DECIMALS = 4;

    /**
     * Where {@link #crossedIndicator()} starts, from the message's start.
     */
    public static final int CROSSED_INDICATOR_OFFSET = 72;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 74;

    /**
     * Where {@link #crossPrioritization()} starts, from the message's start.
     */
    public static final int CROSS_PRIORITIZATION_OFFSET = 75;

    /**
     * Where {@link #maxSweepQty()} starts, from the message's start.
     */
    public static final int MAX_SWEEP_QTY_OFFSET = 76;

    /**
     * Where {@link #crossSidesGroupsBlockLength()} starts, from the message's start.
     */
    public static final int CROSS_SIDES_GROUPS_BLOCK_LENGTH_OFFSET = 84;

    /**
     * Where {@link #crossSidesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int CROSS_SIDES_GROUPS_NUM_IN_GROUP_OFFSET = 86;

    /**
     * Where {@link #crossSidesGroup()} starts, from the message's start.
     */
    public static final int CROSS_SIDES_GROUP_OFFSET = 87;

    private final TextView senderLocationView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView enteringTraderView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView executingTraderOptionalView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView deskIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView memoDataView = new TextView(0, (byte) ' ', false, false);

    private final CrossSidesGroupList crossSidesGroupList = new CrossSidesGroupList();

    private int crossSidesGroupStart;

    private int crossSidesGroupCount;

    private int crossSidesGroupStride;

    private int crossSidesGroupEnd;

    private int deskIdDataStart;

    private int deskIdDataEnd;

    private int memoDataStart;

    private int memoDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderCrossMessage() {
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
            throw new DecodeException("New Order Cross Message states its Cross Sides Group entries are " + stride + " bytes, fewer than the " + CrossSidesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        crossSidesGroupStart = (int) at;
        crossSidesGroupCount = (int) count;
        crossSidesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        crossSidesGroupEnd = (int) at;

        at = crossSidesGroupEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = deskIdDeskIdLength();
        if (count < 0) {
            throw new DecodeException("New Order Cross Message states a Desk Id Data of " + count + " bytes");
        }
        deskIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        deskIdDataEnd = (int) at;

        at = deskIdDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = memoMemoLength();
        if (count < 0) {
            throw new DecodeException("New Order Cross Message states a Memo Data of " + count + " bytes");
        }
        memoDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        memoDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * sessionID
     *
     * @return the value
     */
    public long sessionId() {
        return Codec.getIntLE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * sendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * marketSegmentID
     *
     * @return the value
     */
    public short marketSegmentId() {
        return (short) (buffer.getByte(offset + MARKET_SEGMENT_ID_OFFSET) & 0xFF);
    }

    /**
     * padding
     *
     * @return the character
     */
    public char padding() {
        return (char) (buffer.getByte(offset + PADDING_OFFSET) & 0xFF);
    }

    /**
     * ordType
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeCrossOrdTypeOptionalRaw()}
     */
    public OrdTypeCrossOrdTypeOptional ordTypeCrossOrdTypeOptional() {
        return OrdTypeCrossOrdTypeOptional.get(ordTypeCrossOrdTypeOptionalRaw());
    }

    /**
     * ordType
     *
     * @return the value as it was sent
     */
    public char ordTypeCrossOrdTypeOptionalRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_CROSS_ORD_TYPE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * crossID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long crossId() {
        return Codec.getLongLE(buffer, offset + CROSS_ID_OFFSET);
    }

    /**
     * senderLocation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderLocation() {
        return senderLocationView.wrap(buffer, offset + SENDER_LOCATION_OFFSET);
    }

    /**
     * enteringTrader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView enteringTrader() {
        return enteringTraderView.wrap(buffer, offset + ENTERING_TRADER_OFFSET);
    }

    /**
     * enteringTrader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long enteringTraderRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ENTERING_TRADER_OFFSET);
    }

    /**
     * executingTrader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executingTraderOptional() {
        return executingTraderOptionalView.wrap(buffer, offset + EXECUTING_TRADER_OPTIONAL_OFFSET);
    }

    /**
     * executingTrader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long executingTraderOptionalRaw() {
        return Codec.getUnsigned5BE(buffer, offset + EXECUTING_TRADER_OPTIONAL_OFFSET);
    }

    /**
     * securityID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * orderQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderQty() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_OPTIONAL_DECIMALS
     */
    public long priceOptional() {
        return Codec.getLongLE(buffer, offset + PRICE_OPTIONAL_OFFSET);
    }

    /**
     * crossedIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #crossedIndicatorRaw()}
     */
    public CrossedIndicator crossedIndicator() {
        return CrossedIndicator.get(crossedIndicatorRaw());
    }

    /**
     * crossedIndicator
     *
     * @return the value as it was sent
     */
    public int crossedIndicatorRaw() {
        return Codec.getShortLE(buffer, offset + CROSSED_INDICATOR_OFFSET) & 0xFFFF;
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
    public short crossTypeRaw() {
        return (short) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * crossPrioritization
     *
     * @return the value, or null when the protocol declares none for {@link #crossPrioritizationRaw()}
     */
    public CrossPrioritization crossPrioritization() {
        return CrossPrioritization.get(crossPrioritizationRaw());
    }

    /**
     * crossPrioritization
     *
     * @return the value as it was sent
     */
    public short crossPrioritizationRaw() {
        return (short) (buffer.getByte(offset + CROSS_PRIORITIZATION_OFFSET) & 0xFF);
    }

    /**
     * maxSweepQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long maxSweepQty() {
        return Codec.getLongLE(buffer, offset + MAX_SWEEP_QTY_OFFSET);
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
    public short crossSidesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + CROSS_SIDES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Length of trading desk identification.
     *
     * @return the value
     */
    public short deskIdDeskIdLength() {
        return (short) (buffer.getByte(offset + offsetOfDeskIdDeskIdLength()) & 0xFF);
    }

    private int offsetOfDeskIdDeskIdLength() {
        return crossSidesGroupEnd;
    }

    /**
     * Trading desk identification in ASCII format.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView deskIdData() {
        return deskIdDataView.wrap(buffer, offset + offsetOfDeskIdData(), deskIdDataEnd - deskIdDataStart);
    }

    private int offsetOfDeskIdData() {
        return crossSidesGroupEnd + 1;
    }

    /**
     * Length of free format text field defined by client.
     *
     * @return the value
     */
    public short memoMemoLength() {
        return (short) (buffer.getByte(offset + offsetOfMemoMemoLength()) & 0xFF);
    }

    private int offsetOfMemoMemoLength() {
        return deskIdDataEnd;
    }

    /**
     * Free ASCII format text field defined by client.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView memoData() {
        return memoDataView.wrap(buffer, offset + offsetOfMemoData(), memoDataEnd - memoDataStart);
    }

    private int offsetOfMemoData() {
        return deskIdDataEnd + 1;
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", padding=").append(padding());
        OrdTypeCrossOrdTypeOptional ordTypeCrossOrdTypeOptional = ordTypeCrossOrdTypeOptional();
        if (ordTypeCrossOrdTypeOptional == null) {
            builder.append(", ordTypeCrossOrdTypeOptional=").append(ordTypeCrossOrdTypeOptionalRaw());
        }
        else {
            builder.append(", ordTypeCrossOrdTypeOptional=").append(ordTypeCrossOrdTypeOptional.name());
        }
        builder.append(", crossId=").append(Long.toUnsignedString(crossId()));
        builder.append(", senderLocation=").append(senderLocation());
        builder.append(", enteringTrader=").append(enteringTrader());
        builder.append(", executingTraderOptional=").append(executingTraderOptional());
        builder.append(", securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", orderQty=").append(Long.toUnsignedString(orderQty()));
        builder.append(", priceOptional=").append(priceOptional());
        CrossedIndicator crossedIndicator = crossedIndicator();
        if (crossedIndicator == null) {
            builder.append(", crossedIndicator=").append(crossedIndicatorRaw());
        }
        else {
            builder.append(", crossedIndicator=").append(crossedIndicator.name());
        }
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        CrossPrioritization crossPrioritization = crossPrioritization();
        if (crossPrioritization == null) {
            builder.append(", crossPrioritization=").append(crossPrioritizationRaw());
        }
        else {
            builder.append(", crossPrioritization=").append(crossPrioritization.name());
        }
        builder.append(", maxSweepQty=").append(Long.toUnsignedString(maxSweepQty()));
        builder.append(", crossSidesGroupsBlockLength=").append(crossSidesGroupsBlockLength());
        builder.append(", crossSidesGroupsNumInGroup=").append(crossSidesGroupsNumInGroup());
        builder.append(", deskIdDeskIdLength=").append(deskIdDeskIdLength());
        builder.append(", deskIdData=").append(deskIdData());
        builder.append(", memoMemoLength=").append(memoMemoLength());
        builder.append(", memoData=").append(memoData());
        builder.append(", crossSidesGroup=[");
        CrossSidesGroupList entries = crossSidesGroup();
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
