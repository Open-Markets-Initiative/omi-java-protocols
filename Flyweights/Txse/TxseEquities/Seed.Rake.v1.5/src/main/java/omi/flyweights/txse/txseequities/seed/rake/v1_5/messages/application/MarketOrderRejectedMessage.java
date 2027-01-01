package omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.MarketOrderRejectedReason;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.MarketOrderRejectedSelfMatchInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.MarketOrderRejectedSelfMatchScope;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Message;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.TextView;

/**
 * Represents the MarketOrderRejectedMessage message from the Seed protocol.
 *
 * <p>
 * The submitted market order has been rejected by the Exchange.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketOrderRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Order Rejected Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 27;

    /**
     * Where {@link #marketOrderRejectedPresenceBits()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_REJECTED_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 2;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 10;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 18;

    /**
     * Where {@link #marketOrderRejectedBitFields()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_REJECTED_BIT_FIELDS_OFFSET = 22;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 24;

    /**
     * Where {@link #marketOrderRejectedReason()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_REJECTED_REASON_OFFSET = 26;

    /**
     * Where {@link #marketOrderRejectedSelfMatchScope()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_REJECTED_SELF_MATCH_SCOPE_OFFSET = 27;

    private final TextView marketOrderRejectedMpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView marketOrderRejectedMemberGroupView = new TextView(2, (byte) ' ', false, true);

    private final TextView marketOrderRejectedLocateBrokerView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketOrderRejectedMessage() {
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
        if (hasMarketOrderRejectedSelfMatchScope()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMarketOrderRejectedSelfMatchInstruction()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMarketOrderRejectedUserData()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMarketOrderRejectedMpid()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMarketOrderRejectedMemberGroup()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMarketOrderRejectedLocateBroker()) {
            length += 4;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Presence bit flags for optional fields in the enclosing message.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short marketOrderRejectedPresenceBits() {
        return Codec.getShortLE(buffer, offset + MARKET_ORDER_REJECTED_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when marketOrderRejectedSelfMatchScope is present.
     *
     * @return bit 0 of {@link #marketOrderRejectedPresenceBits()}
     */
    public boolean marketOrderRejectedPresenceBitsHasMarketOrderRejectedSelfMatchScope() {
        return (marketOrderRejectedPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when marketOrderRejectedSelfMatchInstruction is present.
     *
     * @return bit 1 of {@link #marketOrderRejectedPresenceBits()}
     */
    public boolean marketOrderRejectedPresenceBitsHasMarketOrderRejectedSelfMatchInstruction() {
        return ((marketOrderRejectedPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Set when marketOrderRejectedUserData is present.
     *
     * @return bit 2 of {@link #marketOrderRejectedPresenceBits()}
     */
    public boolean marketOrderRejectedPresenceBitsHasMarketOrderRejectedUserData() {
        return ((marketOrderRejectedPresenceBits() >>> 2) & 1L) != 0L;
    }

    /**
     * Set when marketOrderRejectedMpid is present.
     *
     * @return bit 3 of {@link #marketOrderRejectedPresenceBits()}
     */
    public boolean marketOrderRejectedPresenceBitsHasMarketOrderRejectedMpid() {
        return ((marketOrderRejectedPresenceBits() >>> 3) & 1L) != 0L;
    }

    /**
     * Set when marketOrderRejectedMemberGroup is present.
     *
     * @return bit 4 of {@link #marketOrderRejectedPresenceBits()}
     */
    public boolean marketOrderRejectedPresenceBitsHasMarketOrderRejectedMemberGroup() {
        return ((marketOrderRejectedPresenceBits() >>> 4) & 1L) != 0L;
    }

    /**
     * Set when marketOrderRejectedLocateBroker is present.
     *
     * @return bit 5 of {@link #marketOrderRejectedPresenceBits()}
     */
    public boolean marketOrderRejectedPresenceBitsHasMarketOrderRejectedLocateBroker() {
        return ((marketOrderRejectedPresenceBits() >>> 5) & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 6 through 15 of {@link #marketOrderRejectedPresenceBits()}
     */
    public int marketOrderRejectedPresenceBitsReserved() {
        return (int) ((marketOrderRejectedPresenceBits() >>> 6) & 0x3FFL);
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
     * Client-specified order identifier that must increase with each new order.
     *
     * @return the value
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Order quantity.
     *
     * @return the value
     */
    public int orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * Bitfield used in MarketOrder, MarketOrderAccepted, and MarketOrderRejected messages.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short marketOrderRejectedBitFields() {
        return Codec.getShortLE(buffer, offset + MARKET_ORDER_REJECTED_BIT_FIELDS_OFFSET);
    }

    /**
     * Enum Side.
     *
     * @return bits 0 through 2 of {@link #marketOrderRejectedBitFields()}
     */
    public int marketOrderRejectedBitFieldsSide() {
        return (int) (marketOrderRejectedBitFields() & 0x7L);
    }

    /**
     * True if a locate is required for short-sale, false otherwise.
     *
     * @return bit 3 of {@link #marketOrderRejectedBitFields()}
     */
    public boolean marketOrderRejectedBitFieldsIsLocateRequired() {
        return ((marketOrderRejectedBitFields() >>> 3) & 1L) != 0L;
    }

    /**
     * Enum TimeInForce.
     *
     * @return bits 4 through 7 of {@link #marketOrderRejectedBitFields()}
     */
    public int marketOrderRejectedBitFieldsTimeInForce() {
        return (int) ((marketOrderRejectedBitFields() >>> 4) & 0xFL);
    }

    /**
     * Enum OrderCapacity.
     *
     * @return bits 8 through 10 of {@link #marketOrderRejectedBitFields()}
     */
    public int marketOrderRejectedBitFieldsOrderCapacity() {
        return (int) ((marketOrderRejectedBitFields() >>> 8) & 0x7L);
    }

    /**
     * Reserved for the future.
     *
     * @return bits 11 through 15 of {@link #marketOrderRejectedBitFields()}
     */
    public int marketOrderRejectedBitFieldsReserved() {
        return (int) ((marketOrderRejectedBitFields() >>> 11) & 0x1FL);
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
     * Enum MarketOrderRejectedReason.
     *
     * @return the value, or null when the protocol declares none for {@link #marketOrderRejectedReasonRaw()}
     */
    public MarketOrderRejectedReason marketOrderRejectedReason() {
        return MarketOrderRejectedReason.get(marketOrderRejectedReasonRaw());
    }

    /**
     * Enum MarketOrderRejectedReason.
     *
     * @return the value as it was sent
     */
    public byte marketOrderRejectedReasonRaw() {
        return buffer.getByte(offset + MARKET_ORDER_REJECTED_REASON_OFFSET);
    }

    /**
     * Gets whether {@link #marketOrderRejectedSelfMatchScope()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderRejectedSelfMatchScope() {
        return marketOrderRejectedPresenceBitsHasMarketOrderRejectedSelfMatchScope();
    }

    /**
     * Enum MarketOrderRejectedSelfMatchScope.
     *
     * @return the value, or null when the protocol declares none for {@link #marketOrderRejectedSelfMatchScopeRaw()}
     * @throws IllegalStateException when {@link #hasMarketOrderRejectedSelfMatchScope()} says it is not on the wire
     */
    public MarketOrderRejectedSelfMatchScope marketOrderRejectedSelfMatchScope() {
        return MarketOrderRejectedSelfMatchScope.get(marketOrderRejectedSelfMatchScopeRaw());
    }

    /**
     * Enum MarketOrderRejectedSelfMatchScope.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasMarketOrderRejectedSelfMatchScope()} says it is not on the wire
     */
    public byte marketOrderRejectedSelfMatchScopeRaw() {
        if (!hasMarketOrderRejectedSelfMatchScope()) {
            throw new IllegalStateException("Market Order Rejected Self Match Scope is not on the wire");
        }
        return buffer.getByte(offset + MARKET_ORDER_REJECTED_SELF_MATCH_SCOPE_OFFSET);
    }

    /**
     * Gets whether {@link #marketOrderRejectedSelfMatchInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderRejectedSelfMatchInstruction() {
        return marketOrderRejectedPresenceBitsHasMarketOrderRejectedSelfMatchInstruction();
    }

    /**
     * Enum MarketOrderRejectedSelfMatchInstruction.
     *
     * @return the value, or null when the protocol declares none for {@link #marketOrderRejectedSelfMatchInstructionRaw()}
     * @throws IllegalStateException when {@link #hasMarketOrderRejectedSelfMatchInstruction()} says it is not on the wire
     */
    public MarketOrderRejectedSelfMatchInstruction marketOrderRejectedSelfMatchInstruction() {
        return MarketOrderRejectedSelfMatchInstruction.get(marketOrderRejectedSelfMatchInstructionRaw());
    }

    /**
     * Enum MarketOrderRejectedSelfMatchInstruction.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasMarketOrderRejectedSelfMatchInstruction()} says it is not on the wire
     */
    public byte marketOrderRejectedSelfMatchInstructionRaw() {
        if (!hasMarketOrderRejectedSelfMatchInstruction()) {
            throw new IllegalStateException("Market Order Rejected Self Match Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfMarketOrderRejectedSelfMatchInstruction());
    }

    private int offsetOfMarketOrderRejectedSelfMatchInstruction() {
        return 27 + (hasMarketOrderRejectedSelfMatchScope() ? 1 : 0);
    }

    /**
     * Gets whether {@link #marketOrderRejectedUserData()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderRejectedUserData() {
        return marketOrderRejectedPresenceBitsHasMarketOrderRejectedUserData();
    }

    /**
     * Pass-through field.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMarketOrderRejectedUserData()} says it is not on the wire
     */
    public long marketOrderRejectedUserData() {
        if (!hasMarketOrderRejectedUserData()) {
            throw new IllegalStateException("Market Order Rejected User Data is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfMarketOrderRejectedUserData());
    }

    private int offsetOfMarketOrderRejectedUserData() {
        return 27 + (hasMarketOrderRejectedSelfMatchScope() ? 1 : 0) + (hasMarketOrderRejectedSelfMatchInstruction() ? 1 : 0);
    }

    /**
     * Gets whether {@link #marketOrderRejectedMpid()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderRejectedMpid() {
        return marketOrderRejectedPresenceBitsHasMarketOrderRejectedMpid();
    }

    /**
     * Market Participant Identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMarketOrderRejectedMpid()} says it is not on the wire
     */
    public TextView marketOrderRejectedMpid() {
        if (!hasMarketOrderRejectedMpid()) {
            throw new IllegalStateException("Market Order Rejected Mpid is not on the wire");
        }
        return marketOrderRejectedMpidView.wrap(buffer, offset + offsetOfMarketOrderRejectedMpid());
    }

    /**
     * Market Participant Identifier.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMarketOrderRejectedMpid()} says it is not on the wire
     */
    public long marketOrderRejectedMpidRaw() {
        if (!hasMarketOrderRejectedMpid()) {
            throw new IllegalStateException("Market Order Rejected Mpid is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfMarketOrderRejectedMpid()) & 0xFFFFFFFFL);
    }

    private int offsetOfMarketOrderRejectedMpid() {
        return 27 + (hasMarketOrderRejectedSelfMatchScope() ? 1 : 0) + (hasMarketOrderRejectedSelfMatchInstruction() ? 1 : 0) + (hasMarketOrderRejectedUserData() ? 8 : 0);
    }

    /**
     * Gets whether {@link #marketOrderRejectedMemberGroup()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderRejectedMemberGroup() {
        return marketOrderRejectedPresenceBitsHasMarketOrderRejectedMemberGroup();
    }

    /**
     * Member supplied grouping.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMarketOrderRejectedMemberGroup()} says it is not on the wire
     */
    public TextView marketOrderRejectedMemberGroup() {
        if (!hasMarketOrderRejectedMemberGroup()) {
            throw new IllegalStateException("Market Order Rejected Member Group is not on the wire");
        }
        return marketOrderRejectedMemberGroupView.wrap(buffer, offset + offsetOfMarketOrderRejectedMemberGroup());
    }

    /**
     * Member supplied grouping.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMarketOrderRejectedMemberGroup()} says it is not on the wire
     */
    public long marketOrderRejectedMemberGroupRaw() {
        if (!hasMarketOrderRejectedMemberGroup()) {
            throw new IllegalStateException("Market Order Rejected Member Group is not on the wire");
        }
        return (Codec.getShortBE(buffer, offset + offsetOfMarketOrderRejectedMemberGroup()) & 0xFFFFL);
    }

    private int offsetOfMarketOrderRejectedMemberGroup() {
        return 27 + (hasMarketOrderRejectedSelfMatchScope() ? 1 : 0) + (hasMarketOrderRejectedSelfMatchInstruction() ? 1 : 0) + (hasMarketOrderRejectedUserData() ? 8 : 0) + (hasMarketOrderRejectedMpid() ? 4 : 0);
    }

    /**
     * Gets whether {@link #marketOrderRejectedLocateBroker()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderRejectedLocateBroker() {
        return marketOrderRejectedPresenceBitsHasMarketOrderRejectedLocateBroker();
    }

    /**
     * Locate broker.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMarketOrderRejectedLocateBroker()} says it is not on the wire
     */
    public TextView marketOrderRejectedLocateBroker() {
        if (!hasMarketOrderRejectedLocateBroker()) {
            throw new IllegalStateException("Market Order Rejected Locate Broker is not on the wire");
        }
        return marketOrderRejectedLocateBrokerView.wrap(buffer, offset + offsetOfMarketOrderRejectedLocateBroker());
    }

    /**
     * Locate broker.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMarketOrderRejectedLocateBroker()} says it is not on the wire
     */
    public long marketOrderRejectedLocateBrokerRaw() {
        if (!hasMarketOrderRejectedLocateBroker()) {
            throw new IllegalStateException("Market Order Rejected Locate Broker is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfMarketOrderRejectedLocateBroker()) & 0xFFFFFFFFL);
    }

    private int offsetOfMarketOrderRejectedLocateBroker() {
        return 27 + (hasMarketOrderRejectedSelfMatchScope() ? 1 : 0) + (hasMarketOrderRejectedSelfMatchInstruction() ? 1 : 0) + (hasMarketOrderRejectedUserData() ? 8 : 0) + (hasMarketOrderRejectedMpid() ? 4 : 0) + (hasMarketOrderRejectedMemberGroup() ? 2 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketOrderRejectedPresenceBits=").append(marketOrderRejectedPresenceBits());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", marketOrderRejectedBitFields=").append(marketOrderRejectedBitFields());
        builder.append(", symbolId=").append(symbolId());
        MarketOrderRejectedReason marketOrderRejectedReason = marketOrderRejectedReason();
        if (marketOrderRejectedReason == null) {
            builder.append(", marketOrderRejectedReason=").append(marketOrderRejectedReasonRaw());
        }
        else {
            builder.append(", marketOrderRejectedReason=").append(marketOrderRejectedReason.name());
        }
        if (hasMarketOrderRejectedSelfMatchScope()) {
            MarketOrderRejectedSelfMatchScope marketOrderRejectedSelfMatchScope = marketOrderRejectedSelfMatchScope();
            if (marketOrderRejectedSelfMatchScope == null) {
                builder.append(", marketOrderRejectedSelfMatchScope=").append(marketOrderRejectedSelfMatchScopeRaw());
            }
            else {
                builder.append(", marketOrderRejectedSelfMatchScope=").append(marketOrderRejectedSelfMatchScope.name());
            }
        }
        if (hasMarketOrderRejectedSelfMatchInstruction()) {
            MarketOrderRejectedSelfMatchInstruction marketOrderRejectedSelfMatchInstruction = marketOrderRejectedSelfMatchInstruction();
            if (marketOrderRejectedSelfMatchInstruction == null) {
                builder.append(", marketOrderRejectedSelfMatchInstruction=").append(marketOrderRejectedSelfMatchInstructionRaw());
            }
            else {
                builder.append(", marketOrderRejectedSelfMatchInstruction=").append(marketOrderRejectedSelfMatchInstruction.name());
            }
        }
        if (hasMarketOrderRejectedUserData()) {
            builder.append(", marketOrderRejectedUserData=").append(marketOrderRejectedUserData());
        }
        if (hasMarketOrderRejectedMpid()) {
            builder.append(", marketOrderRejectedMpid=").append(marketOrderRejectedMpid());
        }
        if (hasMarketOrderRejectedMemberGroup()) {
            builder.append(", marketOrderRejectedMemberGroup=").append(marketOrderRejectedMemberGroup());
        }
        if (hasMarketOrderRejectedLocateBroker()) {
            builder.append(", marketOrderRejectedLocateBroker=").append(marketOrderRejectedLocateBroker());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
